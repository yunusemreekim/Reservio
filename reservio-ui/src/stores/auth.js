import { defineStore } from 'pinia';
import { ref } from 'vue';

export const useAuthStore = defineStore('auth', () => {
    const user = ref(JSON.parse(localStorage.getItem('reservio_user')) || null);

    function login(userData) {
        user.value = userData;
        localStorage.setItem('reservio_user', JSON.stringify(userData));
    }

    function logout() {
        user.value = null;
        localStorage.removeItem('reservio_user');
    }

    return { user, login, logout };
});