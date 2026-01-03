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


/*<script setup>
import { RouterView } from 'vue-router';
import Navbar from '@/components/Navbar.vue'; // <--- 1. Navbar'ı içeri aktarıyoruz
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
/* GLOBAL STİLLER (Tüm sayfalarda geçerli) */

/* Yazı Tipi ve Arka Plan */
body {
  margin: 0;
  padding: 0;
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
  background-color: #f4f6f8; /* Hafif gri arka plan göz yormaz */
  color: #333;
  overflow-x: hidden; /* Yatay kaydırmayı engelle */
}

/* Kutu Modeli Ayarı (Paddingler genişliği bozmasın) */
*, *::before, *::after {
  box-sizing: border-box;
}

/* Navbar "fixed" (sabit) olduğu için sayfanın en tepesine yapışır.
  Bu yüzden alttaki içeriğin Navbar'ın altında kalmaması için
  yukarıdan biraz boşluk bırakmamız gerekir.
*/
.main-content {
  padding-top: 80px; /* Navbar yüksekliğinden biraz fazla boşluk */
  min-height: 100vh; /* Sayfa içeriği az olsa bile ekranı kaplasın */
  width: 100%;
}
</style>