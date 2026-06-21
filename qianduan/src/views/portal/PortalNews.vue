<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../utils/request'

const router = useRouter()
const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const list = ref([])
const search = ref({ title: '', type: '' })

const loadList = async () => {
  list.value = await request.get('/api/portal/news/list', { params: search.value })
}
const handleReset = () => {
  search.value = { title: '', type: '' }
  loadList()
}

onMounted(loadList)
</script>

<template>
  <div class="page">
    <h2 class="page-title">新闻资讯</h2>
    <div class="filter">
      <el-input v-model="search.title" placeholder="标题" style="width: 180px; margin-right: 10px" clearable />
      <el-input v-model="search.type" placeholder="类型" style="width: 150px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <el-card v-for="n in list" :key="n.id" class="news-card" shadow="hover" @click="router.push(`/news/${n.id}`)">
      <div class="news-inner">
        <img v-if="n.coverImage" :src="fullUrl(n.coverImage)" class="news-img" />
        <div class="news-body">
          <div class="news-title">{{ n.title }}</div>
          <div class="news-summary">{{ n.summary }}</div>
          <div class="news-foot">
            <span>{{ n.publisher }}</span>
            <span>{{ n.createTime }}</span>
          </div>
        </div>
      </div>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 1000px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.filter { margin-bottom: 20px; }
.news-card { margin-bottom: 15px; cursor: pointer; }
.news-inner { display: flex; gap: 16px; }
.news-img { width: 160px; height: 110px; object-fit: cover; flex-shrink: 0; }
.news-body { flex: 1; display: flex; flex-direction: column; }
.news-title { font-size: 18px; font-weight: bold; margin-bottom: 8px; }
.news-summary {
  color: #888; flex: 1;
  display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;
}
.news-foot { display: flex; justify-content: space-between; color: #999; font-size: 13px; margin-top: 8px; }
</style>
