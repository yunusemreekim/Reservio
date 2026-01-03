<script setup>
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const authStore = useAuthStore();
const router = useRouter();

const handleLogout = () => {
  // Pinia'daki veriyi temizle
  authStore.logout();
  // Giriş sayfasına at
  router.push('/login');
};
</script>

<template>
  <nav v-if="authStore.user" class="navbar">
    <div class="logo">
      Rezervio
    </div>

    <div class="menu-items">
      <router-link to="/dashboard" class="nav-link">Salonlar</router-link>
      <router-link to="/my-reservations" class="nav-link">Rezervasyonlarım</router-link>

      <button @click="handleLogout" class="logout-btn">Çıkış Yap</button>
    </div>
  </nav>
</template>

<style scoped>
.navbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 15px 40px;
  background-color: #2c3e50;
  color: white;
  box-shadow: 0 2px 10px rgba(0,0,0,0.1);
}

.logo {
  font-size: 1.5rem;
  font-weight: bold;
  letter-spacing: 1px;
}

.menu-items {
  display: flex;
  align-items: center;
  gap: 20px;
}

.nav-link {
  color: #ecf0f1;
  text-decoration: none;
  font-size: 1rem;
  transition: color 0.3s;
}

.nav-link:hover, .router-link-active {
  color: #4CAF50; /* Aktif sayfa yeşil olur */
  font-weight: bold;
}

.logout-btn {
  background-color: #e74c3c;
  color: white;
  border: none;
  padding: 8px 15px;
  border-radius: 5px;
  cursor: pointer;
  font-weight: bold;
  transition: background 0.3s;
}

.logout-btn:hover {
  background-color: #c0392b;
}
</style>