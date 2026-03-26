<template>
  <div class="collaboration-areas-manage">
    <div class="table-header">
      <el-button type="primary" @click="openAddDialog">
        <el-icon><Plus /></el-icon>
        添加合作领域
      </el-button>
    </div>

    <!-- 合作领域列表 -->
    <el-table :data="list" border stripe v-loading="loading" row-key="id">
      <el-table-column type="index" label="#" width="60" />
      <el-table-column prop="icon" label="图标" width="80" align="center">
        <template #default="{ row }">
          <span style="font-size: 24px;">{{ row.icon || '🔹' }}</span>
        </template>
      </el-table-column>
      <el-table-column prop="title" label="领域标题" min-width="200" show-overflow-tooltip />
      <el-table-column prop="description" label="描述" min-width="300" show-overflow-tooltip />
      <el-table-column prop="sortOrder" label="排序" width="80" align="center" />
      <el-table-column prop="isVisible" label="状态" width="80" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.isVisible === 1" type="success">显示</el-tag>
          <el-tag v-else type="info">隐藏</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row, $index }">
          <el-button size="small" @click="moveUp($index)" :disabled="$index === 0">上移</el-button>
          <el-button size="small" @click="moveDown($index)" :disabled="$index === list.length - 1">下移</el-button>
          <el-button size="small" @click="openEditDialog(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="650px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="图标" prop="icon">
          <div class="icon-selector-wrapper">
            <!-- 当前选中图标显示 -->
            <div class="current-icon-display" @click="showIconPicker = true">
              <span class="icon-preview">{{ form.icon || '🔹' }}</span>
              <span class="icon-text">点击选择图标</span>
              <el-icon class="arrow-icon"><ArrowDown /></el-icon>
            </div>
            
            <!-- 图标选择面板 -->
            <div v-if="showIconPicker" class="icon-picker-panel">
              <div class="picker-header">
                <span>选择图标</span>
                <el-icon class="close-btn" @click="showIconPicker = false"><Close /></el-icon>
              </div>
              <div class="icon-grid">
                <div
                  v-for="icon in commonIcons"
                  :key="icon"
                  class="icon-item"
                  @click="selectIcon(icon)"
                  :class="{ active: form.icon === icon }"
                  :title="icon"
                >
                  <span class="icon-emoji">{{ icon }}</span>
                </div>
              </div>
            </div>
          </div>
        </el-form-item>

        <el-form-item label="领域标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入合作领域标题" />
        </el-form-item>

        <el-form-item label="描述">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="4"
            placeholder="请输入合作领域描述"
          />
        </el-form-item>

        <el-form-item label="排序">
          <el-input-number v-model="form.sortOrder" :min="0" :step="1" />
        </el-form-item>

        <el-form-item label="状态">
          <el-radio-group v-model="form.isVisible">
            <el-radio :value="1">显示</el-radio>
            <el-radio :value="0">隐藏</el-radio>
          </el-radio-group>
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { Plus, ArrowDown, Close } from '@element-plus/icons-vue'
import request from '../../utils/api'

const loading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const list = ref([])
const showIconPicker = ref(false)

// 常用图标列表
const commonIcons = [
  '🏭', '🔬', '⚙️', '🔧', '🧪',
  '🔋', '💡', '🔥', '💎', '⚗️',
  '🧲', '🔍', '🚀', '💻', '📈',
  '🔄', '💯', '🌟', '🎯', '⚡',
  '🏗️', '🔩', '⚡', '🌊', '🧬',
  '📡', '🛰️', '🔭', '📊', '📋'
]

const form = reactive({
  id: null,
  title: '',
  description: '',
  icon: '',
  sortOrder: 0,
  isVisible: 1
})

const rules = {
  title: [{ required: true, message: '请输入合作领域标题', trigger: 'blur' }]
}

// 选择图标
const selectIcon = (icon) => {
  form.icon = icon
  showIconPicker.value = false
}

// 加载合作领域列表
const loadData = async () => {
  try {
    loading.value = true
    const res = await request.get('/collaboration-areas/list/all')
    list.value = res.data || []
  } catch (error) {
    ElMessage.error('加载失败')
  } finally {
    loading.value = false
  }
}

// 打开添加对话框
const openAddDialog = () => {
  dialogTitle.value = '添加合作领域'
  const maxSort = list.value.length > 0 ? Math.max(...list.value.map(item => item.sortOrder || 0)) : 0
  form.sortOrder = maxSort + 1
  showIconPicker.value = false
  dialogVisible.value = true
}

