# 0267_NyetorBankSampah (Android App)

Aplikasi mobile **Nyetor Bank Sampah** berbasis **Kotlin & Jetpack Compose** yang terintegrasi dengan REST API Node.js/Express (deployed on Vercel).

## 1. Informasi Proyek
- **Mata Kuliah:** Pemrograman Aplikasi Mobile (PAM)
- **Developer:** Raihan Alfakhri Putra Ramadhan (0267)
- **Backend API:** `https://0267-nyetor-bank-sampah-pws.vercel.app/`
- **Arsitektur:** Clean Architecture (Data, Network, Repository, ViewModel, UI/Navigation)

## 2. Tech Stack
- Kotlin & Jetpack Compose (Material 3)
- Retrofit2 & Gson Converter
- OkHttp3 & Logging Interceptor
- Navigation Compose
- SharedPreferences (Token & Session Management)
- Coroutines & StateFlow

## 3. Fitur Utama
### Nasabah
- Registrasi & Login (JWT Auth)
- Dashboard ringkasan total poin & total berat setoran
- Pengajuan setoran sampah & pembatalan setoran `pending`
- Katalog hadiah & penukaran poin serta riwayat transaksi

### Admin
- Dashboard pengelolaan bank sampah
- CRUD kategori sampah & katalog hadiah
- Verifikasi setoran sampah (input berat aktual) / tolak setoran
- Persetujuan / penolakan penukaran poin nasabah

## Cara Menjalankan
1. Clone repository ini.
2. Buka folder project di **Android Studio**.
3. Tunggu proses *Gradle Sync* selesai.
4. Pastikan emulator atau perangkat Android terhubung ke internet (karena terhubung langsung ke API Vercel).
5. Klik **Run**.

## 4. Progress Mingguan (Pertemuan 9 – 16)

Berikut adalah linimasa pengembangan proyek **0267_NyetorBankSampah** berdasarkan riwayat git commit:

### 🗓️ Pertemuan 9 – Setup Project & Konfigurasi Dasar
- **Inisialisasi & Setup Lingkungan** ( `8793a8b`, `2ef1813`, `9245cd2` ): Initial commit project Kotlin & Jetpack Compose, penambahan izin jaringan (`INTERNET`) di `AndroidManifest.xml`, serta konfigurasi dependency Retrofit2, Gson, OkHttp, Navigation Compose, ViewModel, dan Material Icons Extended.
- **Tema & Konfigurasi URL** ( `b645156`, `e09edc7` ): Penerapan palet warna hijau bank sampah (Material 3) pada `Color.kt` & `Theme.kt` serta pembuatan `Constants.kt` dengan `BASE_URL` REST API Vercel.

### 🗓️ Pertemuan 10 – Layer Jaringan & Manajemen Token
- **Session & Auth Header** ( `f9765df`, `33f817d`, `281f39a` ): Implementasi `TokenManager` berbasis `SharedPreferences` untuk menyimpan sesi/token serta `AuthInterceptor` untuk otomatis menyisipkan header `Authorization: Bearer <token>`.
- **REST Client & State Wrapper** ( `ff0e5dc`, `409b20a`, `1a11ccb`, `c1a461b` ): Definisi seluruh endpoint di `ApiService.kt`, konfigurasi singleton `RetrofitClient`, dan pembuatan sealed class `Resource` (`Loading`, `Success`, `Error`).

### 🗓️ Pertemuan 11 – Pemodelan Data (DTO)
- **Model Auth, Kategori & Hadiah** ( `e55f63e`, `c140dd6`, `6572a78` ): Pembuatan data class `AuthModels.kt`, `CategoryModels.kt`, dan `RewardModels.kt` sesuai struktur respons backend.
- **Model Transaksi** ( `17309db`, `06b6480` ): Pembuatan data class `DepositModels.kt` (setoran sampah) dan `RedemptionModels.kt` (penukaran poin).

### 🗓️ Pertemuan 12 – Repository & State Management (ViewModel)
- **Layer Repository** ( `a037c9e`, `f2a5316` ): Implementasi `AuthRepository` dan `BankSampahRepository` untuk menghubungkan panggilan API ke logika bisnis.
- **Layer ViewModel** ( `2b7381f`, `6c98841`, `2757e14`, `ecc3be1` ): Pembuatan `AuthViewModel`, `CategoryRewardViewModel`, `DepositViewModel`, dan `RedemptionViewModel` menggunakan Coroutines & `StateFlow`.

### 🗓️ Pertemuan 13 – UI Autentikasi & Navigasi
- **Routing & Halaman Auth** ( `faa9aa0`, `19eba0d`, `7dc2595` ): Definisi route di `Screen.kt`, serta pembuatan antarmuka `LoginScreen` (validasi & loading state) dan `RegisterScreen` untuk pendaftaran nasabah baru.
- **NavHost Utama** ( `9f0090f` ): Implementasi `AppNavigation.kt` yang mengatur alur otomatis sesuai role (`nasabah` / `admin`) dan status login.

### 🗓️ Pertemuan 14 – Fitur Utama Nasabah
- **Dashboard Nasabah** ( `48ea866` ): Pembuatan `HomeNasabahScreen` yang menampilkan ringkasan total poin, total berat setoran, dan menu cepat.
- **Setoran & Tukar Poin** ( `0817f2e`, `bd640f8` ): Pembuatan `DepositScreen` (form pengajuan setoran, riwayat, & pembatalan status `pending`) serta `RewardScreen` (katalog hadiah & riwayat penukaran poin).

### 🗓️ Pertemuan 15 – Fitur Utama Admin
- **Dashboard & CRUD Master Data** ( `f544f62`, `9d4636e` ): Pembuatan `HomeAdminScreen` dan `ManageCategoryRewardScreen` (tab kelola kategori sampah & stok hadiah).
- **Verifikasi Transaksi** ( `9450a66` ): Pembuatan `VerifyTransactionScreen` untuk verifikasi berat aktual setoran, tolak setoran, serta approve/reject penukaran poin nasabah.

### 🗓️ Pertemuan 16 – Integrasi Akhir & Dokumentasi
- **Finalisasi Aplikasi & README**: Integrasi `AppNavigation` pada `MainActivity.kt` serta pelengkapan dokumentasi proyek dan linimasa progress di `README.md`.