<template>
  <div class="members-page" :class="{ 'page-loading': loading || isTranslating }">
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

    <!-- 翻译状态 -->
    <div v-else-if="isTranslating" class="loading-container">
      <el-icon class="is-loading" :size="40"><Loading /></el-icon>
      <p>{{ $t('common.loading') }}</p>
    </div>

    <template v-else>
      <div class="members-layout">
        <!-- 左侧固定导航菜单 -->
        <PageSideNav
          v-if="navItems.length > 0"
          :items="navItems"
          :active-id="activeRole ? `role-${activeRole}` : 'role-unassigned'"
          @item-click="handleNavClick"
        />

        <!-- 右侧内容区域 -->
        <div class="members-content">
        <!-- 按角色分组展示 -->
        <template v-for="group in membersByRole" :key="group.roleId">
        <div
          v-if="group && group.members && group.members.length > 0"
          class="section-card"
          :id="group.roleId ? `role-${group.roleId}` : 'role-unassigned'"
        >
          <h3 class="subsection-title">{{ group.roleName }}</h3>

          <!-- 统一使用指导教师样式 -->
          <div class="members-grid-two">
            <div v-for="member in group.members" :key="member.id" 
                 class="teacher-card-unified"
                 :class="{ 'is-clickable': group.isClickable }"
                 @click="group.isClickable && goToMemberDetail(member.id)">
              <template v-if="displayMemberById(member.id)">
                <div class="teacher-photo">
                  <img v-if="displayMemberById(member.id).avatarUrl" :src="displayMemberById(member.id).avatarUrl" :alt="displayMemberById(member.id).name" />
                  <div v-else class="avatar-placeholder">{{ displayMemberById(member.id).name?.charAt(0) || '导' }}</div>
                </div>
                <div class="teacher-info">
                  <h4>{{ displayMemberById(member.id).name }}</h4>
                  <p v-if="displayMemberById(member.id).enrollmentYear" class="teacher-title">{{ $t('members.enrollmentYear') }}：{{ displayMemberById(member.id).enrollmentYear }}</p>
                  <p v-if="displayMemberById(member.id).major" class="teacher-desc">{{ $t('members.major') }}：{{ displayMemberById(member.id).major }}</p>
                  <p v-if="displayMemberById(member.id).destination" class="teacher-desc">{{ $t('members.destination') }}：{{ displayMemberById(member.id).destination }}</p>
                  <p v-if="displayMemberById(member.id).bio" class="teacher-desc">{{ displayMemberById(member.id).bio }}</p>
                  <p v-if="displayMemberById(member.id).researchDirection" class="teacher-desc">{{ $t('members.researchDirection') }}：{{ displayMemberById(member.id).researchDirection }}</p>
                  <p v-if="displayMemberById(member.id).email" class="teacher-desc">
                    <el-icon><Message /></el-icon>
                    {{ displayMemberById(member.id).email }}
                  </p>
                </div>
              </template>
            </div>
          </div>
        </div>
        </template>

        <!-- 空状态 -->
        <el-empty
          v-if="membersByRole.length === 0 || membersByRole.every(g => g.members.length === 0)"
          :description="$t('members.noData')"
          :image-size="200"
        />
        </div>
      </div>
    </template>
  </div>
</template>

<script setup>
import { ref, computed, onMounted, onUnmounted, nextTick, watch } from 'vue'
import { useI18n } from 'vue-i18n'
import { Loading, Message } from '@element-plus/icons-vue'
import { membersApi } from '@/api'
import { API_BASE_URL } from '@/config'
import { useTranslation } from '@/utils/i18n/useTranslation'
import { getBatchTranslation } from '@/utils/i18n/translationService'
import PageSideNav from '@/components/PageSideNav.vue'

const { locale } = useI18n()

// 响应式数据
const loading = ref(true)
const error = ref('')
const rolesList = ref([])
const activeRole = ref(null) // 当前激活的角色

// 使用通用翻译逻辑
const {
  originalData: originalMembers,
  displayData: allMembers,
  updateOriginalData,
  isTranslating
} = useTranslation([], {
  textFields: ['name', 'bio', 'researchDirection', 'honors', 'roleName']
})

// 根据ID查找翻译后的成员信息
const displayMemberById = (id) => {
  return allMembers.value.find(m => m.id === id)
}

// 按角色分组的成员
const membersByRole = computed(() => {
  const groups = []

  // 按角色排序顺序遍历
  for (const role of rolesList.value) {
    if (!role) continue
    const roleMembers = originalMembers.value.filter(m => m && m.roleId === role.id)
    if (roleMembers.length > 0) {
      groups.push({
        roleId: role.id,
        roleName: role.name,
        isClickable: role.isClickable,
        members: roleMembers
      })
    }
  }

  // 添加未分配角色的成员
  const unassignedMembers = originalMembers.value.filter(m => m && !m.roleId)
  if (unassignedMembers.length > 0) {
    groups.push({
      roleId: null,
      roleName: '其他成员',
      isClickable: false,
      members: unassignedMembers
    })
  }

  return groups
})

