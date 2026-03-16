package com.academic.controller;

import com.academic.common.Result;
import com.academic.service.TranslationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 翻译服务Controller
 * 提供文本翻译和HTML翻译功能，调用腾讯云翻译API
 */
@Slf4j
@RestController
@RequestMapping("/translate")
@CrossOrigin(origins = "*")
public class TranslationController {

    @Autowired
    private TranslationService translationService;

    /**
     * 文本翻译
     *
     * @param text    待翻译文本
     * @param source  源语言（zh, en等）
     * @param target  目标语言（zh, en等）
     * @return 翻译结果
     */
    @GetMapping("/text")
    public Result<String> translateText(
            @RequestParam String text,
            @RequestParam(defaultValue = "zh") String source,
            @RequestParam(defaultValue = "en") String target) {
        try {
            log.info("开始文本翻译: source={}, target={}, text={}", source, target, text);
            
            // 使用翻译服务进行文本翻译
            String translatedText = translationService.translateText(text, source, target);
            
            log.info("文本翻译完成: source={}, target={}, result={}", source, target, translatedText);

            return Result.success(translatedText);
        } catch (Exception e) {
            log.error("翻译服务异常: {}", e.getMessage());
            return Result.error("翻译失败: " + e.getMessage());
        }
    }

    /**
     * HTML翻译
     * 保留HTML标签，仅翻译文本内容
     *
     * @param html    待翻译HTML
     * @param source  源语言（zh, en等）
     * @param target  目标语言（zh, en等）
     * @return 翻译结果
     */
    @PostMapping("/html")
    public Result<String> translateHtml(
            @RequestBody String html,
            @RequestParam(defaultValue = "zh") String source,
            @RequestParam(defaultValue = "en") String target) {
        try {
            log.info("开始HTML翻译: source={}, target={}, html={}", source, target, html.substring(0, Math.min(100, html.length())) + (html.length() > 100 ? "..." : ""));
            
            // 简单实现：直接将HTML作为文本翻译，腾讯云API会保留标签
            // 使用翻译服务进行HTML翻译
            String translatedHtml = translationService.translateText(html, source, target);
            
            log.info("HTML翻译完成: source={}, target={}", source, target);

            return Result.success(translatedHtml);
        } catch (Exception e) {
            log.error("HTML翻译服务异常: {}", e.getMessage());
            return Result.error("HTML翻译失败: " + e.getMessage());
        }
    }

    /**
     * 批量文本翻译
     * 支持同时翻译多个文本片段，减少HTTP请求次数
     *
     * @param request 批量翻译请求，包含文本列表、源语言和目标语言
     * @return 翻译结果列表
     */
    @PostMapping("/batch")
    public Result<List<String>> translateTextBatch(
            @RequestBody BatchTranslationRequest request) {
        try {
            log.info("开始批量文本翻译: source={}, target={}, texts.size={}", request.getSource(), request.getTarget(), request.getTexts().size());
            
            // 使用翻译服务进行批量文本翻译
            List<String> translatedTexts = translationService.translateTextBatch(
                    request.getTexts(), 
                    request.getSource(), 
                    request.getTarget());
            
            log.info("批量文本翻译完成: source={}, target={}, result.size={}", request.getSource(), request.getTarget(), translatedTexts.size());

            return Result.success(translatedTexts);
        } catch (Exception e) {
            log.error("批量翻译服务异常: {}", e.getMessage());
            return Result.error("批量翻译失败: " + e.getMessage());
        }
    }

    /**
     * 批量翻译请求参数类
     */
    public static class BatchTranslationRequest {
        private List<String> texts;
        private String source = "zh";
        private String target = "en";

        // getter and setter
        public List<String> getTexts() {
            return texts;
        }

        public void setTexts(List<String> texts) {
            this.texts = texts;
        }

        public String getSource() {
            return source;
        }

        public void setSource(String source) {
            this.source = source;
        }

        public String getTarget() {
            return target;
        }

        public void setTarget(String target) {
            this.target = target;
        }
    }
}