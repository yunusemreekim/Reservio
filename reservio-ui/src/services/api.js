import axios from 'axios';

const apiClient = axios.create({
    baseURL: 'http://localhost:8080/rest/api',
    headers: {
        'Content-Type': "application/json",
        'Accept': 'application/json'
    }
});


apiClient.interceptors.request.use(config => {
    const userJson = localStorage.getItem('reservio_user');

    if (userJson) {
        try {
            const userData = JSON.parse(userJson);
            const token = userData.token;

            if (token) {
                config.headers.Authorization = `Bearer ${token}`;
            }
        } catch (e) {
            console.error("Token hatası:", e);
        }
    }
    return config;
});

export default apiClient;