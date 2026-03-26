<template>
  <div class="member-detail">
    <!-- 返回按钮 -->
    <div class="back-section">
      <el-button @click="goBack" type="default" :icon="ArrowLeft">{{ $t('common.back') }}</el-button>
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

    <template v-else-if="member">
      <!-- 成员详情 -->
      <div class="member-content">
        <!-- 左侧：头像和基本信息 -->
        <div class="member-sidebar">
          <div class="member-avatar-large">
            <img v-if="member.avatarUrl" :src="member.avatarUrl" :alt="member.name" />
            <div v-else class="avatar-placeholder-large">{{ member.name?.charAt(0) || '成' }}</div>
          </div>
          
          <div class="member-basic-info">
            <h1 class="member-name">{{ member.name }}</h1>
            <p v-if="member.roleName" class="member-role">{{ member.roleName }}</p>
            <p v-if="member.enrollmentYear" class="member-enrollment">{{ $t('members.enrollmentYear') }}: {{ member.enrollmentYear }}</p>
            <p v-if="member.major" class="member-major">{{ $t('members.major') }}: {{ member.major }}</p>
            <p v-if="member.researchDirection" class="member-major">{{ $t('members.researchDirection') }}: {{ member.researchDirection }}</p>
            <p v-if="member.destination" class="member-major">{{ $t('members.destination') }}: {{ member.destination }}</p>
            
            <div class="member-contact">
              <p v-if="member.email" class="contact-item">
                <el-icon><Message /></el-icon>
                <span>{{ member.email }}</span>
              </p>
              <p v-if="member.phone" class="contact-item">
                <el-icon><Phone /></el-icon>
                <span>{{ member.phone }}</span>
              </p>
            </div>

            <div v-if="member.honors" class="member-honors">
              <el-tag type="success" size="large">{{ member.honors }}</el-tag>
            </div>

            <!-- 个人简介 -->
            <div v-if="member.bio" class="sidebar-bio-section">
              <h3 class="sidebar-bio-title">{{ $t('members.bio') }}</h3>
              <p class="sidebar-bio-content">{{ member.bio }}</p>
            </div>
          </div>
        </div>

        <!-- 右侧：详细介绍 -->
        <div class="member-main">
          <!-- 详细介绍（富文本） -->
          <div v-if="member.detailContent" class="info-section">
            <h2 class="section-title">{{ $t('members.detail') }}</h2>
            <div class="detail-content" v-html="member.detailContent"></div>
          </div>
        </div>
      </div>
    </template>

    <!-- 成员不存在 -->
    <el-empty
      v-else
      :description="$t('members.notFound')"
      :image-size="200"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ArrowLeft, Loading, Message, Phone } from '@element-plus/icons-vue'
import { membersApi } from '@/api'

// 响应式数据
const loading = ref(true)
const error = ref('')
const member = ref(null)

// 从URL获取参数
const getUrlParam = (name) => {
  const urlParams = new URLSearchParams(window.location.search)
  return urlParams.get(name)
}

// 返回列表
const goBack = () => {
  window.location.href = './members.html'
}

// 加载成员详情
const loadMemberDetail = async () => {
  try {
    loading.value = true
    error.value = ''

    const memberId = getUrlParam('id')
    if (!memberId) {
      throw new Error('成员ID不存在')
    }

    const res = await membersApi.getDetail(memberId)

    if (res.code === 200) {
      member.value = res.data
      console.log('成员详情加载成功:', member.value)
    } else {
      error.value = res.message || '加载成员详情失败'
    }
  } catch (err) {
    console.error('加载成员详情失败:', err)
    error.value = err.message || '加载成员详情失败'
  } finally {
    loading.value = false
  }
}

// 组件挂载时加载数据
onMounted(() => {
  loadMemberDetail()
})
</script>

<style scoped>
.member-detail {
  max-width: 1200px;
  margin: 0 auto;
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

.member-content {
  display: flex;
  gap: 40px;
  background: white;
  padding: 40px;
  border-radius: 16px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.08);
}

/* 左侧侧边栏 */
.member-sidebar {
  flex: 0 0 300px;
  text-align: center;
}

.member-avatar-large {
  width: 200px;
  height: 250px;
  margin: 0 auto 24px;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 8px 24px rgba(45, 74, 106, 0.2);
  border: 3px solid #fff;
}

.member-avatar-large img {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.avatar-placeholder-large {
  width: 100%;
  height: 100%;
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-light) 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 72px;
  font-weight: 600;
}

.member-basic-info {
  padding: 0 10px;
}

.member-name {
  font-size: 28px;
  color: var(--primary-color);
  margin: 0 0 12px 0;
  font-weight: 600;
}

.member-role {
  font-size: 16px;
  color: var(--primary-light);
  margin: 0 0 8px 0;
  font-weight: 500;
}

.member-enrollment {
  font-size: 14px;
  color: #666;
  margin: 0 0 8px 0;
}

.member-major {
  font-size: 14px;
  color: #666;
  margin: 0 0 16px 0;
}

.member-contact {
  margin: 20px 0;
  text-align: center;
}

.contact-item {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 10px;
  margin: 10px 0;
  color: #555;
  font-size: 14px;
}

.contact-item .el-icon {
  color: var(--primary-light);
  font-size: 16px;
}

.member-honors {
  margin-top: 20px;
}

/* 个人简介区域 */
.sidebar-bio-section {
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid #eee;
  text-align: left;
}

.sidebar-bio-title {
  font-size: 16px;
  color: var(--primary-color);
  margin: 0 0 10px 0;
  font-weight: 600;
  text-align: center;
}

.sidebar-bio-content {
  font-size: 14px;
  line-height: 1.6;
  color: #555;
  margin: 0;
  text-align: left;
}

/* 右侧主内容 */
.member-main {
  flex: 1;
  min-width: 0;
}

.info-section {
  margin-bottom: 30px;
}

.info-section:last-child {
  margin-bottom: 0;
}

.section-title {
  font-size: 20px;
  color: var(--primary-color);
  margin: 0 0 16px 0;
  padding-bottom: 10px;
  border-bottom: 2px solid var(--primary-light);
  font-weight: 600;
}

.section-content {
  font-size: 15px;
  line-height: 1.8;
  color: #444;
  margin: 0;
}

/* 富文本内容样式 */
.detail-content {
  font-size: 15px;
  line-height: 1.8;
  color: #444;
}

.detail-content :deep(p) {
  margin-bottom: 15px;
}

.detail-content :deep(img) {
  max-width: 100%;
  height: auto;
  margin: 15px 0;
  border-radius: 8px;
}

.detail-content :deep(h2),
.detail-content :deep(h3),
.detail-content :deep(h4) {
  color: var(--primary-color);
  margin: 25px 0 15px 0;
}

.detail-content :deep(ul),
.detail-content :deep(ol) {
  margin: 15px 0;
  padding-left: 25px;
}

.detail-content :deep(li) {
  margin: 8px 0;
}

.detail-content :deep(a) {
  color: var(--accent-color);
  text-decoration: none;
}

.detail-content :deep(a:hover) {
  text-decoration: underline;
}

/* 响应式设计 */
@media (max-width: 968px) {
  .member-content {
    flex-direction: column;
    gap: 30px;
    padding: 30px;
  }

  .member-sidebar {
    flex: 1;
  }

  .member-avatar-large {
    width: 150px;
    height: 188px;
  }
}

@media (max-width: 576px) {
  .member-detail {
    padding: 0;
  }

  .member-content {
    padding: 20px;
  }

  .member-name {
    font-size: 24px;
  }

  .section-title {
    font-size: 18px;
  }
}
</style>
