package com.academic.service;

import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.common.exception.TencentCloudSDKException;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.profile.HttpProfile;
import com.tencentcloudapi.tmt.v20180321.TmtClient;
import com.tencentcloudapi.tmt.v20180321.models.TextTranslateRequest;
import com.tencentcloudapi.tmt.v20180321.models.TextTranslateResponse;
import com.tencentcloudapi.tmt.v20180321.models.TextTranslateBatchRequest;
import com.tencentcloudapi.tmt.v20180321.models.TextTranslateBatchResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * 翻译服务类
 * 实现请求队列和频率控制，确保不超过腾讯翻译API的频率限制
 */
@Slf4j
@Service
public class TranslationService {

    // 从配置文件读取腾讯云密钥
    @Value("${tencent.cloud.secret-id}")
    private String secretId;

    @Value("${tencent.cloud.secret-key}")
    private String secretKey;

    // 默认配置
    private static final String REGION = "ap-guangzhou";
    private static final String ENDPOINT = "tmt.tencentcloudapi.com";
    private static final String PROJECT_ID = "0";

    // 腾讯翻译API频率限制：5次/秒
    private static final int RATE_LIMIT = 5;
    private static final long RATE_LIMIT_INTERVAL = 1000; // 毫秒
    private static final double TOKEN_INTERVAL = RATE_LIMIT_INTERVAL / (double) RATE_LIMIT; // 200ms per token

    // 令牌桶相关
    private final Object tokenLock = new Object();
    private double availableTokens = RATE_LIMIT; // 初始令牌数
    private long lastTokenRefillTime = System.currentTimeMillis();

    // 请求队列（暂时保留，后续优化）
    private final BlockingQueue<TranslationRequest> requestQueue = new LinkedBlockingQueue<>();

    // 队列处理线程（暂时保留，后续优化）
    private Thread processingThread;

    // TmtClient实例复用
    private TmtClient tmtClient;

    public TranslationService() {
        // 启动请求处理线程
        startProcessingThread();
    }
    
    /**
     * 在依赖注入完成后初始化TmtClient实例
     */
    @PostConstruct
    public void postConstruct() {
        // 初始化TmtClient实例
        initTmtClient();
    }

    /**
     * 初始化TmtClient实例，复用连接
     */
    private void initTmtClient() {
        try {
            // 初始化凭证
            Credential cred = new Credential(secretId, secretKey);
            
            // 初始化HTTP配置
            HttpProfile httpProfile = new HttpProfile();
            httpProfile.setEndpoint(ENDPOINT);
            
            // 初始化客户端配置
            ClientProfile clientProfile = new ClientProfile();
            clientProfile.setHttpProfile(httpProfile);
            
            // 创建并复用TmtClient实例
            tmtClient = new TmtClient(cred, REGION, clientProfile);
            log.info("TmtClient实例初始化成功");
        } catch (Exception e) {
            log.error("初始化TmtClient失败: {}", e.getMessage());
        }
    }

