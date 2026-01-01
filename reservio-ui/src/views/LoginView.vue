<script setup>
import { ref } from 'vue';
import api from '@/services/api';
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const email = ref('');
const password = ref('');
const authStore = useAuthStore();
const router = useRouter();

const handleLogin = async () => {
  try {
    const response = await api.post('/user/login', {
      email: email.value,
      password: password.value
    });
    authStore.login(response.data);
    router.push('/reservation');
  } catch (error) {
    alert("Giriş Başarısız!");
  }
};
</script>

<template>
  <div class="full-screen-container">

    <div class="desktop-card">

      <div class="card-header">
        <h2>Hoş Geldiniz</h2>
        <p>Lütfen hesabınıza giriş yapın</p>
      </div>

      <div class="card-body">
        <div class="input-group">
          <label>E-Posta</label>
          <input v-model="email" type="text" placeholder="mail@adresiniz.com" />
        </div>

        <div class="input-group">
          <label>Şifre</label>
          <input v-model="password" type="password" placeholder="******" />
        </div>

        <button @click="handleLogin" class="login-btn">Giriş Yap</button>

        <p class="link-text" @click="router.push('/register')">
          Hesabın yok mu? <span>Kayıt Ol</span>
        </p>
      </div>
    </div>

  </div>
</template>

<style scoped>
/* 1. ZORLA TAM EKRAN YAPMA (Burası siyah kenarları yok eder) */
.full-screen-container {
  position: fixed; /* Sayfaya çiviler */
  top: 0;
  left: 0;
  width: 100vw; /* Ekran genişliğinin tamamı */
  height: 100vh; /* Ekran yüksekliğinin tamamı */
  background-color: #2c3e50; /* Arka plan rengi (Lacivert/Gri) */
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 1000; /* Her şeyin üstünde dursun */
}

/* 2. ORTADAKİ KART (Hocaya sunmalık geniş tasarım) */
.desktop-card {
  background-color: white;
  width: 60%; /* Ekranın %60'ını kaplasın (Baya geniş) */
  min-width: 800px; /* Küçülürse de en az 800px kalsın */
  display: flex; /* İçeriği yan yana dizebiliriz istersen */
  flex-direction: column; /* Şimdilik alt alta olsun */
  border-radius: 20px;
  overflow: hidden; /* Köşelerden taşmayı engelle */
  box-shadow: 0 20px 50px rgba(0,0,0, 0.5); /* Havalı gölge */
}

/* Başlık Kısmı (Süsleme) */
.card-header {
  background-color: #4CAF50;
  padding: 40px;
  text-align: center;
  color: white;
}

.card-header h2 {
  margin: 0;
  font-size: 32px;
}

.card-header p {
  margin-top: 10px;
  opacity: 0.9;
  font-size: 18px;
}

/* Formun İçi */
.card-body {
  padding: 50px;
}

/* Inputlar */
.input-group {
  margin-bottom: 25px;
}

label {
  display: block;
  margin-bottom: 10px;
  font-size: 18px; /* Yazılar büyük */
  font-weight: bold;
  color: #333;
}

input {
  width: 100%;
  padding: 18px; /* Inputlar büyük */
  font-size: 16px;
  border: 2px solid #ddd;
  border-radius: 10px;
  background-color: #f8f9fa;
}

/* Buton */
.login-btn {
  width: 100%;
  padding: 20px;
  background-color: #333;
  color: white;
  font-size: 20px;
  font-weight: bold;
  border: none;
  border-radius: 10px;
  cursor: pointer;
  margin-top: 10px;
  transition: 0.3s;
}

.login-btn:hover {
  background-color: #000;
  transform: scale(1.02); /* Üstüne gelince hafif büyür */
}

/* Alt Link */
.link-text {
  text-align: center;
  margin-top: 30px;
  font-size: 16px;
  cursor: pointer;
}
.link-text span {
  color: #4CAF50;
  font-weight: bold;
}
</style>