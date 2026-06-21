import { createRouter, createWebHistory } from 'vue-router'
import Login from '../views/Login.vue'
import Admin from '../views/Admin.vue'
import Dashboard from '../views/Dashboard.vue'
import Carousel from '../views/Carousel.vue'
import News from '../views/News.vue'
import Activity from '../views/Activity.vue'
import Inheritor from '../views/Inheritor.vue'
import ApplicationCategory from '../views/ApplicationCategory.vue'
import Heritage from '../views/Heritage.vue'
import Application from '../views/Application.vue'
import Message from '../views/Message.vue'
import AboutUs from '../views/AboutUs.vue'

// 用户前台
import PortalLayout from '../views/portal/PortalLayout.vue'
import PortalHome from '../views/portal/PortalHome.vue'
import PortalHeritage from '../views/portal/PortalHeritage.vue'
import PortalHeritageDetail from '../views/portal/PortalHeritageDetail.vue'
import PortalNews from '../views/portal/PortalNews.vue'
import PortalNewsDetail from '../views/portal/PortalNewsDetail.vue'
import PortalActivity from '../views/portal/PortalActivity.vue'
import PortalActivityDetail from '../views/portal/PortalActivityDetail.vue'
import PortalInheritor from '../views/portal/PortalInheritor.vue'
import PortalInheritorDetail from '../views/portal/PortalInheritorDetail.vue'
import PortalAbout from '../views/portal/PortalAbout.vue'
import PortalApplication from '../views/portal/PortalApplication.vue'
import PortalMessage from '../views/portal/PortalMessage.vue'
import UserLogin from '../views/portal/UserLogin.vue'
import UserRegister from '../views/portal/UserRegister.vue'
import UserCenter from '../views/portal/UserCenter.vue'

const routes = [
    { path: '/login', component: Login },   // 管理员登录
    { path: '/user/login', component: UserLogin },       // 前台用户登录（独立整页）
    { path: '/user/register', component: UserRegister },
    {
        path: '/admin',
        component: Admin,          // 外壳：左菜单 + 顶栏 + 内容区(router-view)
        redirect: '/admin/dashboard',  // 直接访问 /admin 时，默认进首页
        children: [
            // children 里的页面会显示在 Admin.vue 的 <router-view /> 处
            { path: 'dashboard', component: Dashboard },   // 注意：子路径不写开头的 /
            { path: 'carousel', component: Carousel },
            { path: 'news', component: News },
            { path: 'activity', component: Activity },
            { path: 'inheritor', component: Inheritor },
            { path: 'applicationCategory', component: ApplicationCategory },
            { path: 'heritage', component: Heritage },
            { path: 'application', component: Application },
            { path: 'message', component: Message },
            { path: 'about', component: AboutUs },
        ]
    },
    // 用户前台：/ 是公开网站，子页显示在 PortalLayout 的 router-view 里
    {
        path: '/',
        component: PortalLayout,
        children: [
            { path: '', component: PortalHome },   // 空路径 = 访问 / 时的默认页（首页）
            { path: 'heritage', component: PortalHeritage },
            { path: 'heritage/:id', component: PortalHeritageDetail },   // :id 是动态参数
            { path: 'news', component: PortalNews },
            { path: 'news/:id', component: PortalNewsDetail },
            { path: 'activity', component: PortalActivity },
            { path: 'activity/:id', component: PortalActivityDetail },
            { path: 'inheritor', component: PortalInheritor },
            { path: 'inheritor/:id', component: PortalInheritorDetail },
            { path: 'about', component: PortalAbout },
            { path: 'application', component: PortalApplication },
            { path: 'message', component: PortalMessage },
            { path: 'user/center', component: UserCenter },   // 个人中心（在前台布局内，保留导航栏）
        ]
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router
