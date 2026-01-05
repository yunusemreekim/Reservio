import { createRouter, createWebHistory } from 'vue-router'
import LoginView from '../views/LoginView.vue'
import RegisterView from '../views/RegisterView.vue'
import DashboardView from '../views/DashboardView.vue'
import { useAuthStore } from '@/stores/auth'
import MyReservationsView from '../views/MyReservationsView.vue';

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      redirect: '/login'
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
    },
    {
      path: '/dashboard',
      name: 'dashboard',
      component: DashboardView
    },
    {
      path: '/my-reservations',
      name: 'my-reservations',
      component: MyReservationsView
    }
  ]
})

// Navigation Guard (Güvenlik Kontrolü)
router.beforeEach((to, from, next) => {
  const publicPages = ['/login', '/register'];
  const authRequired = !publicPages.includes(to.path);
  const authStore = useAuthStore();

  // Eğer sayfaya giriş gerekliyse ama kullanıcı yoksa -> Login'e at
  if (authRequired && !authStore.user) {
    next('/login');
  } else {
    next();
  }
});

export default router