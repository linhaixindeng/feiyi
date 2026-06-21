<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// 后端这个模块的接口路径是 /api/admin/category（不是 applicationCategory）
const API = '/api/admin/category'

// ===== 列表 + 搜索 =====
const list = ref([])
const searchName = ref('')

const loadList = async () => {
  list.value = await request.get(`${API}/list`, { params: { name: searchName.value } })
}

const handleReset = () => {
  searchName.value = ''
  loadList()
}

// ===== 新增 / 修改 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')
const emptyForm = () => ({ id: null, name: '', notice: '', sortOrder: 0 })
const form = ref(emptyForm())

const openAdd = () => {
  form.value = emptyForm()
  dialogTitle.value = '新增申报类别'
  dialogVisible.value = true
}

const openEdit = (row) => {
  form.value = { ...row }
  dialogTitle.value = '修改申报类别'
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (form.value.id) {
    await request.put(`${API}/update`, form.value)
    ElMessage.success('修改成功')
  } else {
    await request.post(`${API}/add`, form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`${API}/delete/${row.id}`)
      ElMessage.success('删除成功')
      loadList()
    })
    .catch(() => {})
}

onMounted(() => {
  loadList()
})
</script>

<template>
  <div>
    <div style="margin-bottom: 15px">
      <el-input v-model="searchName" placeholder="类别名称" style="width: 200px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="70" />
      <el-table-column prop="name" label="类别名称" width="200" />
      <el-table-column prop="notice" label="申报须知" show-overflow-tooltip />
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="类别名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="申报须知">
          <el-input v-model="form.notice" type="textarea" :rows="5" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sortOrder" :min="0" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
