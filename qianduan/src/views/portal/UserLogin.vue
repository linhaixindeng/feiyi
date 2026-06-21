<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

const router = useRouter()
const form = ref({ username: '', password: '' })

const handleLogin = async () => {
  if (!form.value.username || !form.value.password) {
    ElMessage.warning('请输入用户名和密码')
    return
  }
  const token = await request.post('/api/user/login', form.value)
  // 前台用户 token 存 userToken，和管理员的 token 分开
  localStorage.setItem('userToken', token)
  localStorage.setItem('username', form.value.username)
  ElMessage.success('登录成功')
  router.push('/')
}
</script>

<template>
  <div class="login-container">
    <div class="login-box">
      <h2>用户登录</h2>
      <el-form :model="form">
        <el-form-item>
          <el-input v-model="form.username" placeholder="用户名" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width:100%" @click="handleLogin">登录</el-button>
        </el-form-item>
      </el-form>
      <div class="bottom">
        还没有账号？<el-link type="primary" @click="router.push('/user/register')">去注册</el-link>
        <el-link @click="router.push('/')" style="float:right">返回首页</el-link>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-container { display: flex; justify-content: center; align-items: center; height: 100vh; background: #f0f2f5; }
.login-box { width: 360px; padding: 30px; background: #fff; border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); }
.login-box h2 { text-align: center; margin-bottom: 20px; }
.bottom { font-size: 13px; color: #666; }
</style>
