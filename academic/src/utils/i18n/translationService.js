import { API_BASE_URL } from '../../config'

// 翻译缓存 - 使用localStorage持久化
const CACHE_STORAGE_KEY = 'academic-translation-cache'
const MAX_CACHE_SIZE = 1000 // 最大缓存条目数
const CACHE_EXPIRY_TIME = 7 * 24 * 60 * 60 * 1000 // 缓存有效期：7天

// 初始化缓存，从localStorage加载并清除无效条目
const loadCacheFromStorage = () => {
  try {
    const cachedData = localStorage.getItem(CACHE_STORAGE_KEY)
    if (cachedData) {
      const cache = JSON.parse(cachedData)
      const now = Date.now()
      const validCache = new Map()
      
      // 过滤过期缓存和无效缓存（结果与原文相同的）
      for (const [key, value] of Object.entries(cache)) {
        if (now - value.timestamp < CACHE_EXPIRY_TIME) {
          // 检查缓存是否有效：结果与原文不同
          const cacheKeyParts = key.split('-')
          if (cacheKeyParts.length >= 3) {
            const source = cacheKeyParts[0]
            const target = cacheKeyParts[1]
            const originalText = cacheKeyParts.slice(2).join('-')
            
            // 只有当翻译结果与原文不同时，才保留缓存
            if (value.data !== originalText) {
              validCache.set(key, value.data)
            } else {
              console.log('清除无效缓存:', { key, originalText, cachedValue: value.data })
            }
          } else {
            // 无效的缓存键，跳过
            console.log('清除无效缓存键:', key)
          }
        }
      }
      
      console.log(`从localStorage加载缓存，有效条目数: ${validCache.size}`)
      return validCache
    }
  } catch (error) {
    console.error('加载缓存失败:', error)
  }
  return new Map()
}

// 保存缓存到localStorage
const saveCacheToStorage = (cache) => {
  try {
    // 只保存最近使用的MAX_CACHE_SIZE个条目
    const cacheArray = Array.from(cache.entries())
    const recentCache = cacheArray.slice(-MAX_CACHE_SIZE)
    
    const cacheData = Object.fromEntries(
      recentCache.map(([key, value]) => [key, {
        data: value,
        timestamp: Date.now()
      }])
    )
    
    localStorage.setItem(CACHE_STORAGE_KEY, JSON.stringify(cacheData))
    console.log(`缓存已保存到localStorage，条目数: ${recentCache.length}`)
  } catch (error) {
    console.error('保存缓存失败:', error)
  }
}

// 翻译缓存
const translationCache = loadCacheFromStorage()

// 扩展Map，添加自动保存到localStorage的功能
const originalSet = translationCache.set.bind(translationCache)
translationCache.set = function(key, value) {
  const result = originalSet(key, value)
  saveCacheToStorage(this)
  return result
}

