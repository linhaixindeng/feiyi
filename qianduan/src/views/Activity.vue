<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// ===== 列表 + 搜索 =====
const list = ref([])
const search = ref({ title: '', organizer: '' })

const loadList = async () => {
  list.value = await request.get('/api/admin/activity/list', { params: search.value })
}

const handleReset = () => {
  search.value = { title: '', organizer: '' }
  loadList()
}

// ===== 新增 / 修改 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')
const emptyForm = () => ({
  id: null, title: '', date: '', time: '',
  location: '', organizer: '', contact: '', details: ''
})
const form = ref(emptyForm())

const openAdd = () => {
  form.value = emptyForm()
  dialogTitle.value = '新增活动'
  dialogVisible.value = true
}

const openEdit = (row) => {
  form.value = { ...row }
  dialogTitle.value = '修改活动'
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (form.value.id) {
    await request.put('/api/admin/activity/update', form.value)
    ElMessage.success('修改成功')
  } else {
    await request.post('/api/admin/activity/add', form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.title}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/activity/delete/${row.id}`)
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
      <el-input v-model="search.title" placeholder="活动标题" style="width: 180px; margin-right: 10px" clearable />
      <el-input v-model="search.organizer" placeholder="主办方" style="width: 180px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="title" label="标题" show-overflow-tooltip />
      <el-table-column prop="date" label="日期" width="120" />
      <el-table-column prop="time" label="时间" width="130" />
      <el-table-column prop="location" label="地点" show-overflow-tooltip />
      <el-table-column prop="organizer" label="主办方" width="140" />
      <el-table-column prop="contact" label="联系方式" width="140" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="日期">
          <!-- value-format 让选完得到 "2026-06-20" 这种字符串，正好对上后端 LocalDate -->
          <el-date-picker v-model="form.date" type="date" value-format="YYYY-MM-DD" placeholder="选择日期" />
        </el-form-item>
        <el-form-item label="时间">
          <el-input v-model="form.time" placeholder="如 09:00-17:00" />
        </el-form-item>
        <el-form-item label="地点">
          <el-input v-model="form.location" />
        </el-form-item>
        <el-form-item label="主办方">
          <el-input v-model="form.organizer" />
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="form.contact" />
        </el-form-item>
        <el-form-item label="详情">
          <el-input v-model="form.details" type="textarea" :rows="4" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