    /**
     * 启动请求处理线程
     */
    private void startProcessingThread() {
        processingThread = new Thread(() -> {
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    // 从队列中取出请求
                    TranslationRequest request = requestQueue.take();
                    
                    // 控制请求频率
                    acquireToken();
                    
                    // 处理请求
                    String result = translateTextInternal(
                            request.getText(),
                            request.getSource(),
                            request.getTarget());
                    
                    // 回调处理结果
                    request.getCallback().onSuccess(result);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                } catch (Exception e) {
                    log.error("处理翻译请求失败: {}", e.getMessage());
                    // 回调处理失败
                    // request.getCallback().onFailure(e);
                }
            }
        });
        processingThread.setDaemon(true);
        processingThread.start();
    }

    /**
     * 令牌桶算法实现，控制请求频率
     * 支持5次/秒的并发请求
     */
    private void acquireToken() throws InterruptedException {
        synchronized (tokenLock) {
            long now = System.currentTimeMillis();
            
            // 计算需要补充的令牌数
            if (lastTokenRefillTime < now) {
                long elapsedTime = now - lastTokenRefillTime;
                double tokensToAdd = elapsedTime / TOKEN_INTERVAL;
                availableTokens = Math.min(availableTokens + tokensToAdd, RATE_LIMIT);
                lastTokenRefillTime = now;
            }
            
            // 如果没有可用令牌，等待直到有令牌可用
            if (availableTokens < 1) {
                // 计算需要等待的时间
                long waitTime = (long) Math.ceil((1 - availableTokens) * TOKEN_INTERVAL);
                Thread.sleep(waitTime);
                
                // 再次计算令牌
                now = System.currentTimeMillis();
                long elapsedTime = now - lastTokenRefillTime;
                double tokensToAdd = elapsedTime / TOKEN_INTERVAL;
                availableTokens = Math.min(availableTokens + tokensToAdd, RATE_LIMIT);
                lastTokenRefillTime = now;
            }
            
            // 消耗一个令牌
            availableTokens--;
        }
    }

    /**
     * 翻译文本
     *
     * @param text    待翻译文本
     * @param source  源语言
     * @param target  目标语言
     * @return 翻译结果
     */
    public String translateText(String text, String source, String target) throws Exception {
        // 控制请求频率，使用令牌桶算法
        acquireToken();
        
        return translateTextInternal(text, source, target);
    }

    /**
     * 批量翻译文本
     *
     * @param texts   待翻译文本列表
     * @param source  源语言
     * @param target  目标语言
     * @return 翻译结果列表，与输入顺序一致
     */
    public List<String> translateTextBatch(List<String> texts, String source, String target) throws Exception {
        log.info("开始批量翻译: source={}, target={}, texts.size={}", source, target, texts.size());
            
        // 控制请求频率，使用令牌桶算法
        acquireToken();
        
        // 如果TmtClient实例未初始化或已失效，重新初始化
        if (tmtClient == null) {
            initTmtClient();
        }

        // 构造批量翻译请求
        TextTranslateBatchRequest req = new TextTranslateBatchRequest();
        req.setSource(source);
        req.setTarget(target);
        req.setProjectId(Long.parseLong(PROJECT_ID));
        req.setSourceTextList(texts.toArray(new String[0]));

        // 发送请求并获取响应
        TextTranslateBatchResponse resp = tmtClient.TextTranslateBatch(req);

        // 处理响应结果
        List<String> translatedTexts = new ArrayList<>();
        if (resp.getTargetTextList() != null) {
            for (String translatedText : resp.getTargetTextList()) {
                translatedTexts.add(translatedText);
            }
        }

        log.info("批量翻译完成: source={}, target={}, result.size={}", source, target, translatedTexts.size());
        return translatedTexts;
    }

    /**
     * 内部翻译实现
     */
    private String translateTextInternal(String text, String source, String target) throws TencentCloudSDKException {
        log.info("开始文本翻译: source={}, target={}, text={}", source, target, text);
        
        // 如果TmtClient实例未初始化或已失效，重新初始化
        if (tmtClient == null) {
            initTmtClient();
        }

        // 构造请求
        TextTranslateRequest req = new TextTranslateRequest();
        req.setSourceText(text);
        req.setSource(source);
        req.setTarget(target);
        req.setProjectId(Long.parseLong(PROJECT_ID));
        req.setUntranslatedText("");

        // 发送请求并获取响应
        TextTranslateResponse resp = tmtClient.TextTranslate(req);

        String translatedText = resp.getTargetText();
        log.info("文本翻译完成: source={}, target={}, result={}", source, target, translatedText);

        return translatedText;
    }

    /**
     * 翻译请求类
     */
    private static class TranslationRequest {
        private final String text;
        private final String source;
        private final String target;
        private final TranslationCallback callback;

        public TranslationRequest(String text, String source, String target, TranslationCallback callback) {
            this.text = text;
            this.source = source;
            this.target = target;
            this.callback = callback;
        }

        public String getText() {
            return text;
        }

        public String getSource() {
            return source;
        }

        public String getTarget() {
            return target;
        }

        public TranslationCallback getCallback() {
            return callback;
        }
    }

    /**
     * 翻译回调接口
     */
    private interface TranslationCallback {
        void onSuccess(String result);
        void onFailure(Exception e);
    }
}