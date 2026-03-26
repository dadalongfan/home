<template>
  <div class="culture-page">
    <!-- 翻译状态 -->
    <div v-if="isTranslating" class="loading-container">
      <el-icon class="is-loading" :size="40"><Loading /></el-icon>
      <p>{{ $t('common.loading') }}</p>
    </div>

    <div v-else class="page-layout">
      <!-- 左侧导航栏 -->
      <PageSideNav
        :items="navItems"
        :active-id="activeSection"
        @item-click="scrollToSectionById"
      />

      <!-- 右侧内容区域 -->
      <div class="page-content">
        <!-- 团队风采 -->
        <div id="section-team-style" class="section-card">
          <h3 class="subsection-title">{{ $t('culture.teamStyle') }}</h3>
          
          <!-- 遍历分类显示相册 -->
          <div v-for="category in categoriesWithImages" :key="category.id" :id="`category-${category.id}`" class="team-style-category">
            <div class="category-header">
              <h4 class="category-name">{{ category.name }}</h4>
              <el-button
                :icon="sectionStates[category.id] ? ArrowUp : ArrowDown"
                circle
                size="small"
                @click="toggleSection(category.id)"
                class="toggle-btn"
              />
            </div>

            <transition name="section-collapse">
              <div v-show="sectionStates[category.id]" class="gallery-grid">
                <div
                  v-for="image in getCategoryImages(category.id)"
                  :key="image.id"
                  class="gallery-item"
                  @click="openImageModal(image)"
                >
                  <div class="image-container">
                    <img
                      :src="image.imageUrl"
                      :alt="image.description || category.name"
                      @error="handleImageError"
                      loading="lazy"
                    />
                    <div class="image-overlay">
                      <el-icon><ZoomIn /></el-icon>
                    </div>
                  </div>
                  <div class="image-caption">
                    {{ image.description || category.name }}
                    <div class="image-date">{{ image.uploadDate || $t('gallery.noDate') }}</div>
                  </div>
                </div>
              </div>
            </transition>
          </div>

          <!-- 空状态 -->
          <div v-if="!loading && categories.length === 0" class="empty-state">
            <el-empty :description="$t('gallery.empty')">
              <template #image>
                <div class="empty-icon">📸</div>
              </template>
            </el-empty>
          </div>
        </div>

        <!-- 研究征途 -->
        <div id="section-journey" class="section-card">
          <h3 class="subsection-title">{{ $t('culture.researchJourney') }}</h3>
          
          <div class="journey-list">
            <div
              v-for="journey in journeys"
              :key="journey.id"
              class="journey-item"
              @click="goToDetail(journey.id)"
            >
              <!-- 左侧日期盒子 -->
              <div class="journey-date-box">
                <div class="journey-day">{{ getDay(journey.createdAt) }}</div>
                <div class="journey-month-year">{{ getYearMonth(journey.createdAt) }}</div>
              </div>

              <!-- 右侧内容 -->
              <div class="journey-content">
                <!-- 封面图 -->
                <div v-if="journey.coverImage" class="journey-cover">
                  <img :src="journey.coverImage" :alt="journey.title" @error="handleCoverError" />
                </div>

                <!-- 文本内容 -->
                <div class="journey-text">
                  <h4 class="journey-title">{{ journey.title }}</h4>
                  <p v-if="journey.summary" class="journey-summary">{{ journey.summary }}</p>
                  <div class="journey-meta">
                    <span class="journey-action">{{ $t('journey.viewDetail') }}</span>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 空状态 -->
          <div v-if="!journeyLoading && journeys.length === 0" class="empty-state">
            <el-empty :description="$t('journey.empty')">
              <template #image>
                <div class="empty-icon">📅</div>
              </template>
            </el-empty>
          </div>
        </div>

        <!-- 研途趣事 -->
        <div id="section-daily" class="section-card">
          <h3 class="subsection-title">{{ $t('culture.dailyLife') }}</h3>
          
          <div class="moments-grid">
            <div
              v-for="moment in moments"
              :key="moment.id"
              class="moment-item"
              @click="openMomentModal(moment)"
            >
              <div class="image-container">
                <img
                  :src="moment.image"
                  :alt="moment.title"
                  @error="handleImageError"
                  loading="lazy"
                />
                <div class="image-overlay">
                  <el-icon><ZoomIn /></el-icon>
                </div>
              </div>
              <div class="image-caption">
                {{ moment.title }}
              </div>
            </div>
          </div>

          <!-- 空状态 -->
          <div v-if="!dailyLoading && moments.length === 0" class="empty-state">
            <el-empty :description="$t('daily.empty')">
              <template #image>
                <div class="empty-icon">📷</div>
              </template>
            </el-empty>
          </div>
        </div>
      </div>
    </div>

    <!-- 团队风采图片查看模态框 -->
    <el-dialog
      v-model="imageModalVisible"
      :title="selectedImage.description || $t('gallery.preview')"
      width="80%"
      :show-close="true"
      :close-on-click-modal="true"
      @closed="closeImageModal"
      class="image-modal"
    >
      <div class="image-modal-content">
        <img
          :src="selectedImage.imageUrl"
          :alt="selectedImage.description || $t('gallery.preview')"
          @error="handleImageError"
          class="modal-image"
        />
      </div>
      <template #footer>
        <div class="modal-footer">
          <div class="image-info">
            <p><strong>{{ $t('gallery.category') }}：</strong>{{ getCategoryInfo(selectedImage.categoryId)?.name || $t('gallery.unknown') }}</p>
            <p v-if="selectedImage.description"><strong>{{ $t('gallery.description') }}：</strong>{{ selectedImage.description }}</p>
            <p v-if="selectedImage.uploadDate"><strong>{{ $t('gallery.uploadDate') }}：</strong>{{ selectedImage.uploadDate }}</p>
          </div>
          <el-button @click="closeImageModal">{{ $t('common.close') }}</el-button>
        </div>
      </template>
    </el-dialog>

    <!-- 研途趣事图片查看弹窗 -->
    <el-dialog
      v-model="momentModalVisible"
      :title="selectedMoment.title"
      width="80%"
      :show-close="true"
      :close-on-click-modal="true"
      @closed="closeMomentModal"
      class="image-modal"
    >
      <div class="image-modal-content">
        <img
          :src="selectedMoment.image"
          :alt="selectedMoment.title"
          @error="handleImageError"
          class="modal-image"
        />
      </div>
      <template #footer>
        <el-button @click="closeMomentModal">{{ $t('common.close') }}</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted, computed } from 'vue'
