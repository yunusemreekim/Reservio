# 📅 Reservio - Akıllı Toplantı Salonu Rezervasyon Sistemi

Reservio, kurumsal ortamlar için geliştirilmiş, **çakışma engelleyici (conflict-free)** bir toplantı salonu rezervasyon yönetim sistemidir.

Kullanıcıların belirli tarih ve saat aralıklarında toplantı salonlarını rezerve etmelerini sağlarken, arka planda çalışan **Interval Tree (Aralık Ağacı)** algoritması sayesinde rezervasyon çakışmalarını milisaniyeler içinde tespit eder ve engeller.

![Project Banner](images/4.png)


## 🚀 Projenin Amacı

Geleneksel rezervasyon sistemlerinde yaşanan çift kayıt (double-booking) sorunlarını, veritabanı seviyesindeki karmaşık sorgular yerine, bellek içi (in-memory) özelleştirilmiş veri yapıları kullanarak performanslı bir şekilde çözmek.

## 🛠️ Teknoloji Yığını (Tech Stack)

### Backend (Sunucu Tarafı)
* **Java 17+** & **Spring Boot 3.x**: Restful API mimarisi.
* **Spring Security & Password Encoder**: Güvenli kimlik doğrulama ve şifreleme.
* **PostgreSQL**: İlişkisel veri tabanı yönetimi.
* **Maven**: Bağımlılık yönetimi.

### Frontend (İstemci Tarafı)
* **Vue.js 3**: Reaktif ve modern kullanıcı arayüzü.
* **Axios**: HTTP istekleri yönetimi.
* **CSS/SCSS**: Özelleştirilmiş stiller.

### Algoritmalar & Veri Yapıları
* **Interval Tree**: Zaman aralıklarının çakışmasını `O(log n)` karmaşıklığında tespit etmek için kullanıldı.
* **Min-Heap**: Yaklaşan rezervasyonların önceliklendirilmesi için kullanılacak.

## ✨ Temel Özellikler

- **🔐 Güvenli Giriş:** Kullanıcı şifreleri veritabanında `BCrypt` (Password Encoder) ile hashlenerek saklanır.
- **⚡ Akıllı Çakışma Kontrolü:** Bir kullanıcı rezervasyon yaparken, Interval Tree algoritması mevcut rezervasyonları tarar ve seçilen saat aralığının uygunluğunu anında denetler.
- **📊 Salon Yönetimi:** Farklı toplantı salonlarının uygunluk durumlarına göre rezervasyon yapılabilir.
- **🖥️ Modern Arayüz:** Vue.js ile geliştirilmiş, kullanıcı dostu ve hızlı arayüz.

## 🏗️ Mimari ve Algoritma Detayı

Bu projeyi diğerlerinden ayıran en önemli özellik, rezervasyon çakışmalarının kontrol edilme yöntemidir. Standart SQL sorguları (`WHERE start < end AND end > start`) yerine, rezervasyonlar bellekte bir **Interval Tree** yapısında tutulur.

Bu sayede:
1. Sisteme binlerce rezervasyon girilse bile çakışma kontrolü çok hızlı yapılır.
2. Veritabanı üzerindeki yük azaltılır.

## 💻 Kurulum ve Çalıştırma

Projeyi yerel makinenizde çalıştırmak için aşağıdaki adımları izleyin.

### Gereksinimler
- Java JDK 17+
- Node.js & npm
- PostgreSQL

### 1. Projeyi Klonlayın
```bash
git clone [https://github.com/KULLANICI_ADIN/reservio.git](https://github.com/KULLANICI_ADIN/reservio.git)
cd reservio
```

### 2. Veritabanı Ayarları
PostgreSQL üzerinde `reservio_db` adında bir veritabanı oluşturun. Ardından `src/main/resources/application.properties` dosyasını açarak kendi veritabanı kullanıcı adı ve şifrenizi güncelleyin.

### 3. Backend'i Ayağa Kaldırın
Projenin ana dizininde (`reservio` klasörünün içinde) terminali açın ve şu komutu çalıştırın:

```bash
mvnw spring-boot:run
```

### 4. Frontend'i Başlatın

Yeni bir terminal penceresi açın ve reservio-ui klasörüne giderek gerekli paketleri yükleyip
uygulamayı başlatın: 
```bash
cd reservio-ui
npm install
npm run dev
```
Uygulama başarıyla derlendikten sonra tarayıcınızdan http://localhost:5173 adresine giderek görüntüleyebilirsiniz.
