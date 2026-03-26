<template>
  <div id="app">
    <PageHeader />
    <main class="main-content">
      <!-- 论文年度列表页 -->
      <PapersYearPage v-if="isYearPage" />
      <!-- 研究成果主页面 -->
      <PublicationsPage v-else />
    </main>
    <PageFooter />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import PageHeader from '/src/components/PageHeader.vue'
import PageFooter from '/src/components/PageFooter.vue'
import PublicationsPage from './index.vue'
import PapersYearPage from './PapersYear.vue'

const isYearPage = ref(false)

onMounted(() => {
  // 根据当前HTML文件判断是否为年度论文页
  const pathname = window.location.pathname
  isYearPage.value = pathname.includes('papers-year.html')
})
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: 'Microsoft YaHei', '微软雅黑', Arial, sans-serif;
  font-size: 14px;
  color: #333;
  background-color: #f5f7fa;
}

#app {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}

.main-content {
  flex: 1;
  max-width: 1400px;
  margin: 0 auto;
  padding: 40px 40px;
  width: 100%;
}
</style>
