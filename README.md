# 🚗 Spring Boot Galerist Otomasyon Projesi

Bu proje, Spring Boot kullanılarak geliştirilmiş kapsamlı bir **Araç Galeri Yönetim Sistemi** REST API uygulamasıdır. Proje; güvenli kimlik doğrulama, dinamik döviz kuru hesaplaması ile satış işlemleri, araç ve müşteri yönetimi gibi işlevleri kapsamaktadır.

## 🛠 Kullanılan Teknolojiler

Projede güncel ve endüstri standardı teknolojiler kullanılmıştır:

* **Java 17** - Programlama Dili
* **Spring Boot 3.4.1** - Ana Framework
* **Spring Security & JWT** - Kimlik Doğrulama ve Yetkilendirme (Access & Refresh Token)
* **Spring Data JPA (Hibernate)** - Veritabanı İlişkilendirme (ORM)
* **PostgreSQL** - Veritabanı Yönetim Sistemi
* **Lombok** - Boilerplate kodları azaltmak için
* **Maven** - Bağımlılık Yönetimi
* **RestTemplate** - Dış Servis (Döviz API) Entegrasyonu

---

## 💻 Proje Özellikleri

Proje, katmanlı mimari (Controller -> Service -> Repository) yapısına uygun olarak geliştirilmiştir.

### 🔐 Güvenlik (Security)
* **JWT Entegrasyonu:** Kullanıcılar sisteme giriş yaptıklarında `AccessToken` ve `RefreshToken` üretilir.
* **Token Doğrulama:** Gelen istekler `JwtAuthenticationFilter` üzerinden geçerek yetkilendirilir.
* **Refresh Token Flow:** Access Token süresi dolduğunda, Refresh Token ile oturum yenilenebilir.

### 💰 Satış ve Finans Yönetimi
* **Döviz Kuru Entegrasyonu:** Araç satışı sırasında, eğer müşterinin hesap para birimi (Örn: USD) ile aracın para birimi (Örn: TL) farklıysa, sistem **CollectAPI** üzerinden anlık döviz kurunu çeker ve otomatik çeviri yaparak bakiye kontrolü yapar.
* **Bakiye Kontrolü:** Müşterinin bakiyesi aracı almaya yetiyorsa satış gerçekleşir, aksi halde hata fırlatılır.

### ⚙️ Temel Modüller
* **User Management:** Kayıt olma (Register) ve Giriş (Authenticate).
* **Car Management:** Araç ekleme, listeleme ve durum güncelleme (Satılabilir/Satıldı).
* **Gallerist & Customer:** Galerici ve Müşteri kayıt işlemleri, adres ve hesap bilgileriyle ilişkilendirme.
* **Exception Handling:** Tüm hatalar (Kullanıcı bulunamadı, Yetersiz bakiye vb.) `GlobalExceptionHandler` ile yakalanıp anlamlı JSON formatında istemciye dönülür.

---

## 🚀 Kurulum ve Çalıştırma

1.  Projeyi bilgisayarınıza klonlayın:
    ```bash
    git clone [https://github.com/mhmtemrednmz/Spring-Boot-Galerist-Projesi.git](https://github.com/mhmtemrednmz/Spring-Boot-Galerist-Projesi.git)
    ```
2.  **PostgreSQL** üzerinde `galerist` adında bir veritabanı oluşturun (Schema otomatik oluşacaktır).
3.  `src/main/resources/application.properties` dosyasındaki veritabanı bilgilerini kendinize göre düzenleyin:
    ```properties
    spring.datasource.url=jdbc:postgresql://localhost:5432/postgres?currentSchema=galerist
    spring.datasource.username=postgres
    spring.datasource.password=SizinSifreniz
    ```
4.  Projeyi IDE üzerinden veya terminalden çalıştırın:
    ```bash
    ./mvnw spring-boot:run
    ```

---

## 🔌 API Uç Noktaları (Endpoints)

Tüm istekler `rest/api/` öneki ile başlar.

| Metot | URL | Açıklama |
| --- | --- | --- |
| **Auth** | | |
| POST | `/register` | Yeni kullanıcı kaydı |
| POST | `/authenticate` | Giriş yap ve Token al |
| POST | `/refreshToken` | Token yenileme |
| **Car** | | |
| POST | `/rest/api/car/save` | Sisteme yeni araç ekler |
| **Gallerist** | | |
| POST | `/rest/api/gallerist/save` | Yeni galerici kaydeder |
| POST | `/rest/api/galleristcar/save` | Galericiye araç atar |
| **Customer** | | |
| POST | `/rest/api/customer/save` | Müşteri, Adres ve Hesap bilgilerini kaydeder |
| **Sales** | | |
| POST | `/rest/api/saledCar/buy` | **Satış İşlemi:** Bakiye ve kur kontrolü yaparak aracı satar |
| **Address/Account** | | |
| POST | `/rest/api/address/save` | Adres ekleme |
| POST | `/rest/api/account/save` | Banka hesabı ekleme |

---

## 📂 Veritabanı Modelleri

Projedeki temel entity ilişkileri şu şekildedir:

* **SaledCar:** `Gallerist`, `Car` ve `Customer` entity'leri ile ilişkilidir.
* **Customer / Gallerist:** Her birinin bir `Address` ve `Account` bilgisi vardır (OneToOne).
* **User / RefreshToken:** Kullanıcı ve token ilişkisi.

---

## 📞 İletişim

Herhangi bir sorunuz veya öneriniz olursa iletişime geçebilirsiniz.

* **Geliştirici:** Mehmet Emre Dönmez
* **GitHub:** [mhmtemrednmz](https://github.com/mhmtemrednmz)
