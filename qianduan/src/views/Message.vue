<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// ===== 列表 + 搜索 =====
const list = ref([])
const searchName = ref('')

const loadList = async () => {
  list.value = await request.get('/api/admin/message/list', { params: { name: searchName.value } })
}

const handleReset = () => {
  searchName.value = ''
  loadList()
}

// ===== 回复 =====
const handleReply = (row) => {
  ElMessageBox.prompt('请输入回复内容', '回复留言', {
    inputType: 'textarea',
    inputValue: row.reply || ''   // 已有回复就带出来，可修改
  })
    .then(async ({ value }) => {
      await request.put(`/api/admin/message/reply/${row.id}`, null, { params: { reply: value } })
      ElMessage.success('回复成功')
      loadList()
    })
    .catch(() => {})
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm('确定删除这条留言吗？', '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/message/delete/${row.id}`)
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
      <el-input v-model="searchName" placeholder="留言人姓名" style="width: 200px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="name" label="留言人" width="120" />
      <el-table-column prop="username" label="账号" width="120" />
      <el-table-column prop="email" label="邮箱" width="180" />
      <el-table-column prop="content" label="留言内容" show-overflow-tooltip />
      <el-table-column prop="reply" label="回复内容" show-overflow-tooltip />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" type="primary" @click="handleReply(row)">回复</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
  </div>
</template>
