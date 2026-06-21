<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../utils/request'

const router = useRouter()
const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const statusOptions = ['濒危', '稳定', '已传承']
const categories = ref([])
const list = ref([])
const search = ref({ name: '', categoryId: null, inheritanceStatus: '' })

const loadList = async () => {
  list.value = await request.get('/api/portal/heritage/list', { params: search.value })
}
const handleReset = () => {
  search.value = { name: '', categoryId: null, inheritanceStatus: '' }
  loadList()
}

onMounted(async () => {
  categories.value = await request.get('/api/portal/heritageCategory/list')
  loadList()
})
</script>

<template>
  <div class="page">
    <h2 class="page-title">非遗展示</h2>

    <!-- 筛选 -->
    <div class="filter">
      <el-input v-model="search.name" placeholder="项目名称" style="width: 180px; margin-right: 10px" clearable />
      <el-select v-model="search.categoryId" placeholder="类别" style="width: 150px; margin-right: 10px" clearable>
        <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
      </el-select>
      <el-select v-model="search.inheritanceStatus" placeholder="传承状态" style="width: 150px; margin-right: 10px" clearable>
        <el-option v-for="s in statusOptions" :key="s" :label="s" :value="s" />
      </el-select>
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <!-- 卡片网格 -->
    <el-row :gutter="20">
      <el-col :span="6" v-for="h in list" :key="h.id">
        <el-card class="item-card" shadow="hover" @click="router.push(`/heritage/${h.id}`)">
          <img :src="fullUrl(h.coverImage)" class="item-img" />
          <div class="item-name">{{ h.name }}</div>
          <div class="item-meta">
            <el-tag size="small">{{ h.categoryName }}</el-tag>
            <span class="status">{{ h.inheritanceStatus }}</span>
          </div>
          <div class="item-summary">{{ h.summary }}</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.page { max-width: 1100px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.filter { margin-bottom: 20px; }
.item-card { margin-bottom: 20px; cursor: pointer; }
.item-img { width: 100%; height: 160px; object-fit: cover; }
.item-name { font-size: 16px; font-weight: bold; margin: 10px 0 6px; }
.item-meta { display: flex; justify-content: space-between; align-items: center; margin-bottom: 6px; }
.status { color: #E6A23C; font-size: 13px; }
.item-summary {
  color: #888; font-size: 13px;
  display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;
}
</style>