// 性能监控数据
const performanceMonitor = {
  totalRequests: 0,
  cachedRequests: 0,
  batchRequests: 0,
  originalRequests: 0, // 未使用批量翻译时的请求数量
  totalResponseTime: 0,
  maxResponseTime: 0,
  minResponseTime: Infinity,
  
  // 重置监控数据
  reset() {
    this.totalRequests = 0
    this.cachedRequests = 0
    this.batchRequests = 0
    this.originalRequests = 0
    this.totalResponseTime = 0
    this.maxResponseTime = 0
    this.minResponseTime = Infinity
  },
  
  // 获取监控报告
  getReport() {
    const averageResponseTime = this.totalRequests > 0 ? this.totalResponseTime / this.totalRequests : 0
    const cacheHitRate = this.totalRequests > 0 ? (this.cachedRequests / this.totalRequests) * 100 : 0
    const requestReductionRate = this.originalRequests > 0 ? ((this.originalRequests - this.totalRequests) / this.originalRequests) * 100 : 0
    
    return {
      totalRequests: this.totalRequests,
      cachedRequests: this.cachedRequests,
      batchRequests: this.batchRequests,
      originalRequests: this.originalRequests,
      cacheHitRate: cacheHitRate.toFixed(2) + '%',
      requestReductionRate: requestReductionRate.toFixed(2) + '%',
      totalResponseTime: this.totalResponseTime.toFixed(2) + 'ms',
      averageResponseTime: averageResponseTime.toFixed(2) + 'ms',
      maxResponseTime: this.maxResponseTime.toFixed(2) + 'ms',
      minResponseTime: this.minResponseTime === Infinity ? '0ms' : this.minResponseTime.toFixed(2) + 'ms'
    }
  },
  
  // 记录请求开始
  startRequest() {
    this.totalRequests++
    return Date.now()
  },
  
  // 记录请求结束
  endRequest(startTime) {
    const responseTime = Date.now() - startTime
    this.totalResponseTime += responseTime
    this.maxResponseTime = Math.max(this.maxResponseTime, responseTime)
    this.minResponseTime = Math.min(this.minResponseTime, responseTime)
  },
  
  // 记录缓存命中
  recordCacheHit() {
    this.cachedRequests++
  },
  
  // 记录批量请求
  recordBatchRequest(originalCount) {
    this.batchRequests++
    this.originalRequests += originalCount
  }
}

// 批量翻译请求队列
let batchRequestQueue = []
let isBatchRequesting = false
const BATCH_REQUEST_DELAY = 100 // 毫秒，批量请求延迟

// 最大重试次数
const MAX_RETRIES = 5;
// 初始重试间隔（毫秒）
const INITIAL_RETRY_DELAY = 500;
// 最大请求频率：每秒5次
const MAX_REQUESTS_PER_SECOND = 5;
const MIN_REQUEST_INTERVAL = 1000 / MAX_REQUESTS_PER_SECOND; // 200ms

// 请求队列和频率限制
const requestQueue = [];
let isProcessingQueue = false;
let lastRequestTime = 0;

// 请求频率限制器
const rateLimit = async (operation) => {
  return new Promise((resolve, reject) => {
    requestQueue.push({ operation, resolve, reject });
    processRequestQueue();
  });
};

// 处理请求队列
const processRequestQueue = async () => {
  if (isProcessingQueue || requestQueue.length === 0) {
    return;
  }

  isProcessingQueue = true;

  try {
    while (requestQueue.length > 0) {
      const now = Date.now();
      const timeSinceLastRequest = now - lastRequestTime;

      // 如果距离上次请求时间不足最小间隔，等待
      if (timeSinceLastRequest < MIN_REQUEST_INTERVAL) {
        const waitTime = MIN_REQUEST_INTERVAL - timeSinceLastRequest;
        console.log(`请求频率限制：等待 ${waitTime}ms`);
        await new Promise(resolve => setTimeout(resolve, waitTime));
      }

      // 取出队列中的请求
      const { operation, resolve, reject } = requestQueue.shift();
      lastRequestTime = Date.now();

      try {
        const result = await operation();
        resolve(result);
      } catch (error) {
        reject(error);
      }
    }
  } finally {
    isProcessingQueue = false;
    // 如果队列中还有新请求，继续处理
    if (requestQueue.length > 0) {
      processRequestQueue();
    }
  }
};

// 通用重试函数
const retryOperation = async (operation, operationName, retries = MAX_RETRIES, delay = INITIAL_RETRY_DELAY) => {
  try {
    return await operation();
  } catch (error) {
    if (retries <= 0) {
      console.error(`${operationName} 重试失败，已达最大重试次数:`, error);
      throw error;
    }
    
    console.warn(`${operationName} 失败，${retries} 次重试机会，${delay}ms 后重试:`, error.message);
    await new Promise(resolve => setTimeout(resolve, delay));
    
    // 指数退避，下次重试间隔翻倍
    return retryOperation(operation, operationName, retries - 1, delay * 2);
  }
};

