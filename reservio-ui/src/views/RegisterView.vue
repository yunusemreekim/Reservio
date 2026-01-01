<script setup>
import { ref } from 'vue';
import api from '@/services/api';
import { useRouter } from 'vue-router';

const firstName = ref('');
const lastName = ref('');
const email = ref('');
const password = ref('');
const router = useRouter();

const handleRegister = async () => {
  try {
    await api.post('/user/save', {
      firstName: firstName.value,
      lastName: lastName.value,
      email: email.value,
      password: password.value,
      role: 'USER'
    });
    alert("Kayıt Başarılı! Giriş yapabilirsin.");
    router.push('/login');
  } catch (error) {
    console.error(error);
    alert("Kayıt olunamadı. Lütfen bilgileri kontrol et.");
  }
};
</script>

<template>
  <div class="full-screen-container">

    <div class="desktop-card">

      <div class="card-header">
        <h2>Aramıza Katıl</h2>
        <p>Hemen ücretsiz hesap oluştur</p>
      </div>

      <div class="card-body">

        <div class="row">
          <div class="input-group half">
            <label>Ad</label>
            <input v-model="firstName" type="text" placeholder="Adın" />
          </div>
          <div class="input-group half">
            <label>Soyad</label>
            <input v-model="lastName" type="text" placeholder="Soyadın" />
          </div>
        </div>

        <div class="input-group">
          <label>E-Posta</label>
          <input v-model="email" type="email" placeholder="ornek@email.com" />
        </div>

        <div class="input-group">
          <label>Şifre</label>
          <input v-model="password" type="password" placeholder="******" />
        </div>

        <button @click="handleRegister" class="action-btn">Kayıt Ol</button>

        <p class="link-text" @click="router.push('/login')">
          Zaten hesabın var mı? <span>Giriş Yap</span>
        </p>
      </div>
    </div>

  </div>
</template>

<style scoped>
/* 1. ZORLA TAM EKRAN YAPMA */
.full-screen-container {
  position: fixed;
  top: 0;
  left: 0;
  width: 100vw;
  height: 100vh;
  background-color: #2c3e50; /* Arka plan rengi */
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 2000; /* Navbar'ın da üstünde dursun (Login/Register özel sayfa çünkü) */
}

/* 2. ORTADAKİ KART */
.desktop-card {
  background-color: white;
  width: 60%;
  min-width: 800px; /* Geniş kart */
  display: flex;
  flex-direction: column;
  border-radius: 20px;
  overflow: hidden;
  box-shadow: 0 20px 50px rgba(0,0,0, 0.5);
}

/* Başlık Kısmı */
.card-header {
  background-color: #ff9800; /* Register için farklı renk (Turuncu) */
  padding: 30px;
  text-align: center;
  color: white;
}

.card-header h2 {
  margin: 0;
  font-size: 32px;
}

.card-header p {
  margin-top: 5px;
  font-size: 18px;
  opacity: 0.9;
}

/* Form Kısmı */
.card-body {
  padding: 40px;
}

/* Yan Yana Inputlar İçin */
.row {
  display: flex;
  gap: 20px; /* Aradaki boşluk */
}
.half {
  flex: 1; /* Eşit paylaşsınlar */
}

.input-group {
  margin-bottom: 20px;
}

label {
  display: block;
  margin-bottom: 8px;
  font-size: 16px;
  font-weight: bold;
  color: #333;
}

input {
  width: 100%;
  padding: 15px;
  font-size: 16px;
  border: 2px solid #ddd;
  border-radius: 8px;
  background-color: #f9f9f9;
  box-sizing: border-box; /* Taşmayı engeller */
}

input:focus {
  outline: none;
  border-color: #ff9800; /* Odaklanınca turuncu */
  background-color: white;
}

/* Buton */
.action-btn {
  width: 100%;
  padding: 18px;
  background-color: #333;
  color: white;
  font-size: 18px;
  font-weight: bold;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  margin-top: 10px;
  transition: 0.3s;
}

.action-btn:hover {
  background-color: #000;
  transform: translateY(-2px);
}

/* Alt Link */
.link-text {
  text-align: center;
  margin-top: 20px;
  font-size: 16px;
  cursor: pointer;
}
.link-text span {
  color: #ff9800;
  font-weight: bold;
}
</style>