import axios from 'axios'
import { ElMessage } from 'element-plus'   // ElementPlus 的消息提示组件
import router from '../router'

// 1. 创建一个 axios 实例，统一配置
const request = axios.create({
    baseURL: 'http://localhost:8080',   // 后端地址，之后调接口只写 /api/... 即可
    timeout: 10000                      // 请求超过 10 秒就算超时
})

// 2. 请求拦截器：发请求前，根据请求地址自动带上对应的 token
//    /api/admin/** 用管理员 token('token')，其它(用户/前台)用用户 token('userToken')
request.interceptors.request.use(
    config => {
        const url = config.url || ''
        const token = url.startsWith('/api/admin')
            ? localStorage.getItem('token')        // 管理员
            : localStorage.getItem('userToken')    // 普通用户
        if (token) {
            config.headers.token = token                 // 放进请求头，名字叫 token（对应后端）
        }
        return config                                  // 必须 return，请求才会继续发出
    },
    error => {
        return Promise.reject(error)
    }
)
// 3. 响应拦截器：收到响应后，统一拆壳 + 处理错误
request.interceptors.response.use(
    response => {
        const res = response.data            // response.data 就是后端返回的 {code,msg,data}
        if (res.code === 200) {
            return res.data                    // 成功：只把里面的 data 交给页面
        } else {
            // 业务失败（比如密码错），弹出后端给的 msg
            ElMessage.error(res.msg || '请求失败')
            return Promise.reject(res)
        }
    },
    error => {
        // HTTP 层面的错误（401、500、网络断了等）
        if (error.response && error.response.status === 401) {
            ElMessage.error('登录已过期，请重新登录')
            const url = error.config?.url || ''
            if (url.startsWith('/api/admin')) {
                localStorage.removeItem('token')
                router.push('/login')             // 管理员回后台登录
            } else {
                localStorage.removeItem('userToken')
                router.push('/user/login')        // 用户回前台登录
            }
        } else {
            ElMessage.error('网络错误或服务器异常')
        }
        return Promise.reject(error)
    }
)

export default request