// 批量获取翻译
export async function getBatchTranslation(texts, source, target) {
  console.log('=== getBatchTranslation 调用 ===')
  console.log('参数:', { texts, source, target })
  
  // 如果源语言和目标语言相同，直接返回原文
  if (source === target) {
    console.log('源语言和目标语言相同，直接返回原文')
    return [...texts]
  }
  
  // 记录批量请求，计算请求减少率
  performanceMonitor.recordBatchRequest(texts.length)
  
  // 检查哪些文本需要翻译（未命中缓存的）
  const textsToTranslate = []
  const results = new Array(texts.length)
  
  // 先检查缓存
  for (let i = 0; i < texts.length; i++) {
    const text = texts[i]
    const cacheKey = `${source}-${target}-${text}`
    if (translationCache.has(cacheKey)) {
      results[i] = translationCache.get(cacheKey)
      performanceMonitor.recordCacheHit()
      console.log('批量翻译缓存命中:', { text, result: results[i] })
    } else {
      textsToTranslate.push({ index: i, text })
    }
  }
  
  // 如果所有文本都在缓存中，直接返回结果
  if (textsToTranslate.length === 0) {
    console.log('批量翻译全部命中缓存')
    return results
  }
  
  console.log('批量翻译需要请求API的文本数量:', textsToTranslate.length)
  
  // 记录请求开始时间
  const startTime = performanceMonitor.startRequest()
  
  try {
    // 调用本地后端批量翻译API，应用频率限制和重试机制
    const response = await rateLimit(() => retryOperation(async () => {
      return fetch(`${API_BASE_URL}/translate/batch`, {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({
          texts: textsToTranslate.map(item => item.text),
          source,
          target
        })
      });
    }, '批量翻译API请求'));
    console.log('本地代理批量翻译API请求状态:', response.status, response.statusText);
    
    const data = await response.json();
    console.log('本地代理批量翻译API响应:', data);
    
    // 记录请求结束时间
    performanceMonitor.endRequest(startTime);
    
    if (data.code === 200 && data.data) {
      const translatedTexts = data.data
      // 更新结果和缓存
      for (let i = 0; i < textsToTranslate.length; i++) {
        const { index, text } = textsToTranslate[i]
        const translatedText = translatedTexts[i] || text
        results[index] = translatedText
        
        // 只有当翻译结果与原文不同时，才存入缓存
        if (translatedText !== text) {
          const cacheKey = `${source}-${target}-${text}`
          translationCache.set(cacheKey, translatedText)
          console.log('批量翻译成功，缓存已更新:', { text, translatedText })
        } else {
          console.log('批量翻译成功，但结果与原文相同，不存入缓存:', text)
        }
      }
      console.log('批量翻译成功')
    } else {
      console.error('批量翻译失败:', data.message || '未知错误')
      // 抛出错误，让重试机制处理
      throw new Error(data.message || '批量翻译失败')
    }
  } catch (error) {
    console.error('批量翻译API请求失败:', error)
    // 记录请求结束时间（失败情况）
    performanceMonitor.endRequest(startTime)
    // 失败时使用原文
    textsToTranslate.forEach(({ index, text }) => {
      results[index] = text
    })
  }
  
  console.log('=== getBatchTranslation 结束 ===')
  return results
}

