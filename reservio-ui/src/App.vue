<script setup>
import { RouterView } from 'vue-router'; // <--- BU SATIR ŞART
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const authStore = useAuthStore();
const router = useRouter();

const handleLogout = () => {
  authStore.logout();
  router.push('/login');
};
</script>

<template>
  <div class="main-container">
    <header class="top-header">
      <h1 class="app-name">Reservio</h1>
      <button v-if="authStore.user" @click="handleLogout" class="logout-btn">Çıkış</button>
    </header>

    <div class="content-box">
      <RouterView />  </div>
  </div>
</template>

<style>
/* Sayfa Genel Ayarı */
body {
  margin: 0;
  padding: 0;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f0f2f5;
  overflow-x: hidden;
}

/* NAVBAR AYARLARI (En Üstte Duracak) */
nav, header {
  width: 100%;
  height: 60px;      /* Bar yüksekliği */
  background-color: #333;
  color: white;
  display: flex;
  align-items: center;
  padding: 0 20px;
  box-sizing: border-box;
  position: fixed;   /* Sayfaya çivile */
  top: 0;
  left: 0;
  z-index: 9999;     /* KRİTİK NOKTA: Her şeyin üstünde dursun */
}

/* İçerik navbar'ın altında kalmasın */
#app {
  margin-top: 60px;
}
</style>