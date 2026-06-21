<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../utils/request'

const router = useRouter()
const list = ref([])
const searchTitle = ref('')

const loadList = async () => {
  list.value = await request.get('/api/portal/activity/list', { params: { title: searchTitle.value } })
}
const handleReset = () => {
  searchTitle.value = ''
  loadList()
}

onMounted(loadList)
</script>

<template>
  <div class="page">
    <h2 class="page-title">活动预告</h2>
    <div class="filter">
      <el-input v-model="searchTitle" placeholder="活动标题" style="width: 200px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <el-card v-for="a in list" :key="a.id" class="act-card" shadow="hover" @click="router.push(`/activity/${a.id}`)">
      <div class="act-title">{{ a.title }}</div>
      <div class="act-meta">
        <span>📅 {{ a.date }} {{ a.time }}</span>
        <span>📍 {{ a.location }}</span>
        <span>主办：{{ a.organizer }}</span>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 1000px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.filter { margin-bottom: 20px; }
.act-card { margin-bottom: 15px; cursor: pointer; }
.act-title { font-size: 18px; font-weight: bold; margin-bottom: 10px; }
.act-meta { display: flex; gap: 24px; color: #888; font-size: 14px; }
</style>
