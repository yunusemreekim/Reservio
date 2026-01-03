<script setup>
import { ref, onMounted } from 'vue';
import api from '@/services/api';
import { useAuthStore } from '@/stores/auth';

const reservations = ref([]);
const loading = ref(true);
const authStore = useAuthStore();

onMounted(async () => {
  await fetchMyReservations();
});

const fetchMyReservations = async () => {
  try {
    const response = await api.get(`/reservations/user/${authStore.user.id}`);
    reservations.value = response.data;
  } catch (error) {
    console.error(error);
  } finally {
    loading.value = false;
  }
};

const cancelReservation = async (id) => {
  if (!confirm("Toplantı rezervasyonunu iptal etmek istediğinize emin misiniz?")) return;
  try {
    await api.delete(`/reservations/${id}`);
    reservations.value = reservations.value.filter(r => r.id !== id);
    alert("Rezervasyon iptal edildi.");
  } catch (error) {
    alert("İptal işlemi başarısız.");
  }
};
</script>

<template>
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
          <th>Toplantı Odası</th>
          <th>Tarih</th>
          <th>İşlem</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="res in reservations" :key="res.id">
          <td>{{ res.room ? res.room.name : 'Bilinmiyor' }}</td>
          <td>{{ res.reservationDate }}</td>
          <td>
            <button @click="cancelReservation(res.id)" class="cancel-btn">İptal</button>
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
.container { max-width: 900px; margin: 40px auto; padding: 20px; }
h1 { text-align: center; color: #2c3e50; margin-bottom: 30px; }

.res-table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 4px 10px rgba(0,0,0,0.1); border-radius: 8px; overflow: hidden; }
.res-table th, .res-table td { padding: 15px; text-align: left; border-bottom: 1px solid #eee; }
.res-table th { background-color: #34495e; color: white; }
.res-table tr:hover { background-color: #f9f9f9; }

.cancel-btn { background-color: #e74c3c; color: white; border: none; padding: 8px 15px; border-radius: 4px; cursor: pointer; }
.cancel-btn:hover { background-color: #c0392b; }

.empty-state { text-align: center; padding: 50px; color: #777; background: white; border-radius: 8px; }
.go-book-btn { display: inline-block; margin-top: 15px; background: #2980b9; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; }
</style>