// 获取翻译
export async function getTranslation(text, source, target) {
  console.log('=== getTranslation 调用 ===')
  console.log('参数:', { text, source, target })
  
  // 记录请求
  performanceMonitor.startRequest()
  
  // 检查缓存
  const cacheKey = `${source}-${target}-${text}`
  if (translationCache.has(cacheKey)) {
    const cachedResult = translationCache.get(cacheKey)
    performanceMonitor.recordCacheHit()
    console.log('缓存命中:', { cacheKey, cachedResult })
    return cachedResult
  }
  console.log('缓存未命中，调用本地代理API:', cacheKey)

  // 记录请求开始时间
  const startTime = Date.now()
  
  try {
    // 调用本地后端代理，避免CORS问题，应用频率限制和重试机制
    const response = await rateLimit(() => retryOperation(async () => {
      return fetch(`${API_BASE_URL}/translate/text?text=${encodeURIComponent(text)}&source=${source}&target=${target}`, {
        method: 'GET',
        headers: {
          'Content-Type': 'application/json'
        }
      });
    }, '翻译API请求'));
    console.log('本地代理API请求状态:', response.status, response.statusText);

    const data = await response.json();
    console.log('本地代理API响应:', data);
    
    // 记录请求结束时间
    performanceMonitor.endRequest(startTime);
    
    let translatedText = text
    if (data.code === 200 && data.data) {
      translatedText = data.data
      // 只有当翻译结果与原文不同时，才存入缓存
      if (translatedText !== text) {
        // 存入缓存
        translationCache.set(cacheKey, translatedText)
        console.log('翻译成功:', { original: text, translated: translatedText })
      } else {
        console.log('翻译成功，但结果与原文相同，不存入缓存:', text)
      }
    } else {
      console.error('翻译失败:', data.message || '未知错误')
      // 抛出错误，让重试机制处理
      throw new Error(data.message || '翻译失败')
    }
    console.log('=== getTranslation 结束 ===')
    return translatedText
  } catch (error) {
    console.error('翻译API请求失败:', error)
    // 记录请求结束时间（失败情况）
    performanceMonitor.endRequest(startTime)
    console.log('=== getTranslation 结束 (异常) ===')
    return text // 失败时返回原文
  }
}

// 生成HTML内容的缓存键，提高相似内容的命中率
const generateHtmlCacheKey = (html, source, target) => {
  // 对于简单HTML或文本，直接使用内容作为键
  if (!html || typeof html !== 'string' || !html.includes('<')) {
    return `${source}-${target}-html-${html}`
  }
  
  // 对于复杂HTML，提取文本内容和基本结构作为键
  try {
    // 移除所有HTML标签，只保留文本内容
    const textContent = html.replace(/<[^>]+>/g, '').trim()
    // 如果文本内容较短（<500字符），直接使用文本内容作为键
    if (textContent.length < 500) {
      return `${source}-${target}-html-${textContent}`
    }
    // 对于长文本，使用前500个字符 + 文本长度作为键
    return `${source}-${target}-html-${textContent.substring(0, 500)}-${textContent.length}`
  } catch (error) {
    console.error('生成HTML缓存键失败:', error)
    // 失败时回退到完整HTML作为键
    return `${source}-${target}-html-${html}`
  }
}

// 翻译HTML内容，保留标签结构
export async function translateHTML(html, source, target) {
  console.log('=== translateHTML 调用 ===')
  console.log('参数:', { html: html.substring(0, 100) + (html.length > 100 ? '...' : ''), source, target })
  
  // 生成优化的缓存键
  const cacheKey = generateHtmlCacheKey(html, source, target)
  if (translationCache.has(cacheKey)) {
    const cachedResult = translationCache.get(cacheKey)
    console.log('HTML缓存命中:', { cacheKey, result: cachedResult.substring(0, 100) + (cachedResult.length > 100 ? '...' : '') })
    return cachedResult
  }
  console.log('HTML缓存未命中，处理HTML')

  // 如果是空字符串或不是HTML，直接翻译
  if (!html || typeof html !== 'string' || !html.includes('<')) {
    console.log('非HTML内容，直接调用getTranslation')
    const translatedText = await getTranslation(html, source, target)
    translationCache.set(cacheKey, translatedText)
    console.log('非HTML翻译结果:', translatedText)
    console.log('=== translateHTML 结束 ===')
    return translatedText
  }

  try {
    // 调用本地后端HTML翻译API，应用频率限制和重试机制
    console.log('调用本地后端HTML翻译API')
    const response = await rateLimit(() => retryOperation(async () => {
      return fetch(`${API_BASE_URL}/translate/html?source=${source}&target=${target}`, {
        method: 'POST',
        headers: {
          'Content-Type': 'text/plain'
        },
        body: html
      });
    }, 'HTML翻译API请求'));
    console.log('本地代理HTML翻译API请求状态:', response.status, response.statusText);

    const data = await response.json();
    console.log('本地代理HTML翻译API响应:', data);
    
    let translatedHTML = html
    if (data.code === 200 && data.data) {
      translatedHTML = data.data
      // 只有当翻译结果与原文不同时，才存入缓存
      if (translatedHTML !== html) {
        // 存入缓存，使用优化后的缓存键
        translationCache.set(cacheKey, translatedHTML)
        console.log('HTML翻译成功:', translatedHTML.substring(0, 100) + (translatedHTML.length > 100 ? '...' : ''))
      } else {
        console.log('HTML翻译成功，但结果与原文相同，不存入缓存:', html.substring(0, 50) + (html.length > 50 ? '...' : ''))
      }
    } else {
      console.error('HTML翻译失败:', data.message || '未知错误')
      // 抛出错误，让重试机制处理
      throw new Error(data.message || 'HTML翻译失败')
    }
    
    console.log('=== translateHTML 结束 ===')
    return translatedHTML
  } catch (error) {
    console.error('HTML翻译失败:', error)
    console.log('=== translateHTML 结束 (异常) ===')
    return html // 失败时返回原文
  }
}

