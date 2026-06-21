<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

const router = useRouter()

const categories = ref([])
const form = ref({
  categoryId: null, name: '', summary: '', description: '',
  pedigree: '', inheritorInfo: '', contact: ''
})

// 选中类别后，显示对应的「申报须知」
const selectedNotice = computed(() => {
  const c = categories.value.find(c => c.id === form.value.categoryId)
  return c ? c.notice : ''
})

const handleSubmit = async () => {
  // 申报需要登录
  if (!localStorage.getItem('userToken')) {
    ElMessage.warning('请先登录后再申报')
    router.push('/user/login')
    return
  }
  if (!form.value.categoryId || !form.value.name) {
    ElMessage.warning('请选择类别并填写项目名称')
    return
  }
  await request.post('/api/user/application/submit', form.value)
  ElMessage.success('提交成功，请等待审核')
  form.value = { categoryId: null, name: '', summary: '', description: '', pedigree: '', inheritorInfo: '', contact: '' }
}

onMounted(async () => {
  categories.value = await request.get('/api/portal/applicationCategory/list')
})
</script>

<template>
  <div class="page">
    <h2 class="page-title">项目申报</h2>

    <el-card>
      <el-form :model="form" label-width="90px">
        <el-form-item label="申报类别">
          <el-select v-model="form.categoryId" placeholder="请选择申报类别">
            <el-option v-for="c in categories" :key="c.id" :label="c.name" :value="c.id" />
          </el-select>
        </el-form-item>

        <!-- 选了类别才显示须知 -->
        <el-alert v-if="selectedNotice" type="info" :closable="false" style="margin-bottom: 18px">
          <template #title><b>申报须知</b></template>
          <div class="notice">{{ selectedNotice }}</div>
        </el-alert>

        <el-form-item label="项目名称">
          <el-input v-model="form.name" />
        </el-form-item>
        <el-form-item label="项目简介">
          <el-input v-model="form.summary" type="textarea" />
        </el-form-item>
        <el-form-item label="详细介绍">
          <el-input v-model="form.description" type="textarea" :rows="4" />
        </el-form-item>
        <el-form-item label="传承谱系">
          <el-input v-model="form.pedigree" type="textarea" />
        </el-form-item>
        <el-form-item label="传承人信息">
          <el-input v-model="form.inheritorInfo" type="textarea" />
        </el-form-item>
        <el-form-item label="联系方式">
          <el-input v-model="form.contact" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">提交申报</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 800px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.notice { white-space: pre-wrap; line-height: 1.7; }
</style>
