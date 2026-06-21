<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

const host = 'http://localhost:8080'
const uploadHeaders = { token: localStorage.getItem('token') }
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

// ===== 列表 + 搜索（新闻有 3 个搜索条件）=====
const list = ref([])
const search = ref({ title: '', publisher: '', type: '' })

const loadList = async () => {
  list.value = await request.get('/api/admin/news/list', { params: search.value })
}

const handleReset = () => {
  search.value = { title: '', publisher: '', type: '' }
  loadList()
}

// ===== 新增 / 修改 弹窗 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')
const emptyForm = () => ({
  id: null, title: '', summary: '', content: '',
  coverImage: '', publisher: '', type: ''
})
const form = ref(emptyForm())

const openAdd = () => {
  form.value = emptyForm()
  dialogTitle.value = '新增新闻'
  dialogVisible.value = true
}

const openEdit = (row) => {
  form.value = { ...row }
  dialogTitle.value = '修改新闻'
  dialogVisible.value = true
}

const handleSubmit = async () => {
  if (form.value.id) {
    await request.put('/api/admin/news/update', form.value)
    ElMessage.success('修改成功')
  } else {
    await request.post('/api/admin/news/add', form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()
}

// ===== 图片（封面）上传 =====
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
  ElMessageBox.confirm(`确定删除「${row.title}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/news/delete/${row.id}`)
      ElMessage.success('删除成功')
      loadList()
    })
    .catch(() => {})
}

// ===== 设为/取消 焦点新闻 =====
const handleToggleFocus = async (row) => {
  const newFocus = row.isFocus === 1 ? 0 : 1   // 当前是焦点就取消，否则设为焦点
  await request.put('/api/admin/news/toggle-focus', { id: row.id, isFocus: newFocus })
  ElMessage.success('操作成功')
  loadList()
}

onMounted(() => {
  loadList()
})
</script>

<template>
  <div>
    <!-- 搜索栏：3 个条件 -->
    <div style="margin-bottom: 15px">
      <el-input v-model="search.title" placeholder="标题" style="width: 160px; margin-right: 10px" clearable />
      <el-input v-model="search.publisher" placeholder="发布单位" style="width: 160px; margin-right: 10px" clearable />
      <el-input v-model="search.type" placeholder="类型" style="width: 160px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <!-- 工具栏 -->
    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <!-- 表格 -->
    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="title" label="标题" show-overflow-tooltip />
      <el-table-column prop="summary" label="摘要" show-overflow-tooltip />
      <el-table-column label="封面" width="90">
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
      <el-table-column prop="publisher" label="发布单位" width="120" />
      <el-table-column prop="type" label="类型" width="100" />
      <!-- 是否焦点：用 tag 显示状态 -->
      <el-table-column label="焦点" width="80">
        <template #default="{ row }">
          <el-tag v-if="row.isFocus === 1" type="danger">焦点</el-tag>
          <el-tag v-else type="info">普通</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="240">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="warning" @click="handleToggleFocus(row)">
            {{ row.isFocus === 1 ? '取消焦点' : '设为焦点' }}
          </el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增 / 修改 弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="600px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="摘要">
          <el-input v-model="form.summary" type="textarea" />
        </el-form-item>
        <el-form-item label="内容">
          <el-input v-model="form.content" type="textarea" :rows="5" />
        </el-form-item>
        <el-form-item label="发布单位">
          <el-input v-model="form.publisher" />
        </el-form-item>
        <el-form-item label="类型">
          <el-input v-model="form.type" />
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