// 打开编辑对话框
const openEditDialog = (row) => {
  dialogTitle.value = '编辑合作领域'
  Object.assign(form, row)
  showIconPicker.value = false
  dialogVisible.value = true
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return

  try {
    await formRef.value.validate()

    if (form.id) {
      await request.put(`/collaboration-areas/${form.id}`, form)
    } else {
      await request.post('/collaboration-areas', form)
    }

    ElMessage.success('操作成功')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error(error)
  }
}

// 删除合作领域
const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这个合作领域吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await request.delete(`/collaboration-areas/${id}`)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 上移
const moveUp = async (index) => {
  if (index === 0) return
  const current = list.value[index]
  const prev = list.value[index - 1]

  const tempSort = current.sortOrder
  current.sortOrder = prev.sortOrder
  prev.sortOrder = tempSort

  try {
    await Promise.all([
      request.put(`/collaboration-areas/${current.id}`, current),
      request.put(`/collaboration-areas/${prev.id}`, prev)
    ])
    ElMessage.success('排序更新成功')
    loadData()
  } catch (error) {
    ElMessage.error('排序更新失败')
  }
}

// 下移
const moveDown = async (index) => {
  if (index === list.value.length - 1) return
  const current = list.value[index]
  const next = list.value[index + 1]

  const tempSort = current.sortOrder
  current.sortOrder = next.sortOrder
  next.sortOrder = tempSort

  try {
    await Promise.all([
      request.put(`/collaboration-areas/${current.id}`, current),
      request.put(`/collaboration-areas/${next.id}`, next)
    ])
    ElMessage.success('排序更新成功')
    loadData()
  } catch (error) {
    ElMessage.error('排序更新失败')
  }
}

// 重置表单
const resetForm = () => {
  if (formRef.value) formRef.value.resetFields()
  Object.assign(form, {
    id: null,
    title: '',
    description: '',
    icon: '',
    sortOrder: 0,
    isVisible: 1
  })
  showIconPicker.value = false
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.collaboration-areas-manage {
  padding: 0;
}

.table-header {
  margin-bottom: 20px;
}

/* 图标选择器样式 */
.icon-selector-wrapper {
  position: relative;
  width: 100%;
}

.current-icon-display {
  display: flex;
  align-items: center;
  gap: 12px;
  padding: 8px 16px;
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  cursor: pointer;
  transition: all 0.3s;
  background-color: #fff;
}

.current-icon-display:hover {
  border-color: #409eff;
}

.icon-preview {
  font-size: 28px;
  width: 40px;
  height: 40px;
  display: flex;
  align-items: center;
  justify-content: center;
  background-color: #f5f7fa;
  border-radius: 8px;
}

.icon-text {
  flex: 1;
  color: #606266;
  font-size: 14px;
}

.arrow-icon {
  color: #909399;
  transition: transform 0.3s;
}

/* 图标选择面板 */
.icon-picker-panel {
  position: absolute;
  top: calc(100% + 8px);
  left: 0;
  width: 100%;
  background: #fff;
  border: 1px solid #dcdfe6;
  border-radius: 8px;
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.15);
  z-index: 100;
  padding: 16px;
}

.picker-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 12px;
  padding-bottom: 8px;
  border-bottom: 1px solid #ebeef5;
  font-size: 14px;
  font-weight: 500;
  color: #303133;
}

.close-btn {
  cursor: pointer;
  color: #909399;
  font-size: 16px;
}

.close-btn:hover {
  color: #409eff;
}

.icon-grid {
  display: grid;
  grid-template-columns: repeat(8, 1fr);
  gap: 8px;
  max-height: 200px;
  overflow-y: auto;
  padding-right: 4px;
}

.icon-item {
  display: flex;
  align-items: center;
  justify-content: center;
  aspect-ratio: 1;
  min-width: 36px;
  min-height: 36px;
  border: 2px solid #e4e7ed;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.2s;
  background-color: #fff;
}

.icon-item:hover {
  border-color: #409eff;
  background-color: #ecf5ff;
  transform: scale(1.1);
}

.icon-item.active {
  border-color: #409eff;
  background-color: #409eff;
}

.icon-emoji {
  font-size: 20px;
  line-height: 1;
}

.icon-item.active .icon-emoji {
  filter: brightness(0) invert(1);
}

/* 响应式 */
@media (max-width: 768px) {
  .icon-grid {
    grid-template-columns: repeat(6, 1fr);
    max-height: 180px;
  }
}
</style>
