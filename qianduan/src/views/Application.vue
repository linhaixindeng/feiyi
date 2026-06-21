<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import request from '../utils/request'

// status: 0待审核 1通过 2拒绝
const statusOptions = [
  { value: 0, label: '待审核' },
  { value: 1, label: '通过' },
  { value: 2, label: '拒绝' }
]
// 把 status 数字转成文字（表格里用）
const statusText = (s) => ({ 0: '待审核', 1: '通过', 2: '拒绝' }[s] || '未知')
const statusTagType = (s) => ({ 0: 'warning', 1: 'success', 2: 'danger' }[s] || 'info')

// ===== 列表 + 搜索 =====
const list = ref([])
const search = ref({ name: '', status: null })

const loadList = async () => {
  list.value = await request.get('/api/admin/application/list', { params: search.value })
}

const handleReset = () => {
  search.value = { name: '', status: null }
  loadList()
}

// ===== 查看详情（只读弹窗）=====
const detailVisible = ref(false)
const detail = ref({})
const openDetail = (row) => {
  detail.value = row
  detailVisible.value = true
}

// ===== 审核：通过 / 驳回 =====
const handleAudit = (row, status) => {
  if (status === 2) {
    // 驳回需要填原因
    ElMessageBox.prompt('请输入驳回原因', '驳回', { inputType: 'textarea' })
      .then(async ({ value }) => {
        await request.put(`/api/admin/application/audit/${row.id}`, null,
          { params: { status, auditComment: value } })
        ElMessage.success('已驳回')
        loadList()
      })
      .catch(() => {})
  } else {
    // 通过
    ElMessageBox.confirm(`确定通过「${row.name}」吗？`, '提示', { type: 'success' })
      .then(async () => {
        await request.put(`/api/admin/application/audit/${row.id}`, null,
          { params: { status } })
        ElMessage.success('已通过')
        loadList()
      })
      .catch(() => {})
  }
}

// ===== 删除 =====
const handleDelete = (row) => {
  ElMessageBox.confirm(`确定删除「${row.name}」吗？`, '提示', { type: 'warning' })
    .then(async () => {
      await request.delete(`/api/admin/application/delete/${row.id}`)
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
      <el-input v-model="search.name" placeholder="项目名称" style="width: 180px; margin-right: 10px" clearable />
      <el-select v-model="search.status" placeholder="审核状态" style="width: 150px; margin-right: 10px" clearable>
        <el-option v-for="s in statusOptions" :key="s.value" :label="s.label" :value="s.value" />
      </el-select>
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <el-table :data="list" border style="width: 100%">
      <el-table-column type="index" label="序号" width="60" />
      <el-table-column prop="name" label="项目名称" show-overflow-tooltip />
      <el-table-column prop="username" label="申报人" width="110" />
      <el-table-column prop="categoryName" label="申报类别" width="140" />
      <el-table-column prop="contact" label="联系方式" width="140" />
      <el-table-column label="状态" width="90">
        <template #default="{ row }">
          <el-tag :type="statusTagType(row.status)">{{ statusText(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="auditComment" label="审核意见" show-overflow-tooltip />
      <el-table-column label="操作" width="260">
        <template #default="{ row }">
          <el-button size="small" @click="openDetail(row)">查看</el-button>
          <el-button size="small" type="success" @click="handleAudit(row, 1)">通过</el-button>
          <el-button size="small" type="warning" @click="handleAudit(row, 2)">驳回</el-button>
          <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 详情弹窗：只读，用 el-descriptions 展示 -->
    <el-dialog v-model="detailVisible" title="申报详情" width="700px">
      <el-descriptions :column="1" border>
        <el-descriptions-item label="项目名称">{{ detail.name }}</el-descriptions-item>
        <el-descriptions-item label="申报人">{{ detail.username }}</el-descriptions-item>
        <el-descriptions-item label="申报类别">{{ detail.categoryName }}</el-descriptions-item>
        <el-descriptions-item label="联系方式">{{ detail.contact }}</el-descriptions-item>
        <el-descriptions-item label="简介">{{ detail.summary }}</el-descriptions-item>
        <el-descriptions-item label="详细介绍">{{ detail.description }}</el-descriptions-item>
        <el-descriptions-item label="传承谱系">{{ detail.pedigree }}</el-descriptions-item>
        <el-descriptions-item label="传承人信息">{{ detail.inheritorInfo }}</el-descriptions-item>
        <el-descriptions-item label="状态">{{ statusText(detail.status) }}</el-descriptions-item>
        <el-descriptions-item label="审核意见">{{ detail.auditComment }}</el-descriptions-item>
      </el-descriptions>
    </el-dialog>
  </div>
</template>