import { ArrowUp, ArrowDown, ZoomIn, Loading } from '@element-plus/icons-vue'
import { galleryApi, researchJourneyApi } from '@/api'
import { dailyMomentApi } from '@/api/dailyMoment'
import { API_BASE_URL } from '@/config'
import { useTranslation } from '@/utils/i18n/useTranslation'
import PageSideNav from '@/components/PageSideNav.vue'

// ========== 团队风采相关 ==========
const loading = ref(false)
const imageModalVisible = ref(false)
const selectedImage = ref({})

// 使用通用翻译逻辑处理分类
const {
  originalData: originalCategories,
  displayData: categories,
  updateOriginalData: updateCategories,
  isTranslating: isTranslatingCategories
} = useTranslation([], {
  textFields: ['name']
})

// 图片数据按分类组织
const images = ref({})

// 使用通用翻译逻辑处理所有图片
const {
  originalData: originalImages,
  displayData: allImages,
  updateOriginalData: updateAllImages,
  isTranslating: isTranslatingImages
} = useTranslation([], {
  textFields: ['description']
})

// 只返回有图片的分类
const categoriesWithImages = computed(() => {
  return categories.value.filter(category => {
    const categoryImages = images.value[category.id] || []
    return categoryImages.length > 0
  })
})

// 栏目展开/收起状态
const sectionStates = ref({})

// 切换栏目显示状态
const toggleSection = (categoryId) => {
  sectionStates.value[categoryId] = !sectionStates.value[categoryId]
}

// 获取分类对应的图片
const getCategoryImages = (categoryId) => {
  return images.value[categoryId] || []
}

// 获取分类信息
const getCategoryInfo = (categoryId) => {
  return categories.value.find(c => c.id === categoryId)
}

// 打开图片模态框
const openImageModal = (image) => {
  selectedImage.value = image
  imageModalVisible.value = true
}

// 关闭图片模态框
const closeImageModal = () => {
  imageModalVisible.value = false
  selectedImage.value = {}
}

