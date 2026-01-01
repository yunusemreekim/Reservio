import './assets/main.css'

import { createApp } from 'vue'
import { createPinia } from 'pinia'
import App from './App.vue'
import router from './router'

const app = createApp(App)

app.use(createPinia()) // Pinia'yı tanıt
app.use(router)        // Router'ı tanıt

app.mount('#app')
