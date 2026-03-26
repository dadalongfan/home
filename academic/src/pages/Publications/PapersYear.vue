<template>
  <div class="papers-year-page">
    <!-- 返回按钮 -->
    <div class="back-section">
      <el-button @click="goBack" type="default" :icon="ArrowLeft">{{ backButtonText }}</el-button>
    </div>

    <!-- 加载状态 -->
    <div v-if="loading" class="loading-container">
      <el-icon class="is-loading" :size="40"><Loading /></el-icon>
      <p>{{ $t('common.loading') }}</p>
    </div>

    <!-- 错误提示 -->
    <el-alert
      v-else-if="error"
      type="error"
      :title="error"
      :closable="false"
      class="error-alert"
    />

    <template v-else>
      <!-- 年份标题 -->
      <div class="year-header-section">
        <h1 class="year-title">{{ currentYear }}{{ $t('publications.papersYearSuffix') }}</h1>
        <span class="papers-count">{{ filteredPapers.length }} {{ $t('publications.papersCount') }}</span>
      </div>

      <!-- 论文列表 -->
      <div class="papers-list">
        <div v-for="(paper, index) in filteredPapers" :key="index" class="paper-item">
          <div class="paper-number">[{{ index + 1 }}]</div>
          <div class="paper-content">
            <div class="paper-header">
              <h4 class="paper-title">{{ paper.title }}</h4>
              <div class="paper-tags">
                <el-tag v-if="paper.level === 'TOP'" type="danger" size="small">{{ $t('publications.topJournal') }}</el-tag>
                <el-tag v-else-if="paper.level === '2区'" type="warning" size="small">{{ $t('publications.zone2') }}</el-tag>
                <el-tag v-else type="info" size="small">{{ paper.level || 'EI' }}</el-tag>
              </div>
            </div>
            <div class="paper-author">{{ paper.authors }}</div>
            <div class="paper-journal">
              <strong>{{ paper.journal }}</strong>
              <span v-if="paper.year">, {{ paper.year }}</span>
              <span v-if="paper.volume">, <strong>{{ paper.volume }}</strong></span>
              <span v-if="paper.issue">({{ paper.issue }})</span>
              <span v-if="paper.pages">: {{ paper.pages }}</span>
            </div>
            <div class="paper-actions">
              <a
                v-if="paper.doi"
                href="#"
                class="paper-action-link"
                @click.prevent="handleDoiClick(paper.doi)"
              >
                <el-icon><Link /></el-icon>
                {{ $t('publications.doiLink') }}
              </a>
              <a
                v-if="paper.pdfUrl"
                href="#"
                class="paper-action-link"
                @click.prevent="handlePdfClick(paper.pdfUrl)"
              >
                <el-icon><Download /></el-icon>
                {{ $t('publications.pdfDownload') }}
              </a>
            </div>
          </div>
        </div>
      </div>

      <!-- 空状态 -->
      <el-empty
        v-if="filteredPapers.length === 0"
        :description="$t('publications.noPapersForYear')"
        :image-size="200"
      />
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, watch } from 'vue'
import { ArrowLeft, Link, Download, Loading } from '@element-plus/icons-vue'
import { getFullFileUrl } from '@/utils/api'
import { publicationsApi } from '@/api'
import { useTranslation } from '@/utils/i18n/useTranslation'
import i18n from '@/utils/i18n'

// 响应式数据
const loading = ref(true)
const error = ref('')
const currentYear = ref('')
const backButtonText = ref('')

// 监听语言变化
watch(() => i18n.global.locale.value, (newLocale) => {
  backButtonText.value = newLocale === 'en' ? 'Back to Publications' : '返回研究成果'
}, { immediate: true })

// 论文数据
const {
  originalData: originalPapers,
  displayData: papers,
  updateOriginalData: updatePapers,
  isTranslating
} = useTranslation([], {
  textFields: ['title', 'authors', 'journal']
})

// 根据年份筛选的论文
const filteredPapers = computed(() => {
  if (!currentYear.value) return []
  return papers.value.filter(paper => String(paper.year) === String(currentYear.value))
})

