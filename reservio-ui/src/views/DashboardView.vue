<script setup>
import { ref, computed } from 'vue';
import { useAuthStore } from '@/stores/auth';
import api from '@/services/api';

const authStore = useAuthStore();
const showModal = ref(false);
const selectedRoom = ref(null);
const loading = ref(false);

const bookingForm = ref({
  date: '',
  startTime: '',
  endTime: ''
});

const today = computed(() => new Date().toISOString().split('T')[0]);

const rooms = ref([
  { id: 1, name: 'Toplantı Odası 1' },
  { id: 2, name: 'Toplantı Odası 2' },
  { id: 3, name: 'Toplantı Odası 3' }
]);

const openBookingModal = (room) => {
  selectedRoom.value = room;
  showModal.value = true;
  // Formu temizle
  bookingForm.value = { date: '', startTime: '', endTime: '' };
};

const closeModal = () => {
  showModal.value = false;
  selectedRoom.value = null;
};

const confirmBooking = async () => {
  if (!bookingForm.value.date || !bookingForm.value.startTime || !bookingForm.value.endTime) {
    alert("Lütfen tarih ve saat bilgilerini eksiksiz giriniz.");
    return;
  }

  const startDateTime = `${bookingForm.value.date}T${bookingForm.value.startTime}:00`;
  const endDateTime = `${bookingForm.value.date}T${bookingForm.value.endTime}:00`;

  const reservationData = {
    userId: authStore.user?.id ? parseInt(authStore.user.id) : 1,
    meetingRoomId: parseInt(selectedRoom.value.id),
    startingTime: startDateTime,
    endingTime: endDateTime
  };

  console.log("Backend'e gönderilen JSON:", JSON.stringify(reservationData, null, 2));

  try {
    loading.value = true;
    const response = await api.post('/reservation/save', reservationData);
    console.log("Başarılı Cevap:", response.data);
    alert(`${selectedRoom.value.name} başarıyla ayırtıldı! ✅`);
    closeModal();
  } catch (error) {
    console.error("Hata Detayı:", error);
    let errorMessage = "Rezervasyon oluşturulamadı.";
    if (error.response) {
      if (error.response.data && error.response.data.message) {
         errorMessage = `Sunucu Hatası: ${error.response.data.message}`;
      } else if (error.response.status === 400) {
         errorMessage = "Hata (400): Seçilen saat dolu veya format hatalı.";
      }
    }
    alert(errorMessage);
  } finally {
    loading.value = false;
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

    <main class="main-content">

      <header class="page-header">
        <h1>Toplantı Odası Seçimi</h1>
        <p>Lütfen rezervasyon yapmak istediğiniz odayı seçiniz.</p>
      </header>

      <div class="room-grid">
        <div v-for="room in rooms" :key="room.id" class="room-card">
          <div class="card-body">
            <h3>{{ room.name }}</h3>
            <button @click="openBookingModal(room)" class="action-btn">
              SEÇ & TARİH GİR
            </button>
          </div>
        </div>
      </div>

    </main>

    <div v-if="showModal" class="modal-overlay" @click.self="closeModal">
      <div class="modal-content">
        <div class="modal-header">
          <h2>{{ selectedRoom?.name }}</h2>
          <button @click="closeModal" class="close-btn">×</button>
        </div>

        <div class="modal-body">
          <p class="info-text">Tarih ve saat aralığını giriniz:</p>

          <div class="form-group">
            <label>Tarih:</label>
            <input type="date" v-model="bookingForm.date" :min="today" class="form-input">
          </div>

          <div class="form-row">
            <div class="form-group">
              <label>Başlangıç:</label>
              <input type="time" v-model="bookingForm.startTime" class="form-input">
            </div>
            <div class="form-group">
              <label>Bitiş:</label>
              <input type="time" v-model="bookingForm.endTime" class="form-input">
            </div>
          </div>
        </div>

        <div class="modal-footer">
          <button @click="closeModal" class="cancel-btn">İptal</button>
          <button @click="confirmBooking" class="confirm-btn" :disabled="loading">
            {{ loading ? 'Kaydediliyor...' : 'Onayla ve Kaydet' }}
          </button>
        </div>
      </div>
    </div>

  </div>
</template>

<style>
body, html, #app {
  margin: 0;
  padding: 0;
  width: 100%;
  height: 100%;
  display: block !important;
  box-sizing: border-box;
  background-color: #f8f9fa;
}
</style>

<style scoped>

.app-container {
  font-family: 'Segoe UI', sans-serif;
  min-height: 100vh;
  width: 100vw;
  display: flex;
  flex-direction: column;
}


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

.main-content {
  flex: 1;
  width: 100%;
  max-width: 1400px;
  margin: 0 auto;
  padding: 40px 20px;
  box-sizing: border-box;
}

.page-header { text-align: center; margin-bottom: 50px; }
.page-header h1 { color: #2c3e50; font-size: 2.2rem; margin-bottom: 10px; }
.page-header p { color: #7f8c8d; font-size: 1.1rem; }


.room-grid {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 30px;
  width: 100%;
}

.room-card {
  background: white; border-radius: 12px;
  box-shadow: 0 4px 15px rgba(0,0,0,0.05); border: 1px solid #eee;
  transition: transform 0.2s, box-shadow 0.2s;
  text-align: center; padding: 40px 20px;
  display: flex; flex-direction: column; justify-content: center;
  height: 250px;
}

.room-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 10px 25px rgba(0,0,0,0.1);
  border-color: #3498db;
}

.room-card h3 {
  font-size: 1.6rem; color: #2c3e50; margin: 0 0 30px 0; font-weight: 600;
}

.action-btn {
  padding: 15px 30px; background: #3498db; color: white;
  border: none; border-radius: 8px; font-weight: 600; cursor: pointer;
  transition: 0.2s; font-size: 1rem;
}
.action-btn:hover { background: #2980b9; }

.modal-overlay {
  position: fixed; top: 0; left: 0; width: 100%; height: 100%;
  background: rgba(0,0,0,0.5); display: flex; justify-content: center; align-items: center; z-index: 1000;
}
.modal-content {
  background: white; width: 90%; max-width: 500px; border-radius: 12px; overflow: hidden;
  box-shadow: 0 20px 40px rgba(0,0,0,0.2);
}
.modal-header {
  background: #2c3e50; color: white; padding: 20px; display: flex; justify-content: space-between; align-items: center;
}
.close-btn { background: none; border: none; color: white; font-size: 1.5rem; cursor: pointer; }
.modal-body { padding: 30px; }
.info-text { margin-bottom: 20px; color: #666; font-size: 1.1rem; text-align: center;}
.form-group { margin-bottom: 20px; }
.form-input { width: 100%; padding: 12px; border: 1px solid #ddd; border-radius: 6px; font-size: 1rem; box-sizing: border-box;}
.form-row { display: flex; gap: 20px; }
.form-row .form-group { flex: 1; }
.modal-footer { padding: 20px 30px; background: #f1f1f1; text-align: right; display: flex; justify-content: flex-end; gap: 15px;}
.cancel-btn { padding: 10px 20px; border: 1px solid #ddd; background: white; border-radius: 6px; cursor: pointer; font-weight: bold; color: #555;}
.confirm-btn {
  background: #27ae60; color: white; padding: 10px 25px;
  border: none; border-radius: 6px; font-weight: bold; cursor: pointer;
}
.confirm-btn:hover { background: #219150; }
.confirm-btn:disabled { background: #ccc; cursor: not-allowed; }
</style>