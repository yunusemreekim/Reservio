import axios from 'axios';

const apiClient = axios.create({
    baseURL: 'http://localhost:8080/rest/api', // Backend adresin
    headers: {
        'Content-Type': "application/json",
        'Accept': 'application/json'
    }
});

// EKLENEN KISIM: Her istekte token kontrolü yap
apiClient.interceptors.request.use(config => {
    const userJson = localStorage.getItem('reservio_user');

    if (userJson) {
        try {
            const userData = JSON.parse(userJson);
            // Backend'den "token" isminde geldiğini varsayıyoruz.
            // Eğer "accessToken" ise burayı userData.accessToken yap.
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