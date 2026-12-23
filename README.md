<h1 align="center"> Galeri Hewan</h1>

<p align="center">
  <strong>Aplikasi Galeri Hewan Berbasis Android Menggunakan Java</strong>
</p>

<p align="center">
  Aplikasi Android sederhana untuk menampilkan koleksi berbagai jenis hewan<br>
  dengan daftar interaktif dan halaman detail informasi.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white" alt="Platform Android">
  <img src="https://img.shields.io/badge/Language-Java-ED8B00?logo=openjdk&logoColor=white" alt="Language Java">
  <img src="https://img.shields.io/badge/IDE-Android%20Studio-4285F4?logo=androidstudio&logoColor=white" alt="IDE Android Studio">
  <img src="https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle&logoColor=white" alt="Build Gradle">
</p>

<p align="center">
  <a href="#-tentang-proyek">Tentang</a> •
  <a href="#-fitur-utama">Fitur</a> •
  <a href="#-teknologi">Teknologi</a> •
  <a href="#-struktur-proyek">Struktur</a> •
  <a href="#-cara-menjalankan">Cara Menjalankan</a> •
  <a href="#-kontributor">Kontributor</a>
</p>

---

## Tentang Proyek

**Galeri Hewan** adalah aplikasi Android yang dikembangkan dengan bahasa Java di Android Studio. Aplikasi ini menampilkan koleksi hewan dalam bentuk daftar berisi gambar dan informasi singkat. Pengguna dapat memilih salah satu hewan untuk melihat informasi lengkapnya di halaman detail.

Proyek ini dibuat sebagai implementasi pembelajaran pengembangan aplikasi Android, khususnya **RecyclerView**, **Adapter**, **Model**, **Intent**, dan **Activity**.

## Fitur Utama

- **Daftar koleksi hewan** dengan RecyclerView yang efisien
- **Gambar hewan** sebagai identitas visual setiap item
- **Halaman detail** berisi informasi lebih lanjut
- **Navigasi antarhalaman** menggunakan Intent
- **Antarmuka sederhana** yang mudah digunakan

## Koleksi Hewan

| 🐶 Anjing | 🐘 Gajah | 🦘 Kanguru | 🐰 Kelinci | 🐱 Kucing |
| :---: | :---: | :---: | :---: | :---: |
| 🦋 **Kupu-kupu** | 🐼 **Panda** | 🐮 **Sapi** | 🦁 **Singa** | 🦓 **Zebra** |

## Teknologi

| Teknologi | Keterangan |
| --- | --- |
| **Java** | Bahasa pemrograman utama |
| **Android Studio** | IDE pengembangan aplikasi |
| **Android SDK** | Platform pengembangan Android |
| **XML** | Layout antarmuka aplikasi |
| **RecyclerView** | Menampilkan daftar hewan |
| **Adapter** | Menghubungkan data dengan RecyclerView |
| **Intent** | Navigasi antar-Activity |
| **Gradle** | Sistem build dan manajemen dependensi |

## Struktur Proyek

<details>
<summary><strong>Klik untuk melihat struktur folder</strong></summary>

```text
Simple-Aplication-GaleriHewan-with-Java/
├── app/
│   ├── src/
│   │   ├── androidTest/
│   │   ├── main/
│   │   │   ├── java/com/example/galerihewan/
│   │   │   │   ├── MainActivity.java
│   │   │   │   ├── adapter/
│   │   │   │   │   └── ListAnimalAdapter.java
│   │   │   │   ├── form/
│   │   │   │   │   └── DetailAnimalActivity.java
│   │   │   │   └── model/
│   │   │   │       └── Animal.java
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── layout/
│   │   │   │   ├── mipmap/
│   │   │   │   ├── values/
│   │   │   │   └── xml/
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   ├── build.gradle.kts
│   └── proguard-rules.pro
├── gradle/
│   ├── wrapper/
│   └── libs.versions.toml
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

</details>

## Cara Menjalankan

### Persyaratan

- Android Studio
- JDK yang kompatibel dengan versi Gradle proyek
- Android SDK
- Emulator atau perangkat Android fisik

### Langkah-langkah

1. **Clone repository**

   ```bash
   git clone https://github.com/NexChannel/Simple-Aplication-GaleriHewan-with-Java.git
   cd Simple-Aplication-GaleriHewan-with-Java
   ```

2. **Buka di Android Studio:** pilih **Open**, lalu pilih folder proyek.

3. **Tunggu Gradle Sync** hingga selesai.

4. **Jalankan aplikasi:** pilih emulator atau perangkat (aktifkan USB Debugging untuk perangkat fisik), lalu klik **Run ▶**.

## Konsep yang Diterapkan

| Konsep | Penerapan |
| --- | --- |
| **Activity** | Mengelola halaman utama dan halaman detail |
| **RecyclerView** | Menampilkan data hewan dalam daftar yang dapat di-scroll |
| **Adapter** | Menghubungkan data hewan dengan tampilan RecyclerView |
| **Model** | `Animal.java` merepresentasikan struktur data hewan |
| **Intent** | Mengirim data dan berpindah ke halaman detail |

## Tujuan Pengembangan

- Memahami dasar pengembangan aplikasi Android dengan Java
- Memahami implementasi RecyclerView dan Adapter
- Mempelajari pengelolaan data menggunakan Model
- Memahami navigasi antar-Activity menggunakan Intent
- Meningkatkan kemampuan membangun antarmuka dengan XML

## 🗺 Rencana Pengembangan

- [ ] Pencarian nama hewan
- [ ] Kategori hewan berdasarkan jenis
- [ ] Informasi habitat dan karakteristik
- [ ] Fitur favorit
- [ ] Desain antarmuka yang lebih modern dan responsif

## Kontributor
**Developer:** [@NexChannel](https://github.com/NexChannel)

**Co-authored-by:** [@BluehorizonSky](https://github.com/BluehorizonSky)
---

<p align="center">
   Beri bintang pada <a href="https://github.com/NexChannel/Simple-Aplication-GaleriHewan-with-Java">repository ini</a> jika bermanfaat!
</p>

## Lisensi

Proyek ini belum menetapkan lisensi open-source secara resmi.

Hak cipta atas kode program dan materi proyek tetap berada pada pemilik atau kontributor masing-masing. Penggunaan, penyalinan, modifikasi, dan distribusi ulang harus memperoleh izin dari pemilik hak cipta, kecuali dinyatakan lain.

---

<p align="center">
  <strong>CLIENT-SERVER</strong> <br>
  <em>Structured Communication. Modular Development. Scalable Architecture.</em> <br><br>
  Developed by <strong>NexChannel</strong>
</p>
