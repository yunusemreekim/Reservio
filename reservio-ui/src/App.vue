<script setup>
import { RouterView } from 'vue-router';
import Navbar from '@/components/Navbar.vue';
</script>

<template>
  <div class="app-layout">
    <Navbar />

    <main class="main-content">
      <RouterView />
    </main>
  </div>
</template>

<style>
/* GLOBAL STİLLER */
body {
  margin: 0;
  padding: 0;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;

  /* SEÇENEK 1: Aydınlık, Modern Gradient Arka Plan */
  /* Sol üstten sağ alta doğru hafif gri-mavi geçişi */
  background: linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%);

  color: #333;
  overflow-x: hidden;
  min-height: 100vh; /* Arka plan tüm ekranı kaplasın */
}

*, *::before, *::after {
  box-sizing: border-box;
}

.main-content {
  padding-top: 80px; /* Navbar'ın altında kalmaması için boşluk */
  min-height: 100vh;
  width: 100%;
}
</style>


