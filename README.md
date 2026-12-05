# UBIG Order App (Jetpack Compose)

Aplikasi mobile pemesanan produk berbasis Kotlin & Jetpack Compose dilengkapi layar utama, alur checkout, dan halaman riwayat pesanan.

## Fitur Utama
- **Home Screen Katalog:** Menampilkan daftar item yang dapat dipesan pengguna.
- **Alur Checkout:** Halaman CheckoutActivity untuk meninjau dan mengonfirmasi pesanan.
- **Riwayat Pesanan:** Melihat catatan transaksi sebelumnya pada OrderHistoryActivity.

## Tech Stack
- **Bahasa & Framework:** Kotlin, Jetpack Compose (Material 3)
- **Database / Backend:** Local UI State
- **Autentikasi & Tools:** AndroidX Activity Compose, Material 3 Theme

## Struktur Projek
```text
formUbig/
├── app/src/main/java/com/example/formubig/
│   ├── MainActivity.kt
│   ├── MainActivityHomeScreen.kt
│   ├── CheckoutActivity.kt
│   ├── OrderHistoryActivity.kt
│   └── ui/theme/               # Color, Theme, Type
└── build.gradle.kts
```

## Cara Menjalankan / Build
1. Buka folder projek menggunakan **Android Studio**.
2. Tunggu hingga proses **Gradle Sync** selesai mengunduh seluruh dependensi.
3. Pilih emulator Android atau perangkat fisik (USB Debugging aktif), lalu klik **Run (`Shift + F10`)** atau jalankan:
   ```bash
   ./gradlew assembleDebug
   ```
