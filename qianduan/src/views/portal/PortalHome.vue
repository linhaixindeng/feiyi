<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../utils/request'

const router = useRouter()
const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const carousels = ref([])
const heritages = ref([])
const newsList = ref([])

onMounted(async () => {
  carousels.value = await request.get('/api/portal/carousel/list')
  heritages.value = await request.get('/api/portal/heritage/list')
  newsList.value = await request.get('/api/portal/news/list')
})
</script>

<template>
  <div class="home">
    <!-- 轮播图 -->
    <el-carousel height="400px" class="banner">
      <el-carousel-item v-for="c in carousels" :key="c.id">
        <img :src="fullUrl(c.imageUrl)" class="banner-img" />
        <div class="banner-text">
          <h2>{{ c.title }}</h2>
          <p>{{ c.description }}</p>
        </div>
      </el-carousel-item>
    </el-carousel>

    <div class="section">
      <!-- 非遗项目 -->
      <div class="section-title">
        <span>非遗项目</span>
        <el-link type="primary" @click="router.push('/heritage')">查看全部 →</el-link>
      </div>
      <el-row :gutter="20">
        <el-col :span="8" v-for="h in heritages.slice(0, 6)" :key="h.id">
          <el-card class="item-card" shadow="hover" @click="router.push(`/heritage/${h.id}`)">
            <img :src="fullUrl(h.coverImage)" class="item-img" />
            <div class="item-name">{{ h.name }}</div>
            <div class="item-summary">{{ h.summary }}</div>
          </el-card>
        </el-col>
      </el-row>

      <!-- 最新新闻 -->
      <div class="section-title" style="margin-top: 40px">
        <span>最新新闻</span>
        <el-link type="primary" @click="router.push('/news')">查看全部 →</el-link>
      </div>
      <el-card v-for="n in newsList.slice(0, 5)" :key="n.id" class="news-row" shadow="hover" @click="router.push(`/news/${n.id}`)">
        <span class="news-title">{{ n.title }}</span>
        <span class="news-date">{{ n.createTime }}</span>
      </el-card>
    </div>
  </div>
</template>

<style scoped>
.banner { width: 100%; }
.banner-img { width: 100%; height: 400px; object-fit: cover; }
.banner-text {
  position: absolute; left: 60px; bottom: 80px; color: #fff;
  text-shadow: 0 2px 8px rgba(0,0,0,0.6);
}
.banner-text h2 { font-size: 36px; margin: 0; }
.section { max-width: 1100px; margin: 0 auto; padding: 30px 20px; }
.section-title {
  display: flex; justify-content: space-between; align-items: center;
  font-size: 22px; font-weight: bold; border-left: 4px solid #8B4513;
  padding-left: 12px; margin-bottom: 20px;
}
.item-card { margin-bottom: 20px; cursor: pointer; }
.item-img { width: 100%; height: 180px; object-fit: cover; }
.item-name { font-size: 18px; font-weight: bold; margin: 10px 0 6px; }
.item-summary {
  color: #888; font-size: 14px;
  display: -webkit-box; -webkit-line-clamp: 2; -webkit-box-orient: vertical; overflow: hidden;
}
.news-row {
  margin-bottom: 10px; cursor: pointer;
  display: flex; justify-content: space-between;
}
.news-row :deep(.el-card__body) {
  width: 100%; display: flex; justify-content: space-between; align-items: center;
}
.news-date { color: #999; font-size: 13px; }
</style>
