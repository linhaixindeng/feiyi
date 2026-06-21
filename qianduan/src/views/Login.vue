<script setup>
  import { ref } from 'vue'
  import { useRouter } from 'vue-router'      // vue-router 提供的组合式函数
  import { ElMessage } from 'element-plus'    // 成功提示
  import request from '../utils/request'      // 我们自己配好的 axios 实例

  const router = useRouter()                  // 拿到路由，用来跳页面

  // 用一个对象存登录表单的两个字段，初始都是空字符串
  const loginForm = ref({
    username: '',
    password: ''
  })

  // 点登录按钮时调用（用了 await，所以函数前面加 async）
  const handleLogin = async () => {
    // 简单校验：用户名/密码不能为空
    if (!loginForm.value.username || !loginForm.value.password) {
      ElMessage.warning('请输入用户名和密码')
      return
    }

    // 调后端 POST /api/admin/login，body 是 {username, password}
    // 拦截器已经拆过壳，这里的 token 直接就是后端 data 里的那串字符串
    const token = await request.post('/api/admin/login', loginForm.value)

    // 把 token 存进浏览器本地，以后请求拦截器会自动带上它
    localStorage.setItem('token', token)

    ElMessage.success('登录成功')
    router.push('/admin')                     // 跳到后台首页
  }
</script>

<template>
  <div class="login-container">
    <el-form :model="loginForm" class="login-box">
      <h2>非遗管理系统 - 登录</h2>

      <el-form-item>
        <el-input v-model="loginForm.username" placeholder="请输入用户名" />
      </el-form-item>

      <el-form-item>
        <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" show-password />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="handleLogin" style="width: 100%">登录</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  height: 100vh;
  background-color: #f0f2f5;
}
.login-box {
  width: 350px;
  padding: 30px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}
</style>