// 延迟执行的翻译请求，用于批量处理
export async function getTranslationWithBatch(text, source, target) {
  return new Promise((resolve) => {
    // 将请求添加到队列
    batchRequestQueue.push({
      text,
      source,
      target,
      resolve
    })
    
    // 如果当前没有批量请求正在处理，启动一个
    if (!isBatchRequesting) {
      isBatchRequesting = true
      setTimeout(processBatchRequests, BATCH_REQUEST_DELAY)
    }
  })
}

// 处理批量请求队列
async function processBatchRequests() {
  if (batchRequestQueue.length === 0) {
    isBatchRequesting = false
    return
  }
  
  console.log('开始处理批量请求队列，队列长度:', batchRequestQueue.length)
  
  // 按语言对分组请求
  const requestsByLanguage = new Map()
  batchRequestQueue.forEach(request => {
    const key = `${request.source}-${request.target}`
    if (!requestsByLanguage.has(key)) {
      requestsByLanguage.set(key, [])
    }
    requestsByLanguage.get(key).push(request)
  })
  
  // 清空队列
  batchRequestQueue = []
  
  // 处理每个语言对的请求
  for (const [languageKey, requests] of requestsByLanguage) {
    const [source, target] = languageKey.split('-')
    const texts = requests.map(req => req.text)
    
    // 调用批量翻译
    const results = await getBatchTranslation(texts, source, target)
    
    // 解析结果并调用resolve
    requests.forEach((request, index) => {
      request.resolve(results[index])
    })
  }
  
  isBatchRequesting = false
  
  // 如果在处理过程中有新的请求加入，再次处理
  if (batchRequestQueue.length > 0) {
    setTimeout(processBatchRequests, BATCH_REQUEST_DELAY)
  }
}

// 清除翻译缓存
export function clearTranslationCache() {
  translationCache.clear()
  localStorage.removeItem(CACHE_STORAGE_KEY)
  console.log('翻译缓存已清除')
}

// 清除所有无效缓存（结果与原文相同的）
export function clearInvalidCache() {
  const keysToRemove = []
  
  // 遍历所有缓存条目，找出无效的
  for (const [cacheKey, cachedValue] of translationCache.entries()) {
    const cacheKeyParts = cacheKey.split('-')
    if (cacheKeyParts.length >= 3) {
      const originalText = cacheKeyParts.slice(2).join('-')
      if (cachedValue === originalText) {
        keysToRemove.push(cacheKey)
      }
    }
  }
  
  // 移除无效缓存
  keysToRemove.forEach(key => {
    translationCache.delete(key)
    console.log('清除无效缓存:', key)
  })
  
  // 保存更新后的缓存到localStorage
  saveCacheToStorage(translationCache)
  console.log(`共清除 ${keysToRemove.length} 个无效缓存条目`)
}

// 获取缓存大小
export function getCacheSize() {
  return translationCache.size
}