// 加载团队风采数据
const loadTeamStyleData = async () => {
  try {
    loading.value = true

    // 并行加载分类和图片数据
    const [categoriesRes, allImagesRes] = await Promise.all([
      galleryApi.getCategories(),
      galleryApi.getImages()
    ])

    // 更新分类数据
    const categoriesData = categoriesRes.data || []
    updateCategories(categoriesData)

    // 更新所有图片数据
    const allImagesData = allImagesRes.data || []
    await updateAllImages(allImagesData)

    // 按分类组织图片数据
    const imagesByCategory = {}
    categories.value.forEach(category => {
      imagesByCategory[category.id] = []
    })

    // 分配图片到对应分类
    allImages.value.forEach(image => {
      if (image.categoryId && imagesByCategory[image.categoryId]) {
        imagesByCategory[image.categoryId].push(image)
      }
    })

    images.value = imagesByCategory

    // 初始化分类展开状态
    categories.value.forEach(category => {
      if (sectionStates.value[category.id] === undefined) {
        sectionStates.value[category.id] = true
      }
    })
  } catch (error) {
    console.error('加载团队风采数据失败:', error)
  } finally {
    loading.value = false
  }
}

// ========== 研究征途相关 ==========
const journeyLoading = ref(false)

// 使用通用翻译逻辑处理征途列表
const {
  originalData: journeys,
  displayData: translatedJourneys,
  updateOriginalData: updateJourneys,
  isTranslating: isTranslatingJourneys
} = useTranslation([], {
  textFields: ['title', 'summary']
})

// 加载征途列表
const loadJourneys = async () => {
  try {
    journeyLoading.value = true
    const res = await researchJourneyApi.getList({ page: 1, pageSize: 100 })
    if (res.code === 200 && res.data) {
      const journeysData = res.data.records || []
      await updateJourneys(journeysData)
    }
  } catch (error) {
    console.error('加载征途数据失败:', error)
  } finally {
    journeyLoading.value = false
  }
}

// 跳转到详情页
const goToDetail = (id) => {
  window.location.href = `./journey-detail.html?id=${id}`
}

// 获取日期（日）
const getDay = (dateString) => {
  if (!dateString) return '--'
  const date = new Date(dateString)
  return String(date.getDate()).padStart(2, '0')
}

// 获取年月
const getYearMonth = (dateString) => {
  if (!dateString) return '----'
  const date = new Date(dateString)
  const year = date.getFullYear()
  const month = String(date.getMonth() + 1).padStart(2, '0')
  return `${year}-${month}`
}

// 封面图加载失败处理
const handleCoverError = (event) => {
  event.target.style.display = 'none'
}

// ========== 研途趣事相关 ==========
const dailyLoading = ref(false)
const momentModalVisible = ref(false)
const selectedMoment = ref({})

// 使用通用翻译逻辑处理趣事数据
const {
  originalData: originalMoments,
  displayData: moments,
  updateOriginalData: updateMoments,
  isTranslating: isTranslatingMoments
} = useTranslation([], {
  textFields: ['title']
})

// 加载趣事数据
const loadMoments = async () => {
  try {
    dailyLoading.value = true

    const res = await dailyMomentApi.getList()
    const momentsData = res.data || []

    // 处理图片URL，转换为完整URL
    const processedData = momentsData.map(moment => {
      if (moment.image && !moment.image.startsWith('http://') && !moment.image.startsWith('https://')) {
        moment.image = `${API_BASE_URL}${moment.image}`
      }
      return moment
    })

    await updateMoments(processedData)
  } catch (error) {
    console.error('加载趣事数据失败:', error)
  } finally {
    dailyLoading.value = false
  }
}

// 打开趣事弹窗
const openMomentModal = (moment) => {
  selectedMoment.value = moment
  momentModalVisible.value = true
}

// 关闭趣事弹窗
const closeMomentModal = () => {
  momentModalVisible.value = false
  selectedMoment.value = {}
}

// ========== 公共方法 ==========
// 图片加载失败处理
const handleImageError = (event) => {
  event.target.src = 'https://via.placeholder.com/400x300/cccccc/666666?text=Image+Error'
}

// 计算是否正在翻译
const isTranslating = computed(() =>
  isTranslatingCategories.value || 
  isTranslatingImages.value || 
  isTranslatingJourneys.value ||
  isTranslatingMoments.value
)

// 导航项
const navItems = computed(() => [
  { id: 'section-team-style', label: '团队风采' },
  { id: 'section-journey', label: '研究征途' },
  { id: 'section-daily', label: '研途趣事' }
])

// 当前活动区块
const activeSection = ref('section-team-style')

// 点击导航项滚动到对应区块
const scrollToSectionById = (id) => {
  const targetElement = document.getElementById(id)
  if (targetElement) {
    targetElement.scrollIntoView({
      behavior: 'smooth',
      block: 'start'
    })
    activeSection.value = id
  }
}

