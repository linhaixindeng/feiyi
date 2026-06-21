<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

const host = 'http://localhost:8080'
const uploadHeaders = { token: localStorage.getItem('token') }
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

// ===== 列表 + 搜索 =====
const list = ref([])
const search = ref({ name: '', location: '' })

const loadList = async () => {
  list.value = await request.get('/api/admin/inheritor/list', { params: search.value })
}

const handleReset = () => {
  search.value = { name: '', location: '' }
  loadList()
}

// ===== 新增 / 修改 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')
const emptyForm = () => ({
  id: null, name: '', skill: '', location: '',
  photo: '', contribution: '', description: ''
})
const form = ref(emptyForm())

const openAdd = () => {
  form.value = emptyForm()
  dialogTitle.value = '新增传承人'
  dialogVisible.value = true
}

const openEdit = (row) => {
  form.value = { ...row }
  dialogTitle.value = '修改传承人'
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (form.value.id) {
    await request.put('/api/admin/inheritor/update', form.value)
    ElMessage.success('修改成功')
  } else {
    await request.post('/api/admin/inheritor/add', form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()
}

// ===== 照片上传 =====
const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    form.value.photo = response.data
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.msg || '上传失败')
  }
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/inheritor/delete/${row.id}`)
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
      <el-input v-model="search.name" placeholder="姓名" style="width: 180px; margin-right: 10px" clearable />
      <el-input v-model="search.location" placeholder="所在地" style="width: 180px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column label="照片" width="90">
        <template #default="{ row }">
          <el-image
              v-if="row.photo"
              :src="fullUrl(row.photo)"
              style="width: 60px; height: 60px"
              fit="cover"
              :preview-src-list="[fullUrl(row.photo)]"
              preview-teleported
          />
        </template>
      </el-table-column>
      <el-table-column prop="skill" label="技艺" show-overflow-tooltip />
      <el-table-column prop="location" label="所在地" width="120" />
      <el-table-column prop="contribution" label="贡献" show-overflow-tooltip />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="姓名">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="技艺">
          <el-input v-model="form.skill" />
        </el-form-item>
        <el-form-item label="所在地">
          <el-input v-model="form.location" />
        </el-form-item>
        <el-form-item label="贡献">
          <el-input v-model="form.contribution" type="textarea" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="form.description" type="textarea" :rows="4" />
        </el-form-item>
        <el-form-item label="照片">
          <el-upload
              :action="host + '/api/admin/upload'"
              name="file"
              :headers="uploadHeaders"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
          >
            <el-image
                v-if="form.photo"
                :src="fullUrl(form.photo)"
                style="width: 100px; height: 100px"
                fit="cover"
            />
            <el-button v-else type="primary">点击上传</el-button>
          </el-upload>
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>
