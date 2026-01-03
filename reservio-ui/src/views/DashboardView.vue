<script setup>
import { ref, onMounted, computed } from 'vue';
import api from '@/services/api';
import { useAuthStore } from '@/stores/auth';
import { useRouter } from 'vue-router';

const rooms = ref([]);
const selectedDate = ref('');
const loading = ref(true);
const authStore = useAuthStore();
const router = useRouter();

// Geçmiş tarih seçilmesin (Bugün ve sonrası)
const today = computed(() => {
  return new Date().toISOString().split('T')[0];
});

onMounted(async () => {
  await fetchRooms();
});

const fetchRooms = async () => {
  try {
    loading.value = true;
    const response = await api.get('/rooms');
    rooms.value = response.data;
  } catch (error) {
    console.error("Hata:", error);
  } finally {
    loading.value = false;
  }
};

const handleBooking = async (roomId) => {
  if (!authStore.user) {
    alert("Oturum süreniz dolmuş.");
    router.push('/login');
    return;
  }
  if (!selectedDate.value) {
    alert("Lütfen bir toplantı tarihi seçiniz.");
    return;
  }

  const bookingData = {
    userId: authStore.user.id,
    roomId: roomId,
    reservationDate: selectedDate.value
  };

  try {
    await api.post('/reservations', bookingData);
    alert("Toplantı odası başarıyla ayırtıldı! ✅");
  } catch (error) {
    alert("Bu oda seçilen tarihte maalesef dolu.");
  }
};
</script>

<template>
  <div class="dashboard-container">

    <header class="page-header">
      <h1>Şirket Toplantı Odaları</h1>
      <p>Toplantınız için uygun odayı seçip yerinizi ayırtın.</p>
    </header>

    <div class="filter-section">
      <label for="date">Toplantı Tarihi:</label>
      <input
        id="date"
        type="date"
        v-model="selectedDate"
        :min="today"
        class="date-input"
      >
    </div>

    <div v-if="loading" class="loading-state">
      <div class="spinner"></div>
      <p>Odalar yükleniyor...</p>
    </div>

    <div v-else class="room-grid">
      <div v-for="room in rooms" :key="room.id" class="room-card">
        <div class="card-header">
          <h3>{{ room.name }}</h3>
          <span class="icon">🏢</span>
        </div>

        <div class="card-body">
          <div class="info-row">
            <span>👥 Kapasite: <strong>{{ room.capacity }} Kişi</strong></span>
          </div>

          <button @click="handleBooking(room.id)" class="book-btn">
            Odayı Ayırt
          </button>
        </div>
      </div>
    </div>

  </div>
</template>

<style scoped>
.dashboard-container { max-width: 1200px; margin: 0 auto; padding: 40px 20px; }

.page-header { text-align: center; margin-bottom: 40px; }
.page-header h1 { font-size: 2.2rem; color: #2c3e50; margin-bottom: 5px; }
.page-header p { color: #555; font-size: 1.1rem; }

.filter-section {
  background: white; padding: 20px; border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0,0,0,0.05); display: flex;
  justify-content: center; gap: 15px; margin-bottom: 30px;
}
.date-input { padding: 10px 15px; border: 1px solid #ddd; border-radius: 6px; font-size: 1rem;}

.room-grid { display: grid; grid-template-columns: repeat(auto-fill, minmax(280px, 1fr)); gap: 25px; }

.room-card {
  background: white; border-radius: 12px; overflow: hidden;
  box-shadow: 0 5px 15px rgba(0,0,0,0.05); border: 1px solid #eee;
  transition: transform 0.2s;
}
.room-card:hover { transform: translateY(-3px); }

.card-header {
  background: #34495e; /* Kurumsal Gri/Lacivert */
  color: white; padding: 20px; display: flex;
  justify-content: space-between; align-items: center;
}
.card-header h3 { margin: 0; font-size: 1.1rem; }
.icon { font-size: 1.2rem; }

.card-body { padding: 25px; display: flex; flex-direction: column; gap: 20px;}
.info-row { font-size: 1.1rem; color: #555; }

.book-btn {
  width: 100%; padding: 14px;
  background-color: #2980b9; /* Kurumsal Mavi */
  color: white; border: none; border-radius: 8px;
  font-weight: 600; cursor: pointer; transition: 0.2s; font-size: 1rem;
}
.book-btn:hover { background-color: #1a5276; }

.loading-state { text-align: center; padding: 40px; color: #777; }
.spinner {
  border: 4px solid #f3f3f3; border-top: 4px solid #3498db; border-radius: 50%;
  width: 30px; height: 30px; animation: spin 1s linear infinite; margin: 0 auto 10px auto;
}
@keyframes spin { 0% { transform: rotate(0deg); } 100% { transform: rotate(360deg); } }
</style>