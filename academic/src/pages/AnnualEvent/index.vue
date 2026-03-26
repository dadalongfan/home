<template>
  <div class="annual-event-page">
    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-icon class="is-loading" :size="40"><Loading /></el-icon>
      <p>加载中...</p>
    </div>

    <!-- 错误提示 -->
    <el-alert
      v-else-if="error"
      type="error"
      :title="error"
      :closable="false"
      class="error-alert"
    />

    <!-- 翻译状态 -->
    <div v-else-if="isTranslating" class="loading-container">
      <el-icon class="is-loading" :size="40"><Loading /></el-icon>
      <p>翻译中...</p>
    </div>

    <template v-else>
      <!-- 返回按钮 -->
      <div class="page-header-section">
        <el-button
          class="back-btn"
          @click="goBack"
        >
          <el-icon><ArrowLeft /></el-icon>
          返回新闻列表
        </el-button>
      </div>

      <!-- 年度大事件内容 -->
      <div v-if="eventData" class="event-content-card">
        <div class="event-header">
          <div class="event-icon">📅</div>
          <div class="event-title">{{ currentYear }}大事件</div>
        </div>
        <div class="event-body">
          <div class="rich-content" v-html="displayContent"></div>
        </div>
      </div>

      <!-- 空状态 -->
      <el-empty
        v-else
        description="暂无该年度的大事件数据"
        :image-size="200"
      >
        <el-button type="primary" @click="goBack">
          返回新闻列表
        </el-button>
      </el-empty>

    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ArrowLeft, Loading } from '@element-plus/icons-vue'
import { annualEventApi } from '@/api'
import { useTranslation } from '/src/utils/i18n/useTranslation'

// 响应式数据
const loading = ref(true)
const error = ref('')
const currentYear = ref('')

// 翻译支持
const {
  originalData: eventData,
  displayData: translatedData,
  updateOriginalData: updateEventData,
  isTranslating
} = useTranslation({}, {
  htmlFields: ['content']
})

// 显示内容（优先翻译后的）
const displayContent = computed(() => {
  return translatedData.value?.content || eventData.value?.content || ''
})

// 返回新闻列表
const goBack = () => {
  window.location.href = './news.html'
}

// 加载年度大事件数据
const loadEventData = async (year) => {
  try {
    loading.value = true
    error.value = ''

    const res = await annualEventApi.getByYear(year)

    if (res.code === 200) {
      if (res.data) {
        updateEventData(res.data)
      } else {
        updateEventData(null)
      }
    } else {
      error.value = res.message || '加载年度大事件失败'
    }
  } catch (err) {
    console.error('加载年度大事件失败:', err)
    error.value = '加载年度大事件失败，请检查后端服务是否启动'
  } finally {
    loading.value = false
  }
}

// 组件挂载时加载数据
onMounted(() => {
  // 从URL参数获取年份
  const urlParams = new URLSearchParams(window.location.search)
  const year = urlParams.get('year')

  if (year) {
    currentYear.value = year
    loadEventData(year)
  } else {
    // 如果没有年份参数，默认使用当前年份
    currentYear.value = new Date().getFullYear().toString()
    loadEventData(currentYear.value)
  }
})
</script>

<style scoped>
.annual-event-page {
  max-width: 900px;
  margin: 0 auto;
}

.loading-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 0;
  color: #999;
}

.error-alert {
  margin: 20px 0;
}

.page-header-section {
  margin-bottom: 30px;
}

.back-btn {
  margin-bottom: 20px;
  display: flex;
  align-items: center;
  gap: 8px;
}

.event-content-card {
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
  overflow: hidden;
  margin-bottom: 40px;
}

.event-header {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-light) 100%);
  padding: 30px 40px;
  display: flex;
  align-items: center;
  gap: 16px;
}

.event-icon {
  font-size: 40px;
}

.event-title {
  font-family: var(--font-serif);
  font-size: 24px;
  font-weight: 600;
  color: white;
}

.event-body {
  padding: 40px;
}

/* 富文本内容样式 */
.rich-content :deep(h1),
.rich-content :deep(h2),
.rich-content :deep(h3),
.rich-content :deep(h4) {
  color: var(--primary-color);
  margin: 24px 0 16px 0;
  font-family: var(--font-serif);
}

.rich-content :deep(h1) {
  font-size: 24px;
  border-bottom: 2px solid var(--primary-light);
  padding-bottom: 12px;
}

.rich-content :deep(h2) {
  font-size: 20px;
}

.rich-content :deep(h3) {
  font-size: 18px;
}

.rich-content :deep(p) {
  margin: 12px 0;
  line-height: 1.8;
  color: #444;
}

.rich-content :deep(ul),
.rich-content :deep(ol) {
  margin: 16px 0;
  padding-left: 24px;
}

.rich-content :deep(li) {
  margin: 8px 0;
  line-height: 1.8;
  color: #444;
}

.rich-content :deep(strong) {
  color: var(--primary-color);
  font-weight: 600;
}

.rich-content :deep(a) {
  color: var(--accent-color);
  text-decoration: none;
}

.rich-content :deep(a:hover) {
  text-decoration: underline;
}

.rich-content :deep(img) {
  max-width: 100%;
  height: auto;
  border-radius: 8px;
  margin: 16px 0;
}

.rich-content :deep(table) {
  width: 100%;
  border-collapse: collapse;
  margin: 16px 0;
}

.rich-content :deep(th),
.rich-content :deep(td) {
  border: 1px solid #e0e0e0;
  padding: 12px;
  text-align: left;
}

.rich-content :deep(th) {
  background: #f5f7fa;
  font-weight: 600;
  color: var(--primary-color);
}

/* 响应式 */
@media (max-width: 768px) {
  .event-header {
    padding: 20px 24px;
  }

  .event-icon {
    font-size: 32px;
  }

  .event-title {
    font-size: 20px;
  }

  .event-body {
    padding: 24px;
  }

  .rich-content :deep(h1) {
    font-size: 20px;
  }

  .rich-content :deep(h2) {
    font-size: 18px;
  }

  .rich-content :deep(h3) {
    font-size: 16px;
  }
}
</style>
