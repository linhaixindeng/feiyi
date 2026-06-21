<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// 后端地址；上传和图片显示要用到
const host = 'http://localhost:8080'
// el-upload 不走我们的 axios，所以要手动把 token 放进请求头
const uploadHeaders = { token: localStorage.getItem('token') }
// 把后端返回的相对路径(/uploads/xx)补成完整地址；已经是 http 开头的就原样用
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

// ===== 列表 + 搜索 =====
const list = ref([])
const searchTitle = ref('')

const loadList = async () => {
  list.value = await request.get(
      '/api/admin/carousel/list',
      { params: { title: searchTitle.value } }
  )
}

const handleReset = () => {
  searchTitle.value = ''
  loadList()
}

// ===== 新增 / 修改 弹窗 =====
const dialogVisible = ref(false)
const dialogTitle = ref('')   // 弹窗标题：新增 or 修改
// 表单数据；注意带一个 id 字段：新增时为 null，修改时存这一行的 id
const form = ref({ id: null, title: '', description: '', sortOrder: 0, imageUrl: '' })

// 点「新增」：清空表单 + 打开弹窗
const openAdd = () => {
  form.value = { id: null, title: '', description: '', sortOrder: 0, imageUrl: '' }
  dialogTitle.value = '新增轮播图'
  dialogVisible.value = true
}

// 点某行「修改」：把这行数据拷进表单 + 打开弹窗
const openEdit = (row) => {
  form.value = { ...row }   // 展开拷贝，避免直接改到表格里的原对象
  dialogTitle.value = '修改轮播图'
  dialogVisible.value = true
}

// 确定：根据有没有 id 决定调新增还是修改接口
const handleSubmit = async () => {
  if (form.value.id) {
    // 有 id → 修改
    await request.put('/api/admin/carousel/update', form.value)
    ElMessage.success('修改成功')
  } else {
    // 没 id → 新增
    await request.post('/api/admin/carousel/add', form.value)
    ElMessage.success('新增成功')
  }
  dialogVisible.value = false
  loadList()   // 刷新表格
}

// ===== 图片上传 =====
// 注意：el-upload 用它自己的请求，不经过我们的 axios 拦截器，
// 所以这里收到的 response 是后端「原始」返回 {code,msg,data}，没被拆壳
const handleUploadSuccess = (response) => {
  if (response.code === 200) {
    form.value.imageUrl = response.data   // data 就是后端给的相对路径 /uploads/xxx
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.msg || '上传失败')
  }
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.title}」吗？`, '提示', {
    type: 'warning'
  }).then(async () => {
    await request.delete(`/api/admin/carousel/delete/${row.id}`)
    ElMessage.success('删除成功')
    loadList()
  }).catch(() => {
    // 点了取消，什么都不做
  })
}

onMounted(() => {
  loadList()
})
</script>

<template>
  <div>
    <!-- 搜索栏 -->
    <div style="margin-bottom: 15px">
      <el-input
          v-model="searchTitle"
          placeholder="请输入标题"
          style="width: 200px; margin-right: 10px"
          clearable
      />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <!-- 工具栏 -->
    <div style="margin-bottom: 15px">
      <el-button type="success" @click="openAdd">新增</el-button>
    </div>

    <!-- 表格 -->
    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="70" />
      <el-table-column prop="title" label="标题" />
      <el-table-column prop="description" label="描述" />
      <el-table-column label="图片" width="100">
        <template #default="{ row }">
          <el-image
              v-if="row.imageUrl"
              :src="fullUrl(row.imageUrl)"
              style="width: 60px; height: 60px"
              fit="cover"
              :preview-src-list="[fullUrl(row.imageUrl)]"
              preview-teleported
          />
        </template>
      </el-table-column>
      <el-table-column prop="sortOrder" label="排序" width="80" />
      <!-- 操作列：用 #default 拿到当前行 row -->
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="openEdit(row)">修改</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 新增 / 修改 弹窗 -->
    <el-dialog v-model="dialogVisible" :title="dialogTitle" width="500px">
      <el-form :model="form" label-width="80px">
        <el-form-item label="标题">
          <el-input v-model="form.title" />
        </el-form-item>
        <el-form-item label="描述">
          <el-input v-model="form.description" type="textarea" />
        </el-form-item>
        <el-form-item label="排序">
          <el-input-number v-model="form.sortOrder" :min="0" />
        </el-form-item>
        <el-form-item label="图片">
          <el-upload
              :action="host + '/api/admin/upload'"
              name="file"
              :headers="uploadHeaders"
              :show-file-list="false"
              :on-success="handleUploadSuccess"
          >
            <!-- 已上传就显示缩略图，没上传就显示按钮 -->
            <el-image
                v-if="form.imageUrl"
                :src="fullUrl(form.imageUrl)"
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
