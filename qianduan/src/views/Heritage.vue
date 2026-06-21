<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

const host = 'http://localhost:8080'
const uploadHeaders = { token: localStorage.getItem('token') }
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

// 传承状态的固定选项
const statusOptions = ['濒危', '稳定', '已传承']

// ===== 类别下拉数据（新概念）=====
// 表单和搜索的「类别」下拉框，选项来自类别表，页面一加载就拉一次
const categories = ref([])
const loadCategories = async () => {
  categories.value = await request.get('/api/admin/heritageCategory/list')
}

// ===== 列表 + 搜索 =====
const list = ref([])
const search = ref({ name: '', categoryId: null, inheritanceStatus: '' })

const loadList = async () => {
  list.value = await request.get('/api/admin/heritage/list', { params: search.value })
}

const handleReset = () => {
  search.value = { name: '', categoryId: null, inheritanceStatus: '' }
  loadList()
}

// ===== 新增 / 修改 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')
const emptyForm = () => ({
  id: null, name: '', categoryId: null, coverImage: '',
  summary: '', description: '', location: '', inheritanceStatus: ''
})
const form = ref(emptyForm())

const openAdd = () => {
  form.value = emptyForm()
  dialogTitle.value = '新增非遗项目'
  dialogVisible.value = true
}

const openEdit = (row) => {
  form.value = { ...row }
  dialogTitle.value = '修改非遗项目'
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (form.value.id) {
    await request.put('/api/admin/heritage/update', form.value)
    ElMessage.success('修改成功')
  } else {
    await request.post('/api/admin/heritage/add', form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()
}

// ===== 封面上传 =====
const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    form.value.coverImage = response.data
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.msg || '上传失败')
  }
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/heritage/delete/${row.id}`)
      ElMessage.success('删除成功')
      loadList()
    })
    .catch(() => {})
}

onMounted(() => {
  loadCategories()   // 先拉类别选项
  loadList()
})
</script>

<template>
  <div>
    <!-- 搜索栏：名称 + 类别下拉 + 状态下拉 -->
    <div style="margin-bottom: 15px">
      <el-input v-model="search.name" placeholder="项目名称" style="width: 160px; margin-right: 10px" clearable />
      <el-select v-model="search.categoryId" placeholder="类别" style="width: 150px; margin-right: 10px" clearable>
        <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
      </el-select>
      <el-select v-model="search.inheritanceStatus" placeholder="传承状态" style="width: 150px; margin-right: 10px" clearable>
        <el-option v-for="s in statusOptions" :key="s" :label="s" :value="s" />
      </el-select>
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="name" label="项目名称" width="140" />
      <el-table-column prop="summary" label="简介" show-overflow-tooltip />
      <el-table-column label="图片" width="90">
        <template #default="{ row }">
          <el-image
              v-if="row.coverImage"
              :src="fullUrl(row.coverImage)"
              style="width: 60px; height: 60px"
              fit="cover"
              :preview-src-list="[fullUrl(row.coverImage)]"
              preview-teleported
          />
        </template>
      </el-table-column>
      <el-table-column prop="location" label="所在地" width="110" />
      <!-- categoryName 是后端 JOIN 出来的，直接显示 -->
      <el-table-column prop="categoryName" label="类别" width="120" />
      <el-table-column prop="inheritanceStatus" label="传承状态" width="100" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="90px">
        <el-form-item label="项目名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <!-- 类别：下拉框，选中存的是类别 id（form.categoryId）-->
        <el-form-item label="类别">
          <el-select v-model="form.categoryId" placeholder="请选择类别">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>
        <el-form-item label="传承状态">
          <el-select v-model="form.inheritanceStatus" placeholder="请选择状态">
            <el-option v-for="s in statusOptions" :key="s" :label="s" :value="s" />
          </el-select>
        </el-form-item>
        <el-form-item label="所在地">
          <el-input v-model="form.location" />
        </el-form-item>
        <el-form-item label="简介">
          <el-input v-model="form.summary" type="textarea" />
        </el-form-item>
        <el-form-item label="详细介绍">
          <el-input v-model="form.description" type="textarea" :rows="5" />
        </el-form-item>
        <el-form-item label="封面">
          <el-upload
              :action="host + '/api/admin/upload'"
              name="file"
              :headers="uploadHeaders"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
          >
            <el-image
                v-if="form.coverImage"
                :src="fullUrl(form.coverImage)"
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
