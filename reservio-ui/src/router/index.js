import { createRouter, createWebHistory } from 'vue-router'

// Sayfalarımızı (View) içeri alıyoruz
// DİKKAT: views klasörünün içinde bu dosyaların olduğundan emin ol!
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/login' // Uygulama açılınca direkt Login'e atsın
    },
    {
      path: '/login',
      name: 'login',
      component: LoginView
    },
    {
      path: '/register',
      name: 'register',
      component: RegisterView
    }
  ]
})

export default router