// 从URL获取参数
const getUrlParam = (name) => {
  const urlParams = new URLSearchParams(window.location.search)
  return urlParams.get(name)
}

// 返回上一页
const goBack = () => {
  window.location.href = './publications.html#section-papers'
}

// 处理DOI点击
const handleDoiClick = (doi) => {
  if (doi) {
    location.href = `https://doi.org/${doi}`
  }
}

// 处理PDF点击
const handlePdfClick = (pdfUrl) => {
  if (pdfUrl) {
    const fullPdfUrl = getFullFileUrl(pdfUrl)
    location.href = fullPdfUrl
  }
}

// 加载论文数据
const loadPapers = async () => {
  try {
    loading.value = true
    error.value = ''

    // 获取年份参数
    const year = getUrlParam('year')
    if (!year) {
      throw new Error('年份参数不存在')
    }
    currentYear.value = year

    const res = await publicationsApi.getPapers()

    if (res.code === 200 || res.data) {
      updatePapers(res.data || [])
    } else {
      error.value = res.message || '加载论文失败'
    }
  } catch (err) {
    console.error('加载论文失败:', err)
    error.value = err.message || '加载论文失败，请检查后端服务是否启动'
  } finally {
    loading.value = false
  }
}

// 组件挂载时加载数据
onMounted(() => {
  loadPapers()
})
</script>

<style scoped>
@import '../../assets/styles/variables.css';
@import '../../assets/styles/common.css';

.papers-year-page {
  animation: fadeIn 0.5s ease-in;
}

@keyframes fadeIn {
  from {
    opacity: 0;
    transform: translateY(20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.back-section {
  margin-bottom: 30px;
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

.year-header-section {
  display: flex;
  align-items: center;
  gap: 16px;
  margin-bottom: 30px;
  padding-bottom: 20px;
  border-bottom: 2px solid var(--primary-light);
}

.year-title {
  font-family: var(--font-serif);
  font-size: 28px;
  color: var(--primary-color);
  margin: 0;
}

.papers-count {
  font-size: 16px;
  color: var(--text-secondary);
  background: var(--bg-light);
  padding: 6px 16px;
  border-radius: var(--radius-md);
}

.papers-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-md);
}

.paper-item {
  display: flex;
  gap: var(--spacing-md);
  padding: var(--spacing-md);
  background: white;
  border-radius: var(--radius-md);
  border-left: 4px solid var(--primary-color);
  box-shadow: var(--shadow-sm);
  transition: all 0.3s ease;
}

.paper-item:hover {
  box-shadow: var(--shadow-md);
  transform: translateX(5px);
}

.paper-number {
  flex-shrink: 0;
  font-size: 18px;
  font-weight: 700;
  color: var(--primary-color);
  min-width: 50px;
}

.paper-content {
  flex: 1;
}

.paper-header {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
  margin-bottom: 8px;
  gap: 12px;
}

.paper-title {
  font-size: 18px;
  color: var(--text-primary);
  margin: 0;
  flex: 1;
  line-height: 1.5;
}

.paper-tags {
  flex-shrink: 0;
}

.paper-author {
  color: var(--text-secondary);
  font-size: 14px;
  margin-bottom: 8px;
  font-style: italic;
}

.paper-journal {
  color: var(--primary-color);
  font-size: 15px;
  margin-bottom: 8px;
  line-height: 1.6;
}

.paper-actions {
  display: flex;
  gap: 12px;
}

.paper-action-link {
  display: inline-flex;
  align-items: center;
  gap: 4px;
  font-size: 14px;
  color: var(--primary-color);
  text-decoration: none;
  transition: color 0.3s ease;
  cursor: pointer;
}

.paper-action-link:hover {
  color: var(--primary-dark);
  text-decoration: underline;
}

.paper-action-link svg {
  font-size: 14px;
}

@media (max-width: 768px) {
  .year-header-section {
    flex-direction: column;
    align-items: flex-start;
    gap: 10px;
  }

  .year-title {
    font-size: 24px;
  }

  .paper-header {
    flex-direction: column;
  }

  .paper-number {
    font-size: 16px;
    min-width: 40px;
  }
}
</style>