// 翻译后的角色名称映射
const translatedRoleNames = ref({})

// 翻译角色名称
const translateRoleNames = async () => {
  const roleNames = membersByRole.value.map(g => g.roleName)
  if (roleNames.length === 0) return
  
  try {
    // 根据当前语言确定翻译方向
    const sourceLang = 'zh'
    const targetLang = locale.value === 'en' ? 'en' : 'zh'
    const translated = await getBatchTranslation(roleNames, sourceLang, targetLang)
    const mapping = {}
    membersByRole.value.forEach((group, index) => {
      mapping[group.roleName] = translated[index] || group.roleName
    })
    translatedRoleNames.value = mapping
  } catch (error) {
    console.error('翻译角色名称失败:', error)
  }
}

// 导航项
const navItems = computed(() => {
  return membersByRole.value.map(group => ({
    id: group.roleId ? `role-${group.roleId}` : 'role-unassigned',
    label: translatedRoleNames.value[group.roleName] || group.roleName
  }))
})

// 处理导航点击
const handleNavClick = (id) => {
  const roleId = id === 'role-unassigned' ? null : parseInt(id.replace('role-', ''))
  scrollToRole(roleId)
}

// 跳转到成员详情页
const goToMemberDetail = (memberId) => {
  window.location.href = `member-detail.html?id=${memberId}`
}

// 加载角色列表
const loadRoles = async () => {
  try {
    const res = await membersApi.getRoles()
    if (res.code === 200) {
      // 只显示可见的角色
      rolesList.value = (res.data || []).filter(role => role.isVisible !== false)
    }
  } catch (err) {
    console.error('加载角色列表失败:', err)
    // 使用默认角色
    rolesList.value = [
      { id: 1, name: '指导教师' },
      { id: 2, name: '专任教师' },
      { id: 3, name: '研究生' },
      { id: 4, name: '校友' }
    ]
  }
}

// 加载成员数据
const loadMembers = async () => {
  try {
    loading.value = true
    error.value = ''

    // 先加载角色
    await loadRoles()

    // 再加载成员
    const res = await membersApi.getListByRole()

    if (res.code === 200) {
      const members = res.data || []

      // 处理成员头像URL，转换为完整URL
      const processedMembers = members.map(member => {
        if (member.avatarUrl && !member.avatarUrl.startsWith('http://') && !member.avatarUrl.startsWith('https://')) {
          member.avatarUrl = `${API_BASE_URL}${member.avatarUrl}`
        }
        return member
      })

      updateOriginalData(processedMembers)
      console.log('成员数据加载成功:', processedMembers.length, '条')
    } else {
      error.value = res.message || '加载成员失败'
    }
  } catch (err) {
    console.error('加载成员失败:', err)
    error.value = '加载成员失败，请检查后端服务是否启动'

    // 如果API调用失败，使用示例数据
    const exampleData = [
      {
        id: 1,
        name: '夏铭',
        roleId: 1,
        roleName: '指导教师',
        avatarUrl: '/照片.png',
        bio: '南京工业大学化工学院',
        researchDirection: '催化反应工程'
      }
    ]
    updateOriginalData(exampleData)
  } finally {
    loading.value = false
  }
}

// 解析URL参数并跳转到指定角色
const scrollToRoleSection = () => {
  setTimeout(() => {
    const urlParams = new URLSearchParams(window.location.search)
    const roleId = urlParams.get('role')
    if (roleId) {
      const targetElement = document.getElementById(`role-${roleId}`)
      if (targetElement) {
        targetElement.scrollIntoView({
          behavior: 'auto',
          block: 'start'
        })
        activeRole.value = parseInt(roleId)
        console.log(`跳转到角色: ${roleId}`)
      } else {
        console.warn(`未找到角色卡片: role-${roleId}`)
      }
    }
  }, 300)
}

// 点击侧边栏导航跳转到指定角色
const scrollToRole = (roleId) => {
  const targetId = roleId ? `role-${roleId}` : 'role-unassigned'
  const targetElement = document.getElementById(targetId)
  if (targetElement) {
    targetElement.scrollIntoView({
      behavior: 'smooth',
      block: 'start'
    })
    activeRole.value = roleId
  }
}