// 监听页面滚动，高亮当前可见区块
let scrollTimer = null
const handleScroll = () => {
  if (scrollTimer) return
  scrollTimer = setTimeout(() => {
    const sections = ['section-team-style', 'section-journey', 'section-daily']
    for (const sectionId of sections) {
      const element = document.getElementById(sectionId)
      if (element) {
        const rect = element.getBoundingClientRect()
        if (rect.top <= 150 && rect.bottom >= 150) {
          activeSection.value = sectionId
          break
        }
      }
    }
    scrollTimer = null
  }, 100)
}

// ESC键关闭模态框
const handleKeydown = (event) => {
  if (event.key === 'Escape') {
    if (imageModalVisible.value) closeImageModal()
    if (momentModalVisible.value) closeMomentModal()
  }
}

onMounted(() => {
  loadTeamStyleData()
  loadJourneys()
  loadMoments()
  
  document.addEventListener('keydown', handleKeydown)
  window.addEventListener('scroll', handleScroll, { passive: true })
})

onUnmounted(() => {
  document.removeEventListener('keydown', handleKeydown)
  window.removeEventListener('scroll', handleScroll)
})
</script>

<style scoped>
@import '/src/assets/styles/variables.css';
@import '/src/assets/styles/common.css';

.culture-page {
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

/* 页面布局 */
.page-layout {
  display: flex;
  gap: 24px;
  position: relative;
}

.page-content {
  flex: 1;
  min-width: 0;
}

/* 响应式 */
@media (max-width: 1024px) {
  .page-layout {
    flex-direction: column;
  }
}

.section-card {
  background: white;
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  padding: var(--spacing-md);
  margin-bottom: var(--spacing-md);
  transition: all 0.3s ease;
}

.section-card:hover {
  box-shadow: var(--shadow-md);
}

.subsection-title {
  font-family: var(--font-serif);
  font-size: 24px;
  color: var(--primary-color);
  margin: 0 0 var(--spacing-md) 0;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--primary-light);
}

/* ========== 团队风采样式 ========== */
.team-style-category {
  margin-bottom: var(--spacing-md);
}

.team-style-category:last-child {
  margin-bottom: 0;
}

.category-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: var(--spacing-sm);
  padding-bottom: 8px;
  border-bottom: 1px solid var(--border-color);
}

.category-name {
  font-family: var(--font-serif);
  font-size: 18px;
  color: var(--text-primary);
  margin: 0;
}

.toggle-btn {
  transition: all 0.3s ease;
  color: var(--primary-color);
  border: 1px solid var(--primary-light);
  background: white;
  flex-shrink: 0;
}

.toggle-btn:hover {
  background: var(--primary-color);
  color: white;
  transform: scale(1.1);
  box-shadow: var(--shadow-md);
}

/* 折叠/展开过渡动画 */
.section-collapse-enter-active,
.section-collapse-leave-active {
  transition: all 0.3s ease;
  overflow: hidden;
}

.section-collapse-enter-from,
.section-collapse-leave-to {
  opacity: 0;
  transform: translateY(-10px);
  max-height: 0;
  margin: 0;
}

.section-collapse-enter-to,
.section-collapse-leave-from {
  opacity: 1;
  transform: translateY(0);
  max-height: 2000px;
}

.gallery-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: var(--spacing-md);
}

.gallery-item {
  position: relative;
  overflow: hidden;
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  transition: all 0.3s ease;
  cursor: pointer;
  height: 240px;
  display: flex;
  flex-direction: column;
}

.gallery-item:hover {
  transform: translateY(-5px);
  box-shadow: var(--shadow-lg);
}

.gallery-item .image-container {
  position: relative;
  flex: 1;
  overflow: hidden;
}

.gallery-item .image-container img {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
  background-color: #f5f5f5;
}

.gallery-item .image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
  color: white;
  font-size: 24px;
}

.gallery-item:hover .image-overlay {
  opacity: 1;
}

.gallery-item:hover .image-container img {
  transform: scale(1.05);
}

.gallery-item .image-caption {
  padding: 8px 12px;
  background: white;
  text-align: center;
  font-size: 13px;
  color: var(--text-secondary);
  border-top: 1px solid var(--border-color);
  height: 50px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  overflow: hidden;
}

.image-date {
  font-size: 11px;
  color: var(--text-tertiary);
  margin-top: 2px;
}

/* ========== 研究征途样式 ========== */
.journey-list {
  display: flex;
  flex-direction: column;
  gap: var(--spacing-md);
}

