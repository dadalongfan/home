<template>
  <div class="partner-intro-manage">
    <div class="table-header">
      <el-button type="primary" @click="openAddDialog">
        <el-icon><Plus /></el-icon>
        添加合作介绍
      </el-button>
    </div>

    <!-- 合作介绍列表 -->
    <el-table :data="list" border stripe v-loading="loading" row-key="id">
      <el-table-column type="index" label="#" width="60" />
      <el-table-column prop="content" label="介绍内容" min-width="400" show-overflow-tooltip />
      <el-table-column prop="isVisible" label="状态" width="80" align="center">
        <template #default="{ row }">
          <el-tag v-if="row.isVisible === 1" type="success">显示</el-tag>
          <el-tag v-else type="info">隐藏</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="updateTime" label="更新时间" width="180" />
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEditDialog(row)">编辑</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 添加/编辑对话框 -->
    <el-dialog
      v-model="dialogVisible"
      :title="dialogTitle"
      width="600px"
      @close="resetForm"
    >
      <el-form :model="form" :rules="rules" ref="formRef" label-width="100px">
        <el-form-item label="介绍内容" prop="content">
          <el-input
            v-model="form.content"
            type="textarea"
            :rows="6"
            placeholder="请输入合作介绍内容"
          />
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
import { Plus } from '@element-plus/icons-vue'
import request from '../../utils/api'

const loading = ref(false)
const dialogVisible = ref(false)
const dialogTitle = ref('')
const formRef = ref(null)
const list = ref([])

const form = reactive({
  id: null,
  content: '',
  isVisible: 1
})

const rules = {
  content: [{ required: true, message: '请输入合作介绍内容', trigger: 'blur' }]
}

// 加载合作介绍列表
const loadData = async () => {
  try {
    loading.value = true
    const res = await request.get('/partner-intro/list')
    list.value = res.data || []
  } catch (error) {
    ElMessage.error('加载失败')
  } finally {
    loading.value = false
  }
}

// 打开添加对话框
const openAddDialog = () => {
  dialogTitle.value = '添加合作介绍'
  dialogVisible.value = true
}

// 打开编辑对话框
const openEditDialog = (row) => {
  dialogTitle.value = '编辑合作介绍'
  Object.assign(form, row)
  dialogVisible.value = true
}

// 提交表单
const handleSubmit = async () => {
  if (!formRef.value) return

  try {
    await formRef.value.validate()

    if (form.id) {
      await request.put(`/partner-intro/${form.id}`, form)
    } else {
      await request.post('/partner-intro', form)
    }

    ElMessage.success('操作成功')
    dialogVisible.value = false
    loadData()
  } catch (error) {
    console.error(error)
  }
}

// 删除合作介绍
const handleDelete = async (id) => {
  try {
    await ElMessageBox.confirm('确定要删除这个合作介绍吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await request.delete(`/partner-intro/${id}`)
    ElMessage.success('删除成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 重置表单
const resetForm = () => {
  if (formRef.value) formRef.value.resetFields()
  Object.assign(form, {
    id: null,
    content: '',
    isVisible: 1
  })
}

onMounted(() => {
  loadData()
})
</script>

<style scoped>
.partner-intro-manage {
  padding: 0;
}

.table-header {
  margin-bottom: 20px;
}
</style>
