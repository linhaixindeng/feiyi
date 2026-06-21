<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import request from '../../utils/request'

const router = useRouter()
const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const list = ref([])
const searchName = ref('')

const loadList = async () => {
  list.value = await request.get('/api/portal/inheritor/list', { params: { name: searchName.value } })
}
const handleReset = () => {
  searchName.value = ''
  loadList()
}

onMounted(loadList)
</script>

<template>
  <div class="page">
    <h2 class="page-title">传承人</h2>
    <div class="filter">
      <el-input v-model="searchName" placeholder="姓名" style="width: 200px; margin-right: 10px" clearable />
      <el-button type="primary" @click="loadList">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <el-row :gutter="20">
      <el-col :span="6" v-for="i in list" :key="i.id">
        <el-card class="item-card" shadow="hover" @click="router.push(`/inheritor/${i.id}`)">
          <img :src="fullUrl(i.photo)" class="item-img" />
          <div class="item-name">{{ i.name }}</div>
          <div class="item-skill">{{ i.skill }}</div>
          <div class="item-loc">{{ i.location }}</div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.page { max-width: 1100px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.filter { margin-bottom: 20px; }
.item-card { margin-bottom: 20px; cursor: pointer; text-align: center; }
.item-img { width: 100%; height: 200px; object-fit: cover; }
.item-name { font-size: 16px; font-weight: bold; margin: 10px 0 6px; }
.item-skill { color: #8B4513; font-size: 14px; }
.item-loc { color: #999; font-size: 13px; }
</style>