.journey-item {
  display: flex;
  background: white;
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  overflow: hidden;
  transition: all 0.3s ease;
  cursor: pointer;
  height: 160px;
}

.journey-item:hover {
  box-shadow: var(--shadow-md);
  transform: translateY(-2px);
}

/* 左侧日期盒子 */
.journey-date-box {
  min-width: 80px;
  background: linear-gradient(135deg, var(--primary-color), var(--primary-light));
  color: white;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 15px;
  text-align: center;
}

.journey-day {
  font-size: 28px;
  font-weight: 700;
  line-height: 1;
}

.journey-month-year {
  font-size: 12px;
  margin-top: 4px;
  opacity: 0.9;
}

/* 右侧内容 */
.journey-content {
  flex: 1;
  display: flex;
  padding: var(--spacing-md);
  gap: var(--spacing-md);
}

/* 封面图 */
.journey-cover {
  width: 160px;
  height: 100%;
  flex-shrink: 0;
  border-radius: var(--radius-sm);
  overflow: hidden;
}

.journey-cover img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

/* 文本内容 */
.journey-text {
  flex: 1;
  display: flex;
  flex-direction: column;
}

.journey-title {
  font-family: var(--font-serif);
  font-size: 20px;
  font-weight: 600;
  color: var(--text-primary);
  margin: 0 0 12px 0;
}

.journey-summary {
  font-size: 14px;
  color: var(--text-secondary);
  line-height: 1.6;
  margin: 0;
  display: -webkit-box;
  -webkit-line-clamp: 2;
  -webkit-box-orient: vertical;
  overflow: hidden;
  height: 45px;
}

.journey-meta {
  margin-top: auto;
  padding-top: 8px;
}

.journey-action {
  color: var(--primary-color);
  font-size: 14px;
  font-weight: 500;
}

/* ========== 研途趣事样式 ========== */
.moments-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

.moment-item {
  position: relative;
  overflow: hidden;
  border-radius: var(--radius-md);
  box-shadow: var(--shadow-sm);
  transition: all 0.3s ease;
  cursor: pointer;
  background: white;
}

.moment-item:hover {
  transform: translateY(-5px);
  box-shadow: var(--shadow-lg);
}

.moment-item .image-container {
  position: relative;
  padding-top: 66.67%; /* 3:2 比例 */
  overflow: hidden;
  background: #f5f5f5;
}

.moment-item .image-container img {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  object-fit: contain;
  transition: transform 0.3s ease;
}

.moment-item .image-overlay {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s ease;
  color: white;
  font-size: 32px;
}

.moment-item:hover .image-overlay {
  opacity: 1;
}

.moment-item:hover .image-container img {
  transform: scale(1.02);
}

.moment-item .image-caption {
  padding: 16px;
  text-align: center;
  font-size: 16px;
  color: var(--text-primary);
  border-top: 1px solid var(--border-color);
  background: white;
}

/* ========== 公共样式 ========== */
.loading-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 60px 20px;
  color: var(--text-secondary);
}

.empty-state {
  padding: 40px 0;
}

.empty-icon {
  font-size: 96px;
  margin-bottom: var(--spacing-md);
}

.modal-image {
  max-width: 100%;
  max-height: 70vh;
  object-fit: contain;
}

.modal-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.image-info {
  flex: 1;
}

.image-info p {
  margin: 4px 0;
}

/* 模态框样式 */
:deep(.image-modal .el-dialog__header) {
  padding: 20px 20px 10px;
}

:deep(.image-modal .el-dialog__body) {
  padding: 0 20px 20px;
}

:deep(.image-modal .el-dialog__footer) {
  padding: 10px 20px 20px;
}

/* 响应式设计 */
@media (max-width: 768px) {
  .gallery-grid {
    grid-template-columns: repeat(2, 1fr);
  }

  .journey-content {
    flex-direction: column;
  }

  .journey-cover {
    width: 100%;
    height: 150px;
  }

  .journey-date-box {
    min-width: 60px;
    padding: 10px;
  }

  .journey-day {
    font-size: 20px;
  }

  .journey-title {
    font-size: 18px;
  }

  .moments-grid {
    grid-template-columns: repeat(2, 1fr);
    gap: 16px;
  }
}

@media (max-width: 480px) {
  .gallery-grid {
    grid-template-columns: 1fr;
  }

  .moments-grid {
    grid-template-columns: 1fr;
  }
}
</style>
