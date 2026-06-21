<script setup>
import { ref, onMounted } from 'vue'
import * as echarts from 'echarts'
import request from '../utils/request'

// 四个统计数字
const stats = ref({ heritageCount: 0, newsCount: 0, userCount: 0, applicationCount: 0 })

// 两个图表的「容器」DOM，用 ref 关联到模板里的 div
const barRef = ref(null)
const pieRef = ref(null)

onMounted(async () => {
  // 1. 拉统计数据
  const data = await request.get('/api/admin/dashboard/stats')
  stats.value = data

  // 2. 柱状图：四类数量
  const bar = echarts.init(barRef.value)
  bar.setOption({
    title: { text: '数据统计' },
    tooltip: {},
    xAxis: { data: ['非遗项目', '新闻资讯', '用户', '项目申报'] },
    yAxis: {},
    series: [{
      type: 'bar',
      data: [data.heritageCount, data.newsCount, data.userCount, data.applicationCount],
      itemStyle: { color: '#409EFF' }
    }]
  })

  // 3. 饼图：各类别下的非遗项目数（categoryStats 是 [{name, value}] 数组）
  const pie = echarts.init(pieRef.value)
  pie.setOption({
    title: { text: '分类统计' },
    tooltip: { trigger: 'item' },
    legend: { bottom: 0 },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],     // 内外半径，做成环形
      data: data.categoryStats     // 后端给的就是 {name,value} 格式，直接用
    }]
  })
})
</script>

<template>
  <div>
    <!-- 统计卡片：一行四个 -->
    <el-row :gutter="20" style="margin-bottom: 20px">
      <el-col :span="6">
        <el-card><div class="stat-label">非遗项目</div><div class="stat-num">{{ stats.heritageCount }}</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card><div class="stat-label">新闻资讯</div><div class="stat-num">{{ stats.newsCount }}</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card><div class="stat-label">用户</div><div class="stat-num">{{ stats.userCount }}</div></el-card>
      </el-col>
      <el-col :span="6">
        <el-card><div class="stat-label">项目申报</div><div class="stat-num">{{ stats.applicationCount }}</div></el-card>
      </el-col>
    </el-row>

    <!-- 两个图表 -->
    <el-row :gutter="20">
      <el-col :span="12">
        <el-card>
          <div ref="barRef" style="height: 400px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card>
          <div ref="pieRef" style="height: 400px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<style scoped>
.stat-label { color: #909399; font-size: 14px; }
.stat-num { font-size: 32px; font-weight: bold; margin-top: 8px; }
</style>