// 预加载常用翻译内容
export async function preloadTranslations(source, target, texts) {
  console.log('=== 预加载翻译内容 ===')
  console.log('参数:', { source, target, texts })
  
  // 筛选出不在缓存中的文本
  const textsToPreload = []
  for (const text of texts) {
    const cacheKey = `${source}-${target}-${text}`
    if (!translationCache.has(cacheKey)) {
      textsToPreload.push(text)
    }
  }
  
  if (textsToPreload.length === 0) {
    console.log('所有文本已在缓存中，无需预加载')
    return
  }
  
  console.log('开始预加载翻译，数量:', textsToPreload.length)
  
  // 使用批量翻译预加载
  await getBatchTranslation(textsToPreload, source, target)
  
  console.log('预加载翻译完成')
}

// 翻译预加载管理
export const translationPreloader = {
  // 常用词汇列表
  commonTexts: [
    '首页', '新闻动态', '团队成员', '学术成果', '科研项目', '团队风采', 
    '招贤纳士', '关于我们', '联系方式', '团队简介', '个人简介', '教育经历',
    '工作经历', '至今', '邮箱', '电话', '地址', '邮编', '暂未设置',
    '介质过程强化团队', '南京工业大学化工学院 · 材料化学工程全国重点实验室',
    '材料化学工程全国重点实验室', '加载中...', '暂无数据', '查看详情',
    'PDF下载', 'DOI链接', '代表论文', '代表专利', '代表奖励', '合作伙伴',
    '研究成果统计', '阶段成就', '项目协作单位', '合作领域', '指导教师',
    '专任教师', '研究生', '校友', '项目名称', '角色', '级别', '起止时间',
    '电子相册', '学术会议', '团队活动', '获奖荣誉', '毕业留念', '图片预览',
    '分类', '描述', '上传日期', '关闭', '欢迎加入介质过程强化团队',
    '探索催化反应工程的奥秘，共创绿色化工的未来', '招生专业', '课题组优势',
    '招生要求', '申请流程', '研究方向', '钴基费托合成催化剂与反应器技术突破',
    '分离工程与精馏技术创新', '化工过程模拟与优化平台建设', '在AIChE Journal、化工进展等期刊发表论文',
    '获授权发明专利', '主持国家自然科学基金等科研项目', '总被引近', '部分成果应用于中试及万吨级工程示范',
    '参与中科院科技先导专项等', '化工TOP', '化学2区', 'EI', '催化反应工程'
  ],
  
  // 预加载所有常用词汇
  async preloadAll(source, target) {
    await preloadTranslations(source, target, this.commonTexts)
  },
  
  // 预加载指定页面的常用词汇
  async preloadPage(pageName, source, target) {
    // 可以根据不同页面添加特定的预加载词汇
    const pageTextsMap = {
      home: ['首页', '团队简介', '新闻动态', '学术成果', '加载中...', '暂无数据'],
      members: ['团队成员', '指导教师', '专任教师', '研究生', '校友', '个人简介', '教育经历', '工作经历', '研究方向'],
      publications: ['学术成果', '阶段成就', '代表论文', '代表专利', '代表奖励', '合作伙伴', '研究成果统计', 'PDF下载', 'DOI链接', '化工TOP', '化学2区', 'EI'],
      projects: ['科研项目', '项目名称', '角色', '级别', '起止时间'],
      gallery: ['电子相册', '学术会议', '团队活动', '获奖荣誉', '毕业留念', '图片预览', '分类', '描述', '上传日期', '关闭'],
      recruitment: ['招贤纳士', '欢迎加入介质过程强化团队', '探索催化反应工程的奥秘，共创绿色化工的未来', '招生专业', '课题组优势', '招生要求', '申请流程'],
      about: ['关于我们', '联系方式', '地址', '邮编', '电话', '邮箱']
    }
    
    const pageTexts = pageTextsMap[pageName] || []
    await preloadTranslations(source, target, pageTexts)
  }
}

// 导出性能监控器
export const translationPerformance = performanceMonitor