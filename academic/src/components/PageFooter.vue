<template>
  <footer class="footer">
    <div class="footer-container">
      <div class="footer-content">
        <!-- 左侧：团队名称 -->
        <div class="footer-left">
          <h2 class="team-name">{{ $t('介质过程强化团队') }}</h2>
          <p class="team-name-en">Media Process Intensifying Expedition</p>
        </div>
        
        <!-- 中间：联系方式 -->
        <div class="footer-center">
          <div class="contact-info">
            <p><i class="icon">📍</i> {{ $t('地址') }}：{{ displayLeaderInfo.address || $t('暂未设置') }}</p>
            <p><i class="icon">📧</i> {{ $t('邮箱') }}：{{ displayLeaderInfo.email || $t('暂未设置') }}</p>
            <p><i class="icon">📱</i> {{ $t('电话') }}：{{ displayLeaderInfo.phone || $t('暂未设置') }}</p>
            <p><i class="icon">📮</i> {{ $t('邮编') }}：{{ displayLeaderInfo.postcode || $t('暂未设置') }}</p>
          </div>
        </div>
      </div>
    </div>
  </footer>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { leaderApi } from '../api'
import { useTranslation } from '../utils/i18n/useTranslation'

// 使用通用翻译逻辑处理负责人信息
const {
  originalData: originalLeaderInfo,
  displayData: displayLeaderInfo,
  updateOriginalData: updateLeaderInfo
} = useTranslation({}, {
  textFields: ['email', 'phone', 'address', 'postcode']
})

// 加载负责人信息
const loadLeaderInfo = async () => {
  try {
    const res = await leaderApi.getInfo()
    if (res.data) {
      updateLeaderInfo(res.data)
    }
  } catch (error) {
    console.error('加载负责人信息失败:', error)
  }
}

onMounted(() => {
  loadLeaderInfo()
})
</script>

<style scoped>
.footer {
  background: var(--primary-dark);
  color: white;
  margin-top: var(--spacing-xl);
  padding: 0;
  display: flex;
  align-items: center;
  min-height: 200px;
}

.footer-container {
  max-width: 1400px;
  margin: 0 auto;
  padding: 40px;
  width: 100%;
}

.footer-content {
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 0;
}

/* 左侧团队名称 */
.footer-left {
  flex: 0 0 50%;
  text-align: left;
  padding-right: 40px;
  box-sizing: border-box;
}

.team-name {
  font-family: var(--font-serif);
  font-size: 40px;
  font-weight: 700;
  color: white;
  margin-bottom: 10px;
  letter-spacing: 10px;
  line-height: 1.3;
  display: flex;
  flex-direction: column;
  gap: 6px;
}

.team-name-en {
  font-size: 20px;
  font-weight: 500;
  color: rgba(255, 255, 255, 0.8);
  letter-spacing: 4px;
  line-height: 1.4;
  margin: 0;
}

/* 右侧联系方式 */
.footer-center {
  flex: 0 0 50%;
  text-align: left;
  padding-left: 40px;
  box-sizing: border-box;
}

.contact-info {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.contact-info p {
  font-size: 14px;
  line-height: 1.6;
  margin: 0;
  opacity: 0.9;
  white-space: nowrap;
}

.icon {
  margin-right: 8px;
}

/* 响应式布局 */
@media (max-width: 768px) {
  .footer-content {
    flex-direction: column;
    gap: var(--spacing-md);
  }
  
  .footer-left,
  .footer-center {
    text-align: center;
  }
  
  .contact-info {
    align-items: center;
  }
}
</style>
