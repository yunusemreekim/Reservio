<script setup>
import { ref, onMounted } from 'vue';
import api from '@/services/api';
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const reservations = ref([]);
const loading = ref(true);
const authStore = useAuthStore();
const router = useRouter();

const getRoomName = (id) => {
  if (id === 1) return 'Toplantı Odası 1';
  if (id === 2) return 'Toplantı Odası 2';
  if (id === 3) return 'Toplantı Odası 3';
  return 'Bilinmeyen Oda (' + id + ')';
};

const formatDate = (dateString) => {
  if (!dateString) return '';
  const date = new Date(dateString);
  return date.toLocaleString('tr-TR');
};

onMounted(async () => {
  await fetchMyReservations();
});

const fetchMyReservations = async () => {
  if (!authStore.user || !authStore.user.id) {
    loading.value = false;
    return;
  }
  try {
    const response = await api.get(`/reservation/user/${authStore.user.id}`);
    reservations.value = response.data;
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};

const cancelReservation = async (id) => {
  if (!id) return;
  if (!confirm("Toplantı rezervasyonunu iptal etmek istediğinize emin misiniz?")) return;

  try {
    await api.delete(`/reservation/delete/${id}`);
    reservations.value = reservations.value.filter(r => r.id !== id);
    alert("Rezervasyon iptal edildi.");
  } catch (error) {
    alert("İptal işlemi başarısız.");
  }
};
</script>

<template>
  <div class="app-container">

    <nav class="navbar">
      <div class="logo">Reservio</div>
      <div class="nav-right">
        <div class="user-profile">👤 {{ authStore.user?.name || 'Kullanıcı' }}</div>
      </div>
    </nav>

    <div class="container">
      <h1>Toplantı Takvimim</h1>

      <div v-if="loading" class="loading">Yükleniyor...</div>

      <div v-else-if="reservations.length === 0" class="empty-state">
        <p>Planlanmış bir toplantınız bulunmuyor.</p>
        <router-link to="/dashboard" class="go-book-btn">Toplantı Odası Ayırt</router-link>
      </div>

      <table v-else class="res-table">
        <thead>
          <tr>
            <th>ID</th>
            <th>Toplantı Odası</th>
            <th>Başlangıç</th>
            <th>Bitiş</th>
            <th>İşlem</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="res in reservations" :key="res.id">
            <td>#{{ res.id }}</td>
            <td>{{ getRoomName(res.meetingRoomId) }}</td>
            <td>{{ formatDate(res.startingTime) }}</td>
            <td>{{ formatDate(res.endingTime) }}</td>
            <td>
              <button @click="cancelReservation(res.id)" class="cancel-btn">İptal</button>
            </td>
          </tr>
        </tbody>
      </table>
    </div>
  </div>
</template>

<style>
body, html, #app {
  margin: 0;
  padding: 0;
  width: 100%;
  height: 100%;
  display: block !important; /* Flex yapısını iptal et */
  box-sizing: border-box;
  background-color: #f8f9fa;
}
</style>

<style scoped>
/* Genel Yapı */
.app-container {
  font-family: 'Segoe UI', sans-serif;
  min-height: 100vh;
  width: 100vw; /* Ekran genişliğini zorla */
  display: flex;
  flex-direction: column;
}

/* Navbar - TAM GENİŞLİK */
.navbar {
  background: #2c3e50;
  color: white;
  padding: 15px 40px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  width: 100%;
  box-sizing: border-box;
  position: sticky;
  top: 0;
  z-index: 100;
}
.logo { font-size: 1.4rem; font-weight: bold; letter-spacing: 1px;}
.user-profile { font-weight: 500; font-size: 1.1rem;}

/* İçerik Alanı (Container) */
.container {
  flex: 1; /* Navbar'dan kalan alanı kapla */
  width: 100%;
  max-width: 1200px; /* İçerik çok dağılmasın, max bu kadar genişlesin */
  margin: 40px auto; /* Ortala */
  padding: 0 20px;
  box-sizing: border-box;
}

h1 {
  text-align: center;
  color: #2c3e50;
  margin-bottom: 30px;
  font-size: 2rem;
}

/* Tablo Ayarları */
.res-table {
  width: 100%;
  border-collapse: collapse;
  background: white;
  box-shadow: 0 4px 15px rgba(0,0,0,0.05);
  border-radius: 12px;
  overflow: hidden;
}

.res-table th, .res-table td {
  padding: 20px 25px;
  text-align: left;
  border-bottom: 1px solid #eee;
  font-size: 1rem;
}

.res-table th {
  background-color: #34495e;
  color: white;
  text-transform: uppercase;
  font-size: 0.9rem;
  letter-spacing: 1px;
}

.res-table tr:hover {
  background-color: #f1f2f6;
  transition: background-color 0.2s;
}

/* İptal Butonu */
.cancel-btn {
  background-color: #e74c3c;
  color: white;
  border: none;
  padding: 10px 20px;
  border-radius: 6px;
  cursor: pointer;
  font-weight: bold;
  transition: background 0.2s;
}
.cancel-btn:hover { background-color: #c0392b; }

/* Boş Durum */
.empty-state {
  text-align: center;
  padding: 80px;
  color: #777;
  background: white;
  border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0,0,0,0.05);
}

.go-book-btn {
  display: inline-block;
  margin-top: 20px;
  background: #2980b9;
  color: white;
  padding: 12px 25px;
  text-decoration: none;
  border-radius: 6px;
  font-weight: 600;
}
</style>