// 监听页面滚动,高亮当前可见的角色卡片
let scrollTimer = null
const handleScroll = () => {
  if (scrollTimer) return

  scrollTimer = setTimeout(() => {
    const sectionCards = document.querySelectorAll('.section-card')
    let currentRoleId = null

    sectionCards.forEach(card => {
      const rect = card.getBoundingClientRect()
      const cardTop = rect.top
      const cardBottom = rect.bottom

      // 如果卡片在视口中间位置,认为是当前激活的
      if (cardTop <= window.innerHeight / 2 && cardBottom >= window.innerHeight / 2) {
        const id = card.id
        if (id.startsWith('role-')) {
          const roleId = id.replace('role-', '')
          currentRoleId = roleId === 'unassigned' ? null : parseInt(roleId)
        }
      }
    })

    if (currentRoleId !== null || currentRoleId === activeRole.value) {
      activeRole.value = currentRoleId
    }

    scrollTimer = null
  }, 100)
}

// 组件挂载时加载数据
onMounted(() => {
  loadMembers().then(() => {
    nextTick(() => {
      scrollToRoleSection()
      translateRoleNames() // 翻译角色名称
    })
  })

  // 添加滚动监听
  window.addEventListener('scroll', handleScroll, { passive: true })
})

// 组件卸载时移除滚动监听
onUnmounted(() => {
  window.removeEventListener('scroll', handleScroll)
})

// 监听语言变化，重新翻译角色名称
watch(locale, () => {
  translateRoleNames()
})
</script>

<style scoped>
/* 页面加载状态隐藏内容 */
.page-loading {
  visibility: hidden;
}

/* 布局容器 */
.members-layout {
  display: flex;
  gap: 24px;
  position: relative;
}

/* 右侧内容区域 */
.members-content {
  flex: 1;
  min-width: 0;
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

.section-card {
  background: linear-gradient(145deg, #ffffff 0%, #fafbfc 100%);
  border-radius: 16px;
  padding: 32px;
  margin-bottom: 28px;
  border: 1px solid #e8ecf1;
  box-shadow: 0 4px 20px rgba(30, 58, 95, 0.06);
  transition: all 0.3s ease;
}

.section-card:hover {
  box-shadow: 0 8px 30px rgba(45, 74, 106, 0.1);
}

.subsection-title {
  font-size: 22px;
  color: var(--primary-color);
  margin-bottom: 24px;
  padding-bottom: 12px;
  border-bottom: 2px solid var(--primary-light);
  font-weight: 600;
  letter-spacing: 1px;
}

/* 统一成员网格 - 每行两个 */
.members-grid-two {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
}

/* 统一教师卡片样式 */
.teacher-card-unified {
  display: flex;
  gap: 24px;
  align-items: flex-start;
  padding: 24px;
  background: linear-gradient(135deg, #f8fafc 0%, #f1f5f9 100%);
  border-radius: 12px;
  border: 1px solid #e2e8f0;
  transition: all 0.3s ease;
}

.teacher-card-unified:hover {
  box-shadow: 0 8px 24px rgba(30, 58, 95, 0.12);
  transform: translateY(-4px);
  border-color: #d0d7de;
}

/* 可点击的成员卡片 */
.teacher-card-unified.is-clickable {
  cursor: pointer;
  position: relative;
}

.teacher-card-unified.is-clickable::after {
  content: '点击查看详情 →';
  position: absolute;
  bottom: 12px;
  right: 16px;
  font-size: 12px;
  color: var(--primary-light);
  opacity: 0;
  transition: opacity 0.3s ease;
}

.teacher-card-unified.is-clickable:hover::after {
  opacity: 1;
}

.teacher-card-unified.is-clickable:hover {
  border-color: var(--primary-color);
  background: linear-gradient(135deg, #f0f7ff 0%, #e8f4f8 100%);
}

.teacher-photo {
  flex-shrink: 0;
  width: 130px;
  height: 160px;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 4px 12px rgba(45, 74, 106, 0.15);
  border: 2px solid #fff;
}

.teacher-photo img,
.avatar-placeholder {
  width: 100%;
  height: 100%;
  object-fit: cover;
}

.avatar-placeholder {
  background: linear-gradient(135deg, var(--primary-color) 0%, var(--primary-light) 100%);
  display: flex;
  align-items: center;
  justify-content: center;
  color: white;
  font-size: 48px;
  font-weight: 600;
}

.teacher-info {
  flex: 1;
  min-width: 0;
}

.teacher-info h4 {
  font-size: 24px;
  color: var(--primary-color);
  margin: 0 0 10px 0;
  font-weight: 600;
}

.teacher-title {
  font-size: 15px;
  color: var(--primary-light);
  margin: 0 0 16px 0;
  font-weight: 500;
  letter-spacing: 0.5px;
}

.teacher-desc {
  color: #4a5568;
  margin: 6px 0;
  display: flex;
  align-items: center;
  gap: 8px;
  font-size: 14px;
  line-height: 1.6;
  word-break: break-word;
}

/* 响应式设计 */
@media (max-width: 1024px) {
  .members-layout {
    flex-direction: column;
  }
}

@media (max-width: 768px) {
  .members-grid-two {
    grid-template-columns: 1fr;
  }
}

</style>
