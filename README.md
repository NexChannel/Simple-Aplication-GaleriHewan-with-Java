# Simple Application – Galeri Hewan

\<p align="center">
&#x20; \<strong>Aplikasi Galeri Hewan Berbasis Android Menggunakan Java\</strong>
\</p>

\<p align="center">
&#x20; Aplikasi Android sederhana untuk menampilkan koleksi berbagai jenis hewan dengan tampilan daftar interaktif dan halaman detail informasi.
\</p>

\<p align="center">
&#x20; ![Platform]\([https://img.shields.io/badge/Platform-Android-green?logo=android](https://img.shields.io/badge/Platform-Android-green?logo=android))
&#x20; ![Language]\([https://img.shields.io/badge/Language-Java-orange?logo=openjdk](https://img.shields.io/badge/Language-Java-orange?logo=openjdk))
&#x20; ![IDE]\([https://img.shields.io/badge/IDE-Android%20Studio-blue?logo=androidstudio](https://img.shields.io/badge/IDE-Android%20Studio-blue?logo=androidstudio))
&#x20; ![Build]\([https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle](https://img.shields.io/badge/Build-Gradle-02303A?logo=gradle))
\</p>

---

## Tentang Proyek

**Simple Application – Galeri Hewan** merupakan aplikasi berbasis Android yang dikembangkan menggunakan bahasa pemrograman Java dan Android Studio.

Aplikasi ini dirancang untuk menampilkan berbagai koleksi hewan dalam bentuk daftar yang dilengkapi dengan gambar dan informasi singkat. Pengguna dapat memilih salah satu hewan untuk melihat informasi lebih detail melalui halaman detail.

Proyek ini dibuat sebagai implementasi pembelajaran pengembangan aplikasi Android, khususnya penggunaan RecyclerView, Adapter, Model, Intent, dan Activity.

## Fitur Utama

- **Daftar Koleksi Hewan** — Menampilkan berbagai jenis hewan dalam bentuk daftar.
- **Gambar Hewan** — Setiap hewan dilengkapi gambar sebagai identitas visual.
- **RecyclerView** — Menggunakan RecyclerView untuk menampilkan daftar secara efisien.
- **Detail Hewan** — Menampilkan informasi lebih lanjut ketika pengguna memilih salah satu hewan.
- **Navigasi Antarhalaman** — Menggunakan Intent untuk berpindah dari halaman utama ke halaman detail.
- **Antarmuka Sederhana** — Tampilan dirancang agar mudah digunakan dan dipahami.

## Koleksi Hewan

Aplikasi ini menyediakan beberapa koleksi hewan, di antaranya:

| No. | Nama Hewan |
| --- | ---------- |
| 1   | Anjing     |
| 2   | Gajah      |
| 3   | Kanguru    |
| 4   | Kelinci    |
| 5   | Kucing     |
| 6   | Kupu-kupu  |
| 7   | Panda      |
| 8   | Sapi       |
| 9   | Singa      |
| 10  | Zebra      |

## Teknologi yang Digunakan

| Teknologi      | Keterangan                                      |
| -------------- | ----------------------------------------------- |
| Java           | Bahasa pemrograman utama                        |
| Android Studio | IDE pengembangan aplikasi                       |
| Android SDK    | Platform pengembangan Android                   |
| RecyclerView   | Komponen untuk menampilkan daftar hewan         |
| Adapter        | Menghubungkan data dengan tampilan RecyclerView |
| XML            | Membuat layout antarmuka aplikasi               |
| Intent         | Navigasi antar Activity                         |
| Gradle         | Sistem build dan manajemen dependensi           |

## Struktur Proyek

```text
GaleriHewan/
│
├── app/
│   ├── src/
│   │   ├── androidTest/
│   │   │
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/example/galerihewan/
│   │   │   │       ├── MainActivity.java
│   │   │   │       │
│   │   │   │       ├── adapter/
│   │   │   │       │   └── ListAnimalAdapter.java
│   │   │   │       │
│   │   │   │       ├── form/
│   │   │   │       │   └── DetailAnimalActivity.java
│   │   │   │       │
│   │   │   │       └── model/
│   │   │   │           └── Animal.java
│   │   │   │
│   │   │   ├── res/
│   │   │   │   ├── drawable/
│   │   │   │   ├── layout/
│   │   │   │   ├── mipmap/
│   │   │   │   ├── values/
│   │   │   │   └── xml/
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   └── test/
│   │
│   ├── build.gradle.kts
│   └── proguard-rules.pro
│
├── gradle/
│   ├── wrapper/
│   └── libs.versions.toml
│
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

## Persyaratan Sistem

Sebelum menjalankan proyek, pastikan perangkat pengembangan telah memiliki:

- Android Studio.
- Java Development Kit (JDK) yang kompatibel dengan Gradle proyek.
- Android SDK.
- Gradle Wrapper yang tersedia di dalam repository.
- Emulator Android atau perangkat Android fisik untuk menjalankan aplikasi.

## Cara Instalasi dan Menjalankan Proyek

### 1. Clone Repository

Buka terminal atau PowerShell, kemudian jalankan:

```bash
git clone https://github.com/NexChannel/Simple-Aplication-GaleriHewan-with-Java.git
```

### 2. Masuk ke Direktori Proyek

```bash
cd Simple-Aplication-GaleriHewan-with-Java
```

### 3. Buka di Android Studio

1. Jalankan Android Studio.
2. Pilih **Open**.
3. Pilih folder `Simple-Aplication-GaleriHewan-with-Java`.
4. Tunggu proses Gradle Sync hingga selesai.

### 4. Jalankan Aplikasi

1. Pilih emulator Android atau hubungkan perangkat Android.
2. Pastikan USB Debugging telah diaktifkan jika menggunakan perangkat fisik.
3. Klik tombol **Run ▶** di Android Studio.
4. Tunggu proses build dan instalasi aplikasi selesai.

## Konsep Pengembangan

Beberapa konsep pemrograman Android yang diterapkan dalam proyek ini:

**1. Activity**

Digunakan untuk mengelola halaman utama dan halaman detail hewan.

**2. RecyclerView**

Digunakan untuk menampilkan kumpulan data hewan dalam bentuk daftar yang dapat di-scroll.

**3. Adapter**

Berfungsi menghubungkan data hewan dengan komponen tampilan pada RecyclerView.

**4. Model**

Class `Animal.java` digunakan untuk merepresentasikan struktur data hewan.

**5. Intent**

Digunakan untuk mengirimkan informasi dan melakukan navigasi dari halaman utama menuju halaman detail.

## Tujuan Pengembangan

Proyek ini dikembangkan dengan beberapa tujuan:

- Memahami dasar pengembangan aplikasi Android menggunakan Java.
- Memahami implementasi RecyclerView dan Adapter.
- Mempelajari pengelolaan data menggunakan Model.
- Memahami navigasi antar Activity menggunakan Intent.
- Meningkatkan kemampuan dalam membangun antarmuka aplikasi Android menggunakan XML.

## Pengembangan Selanjutnya

Beberapa fitur yang berpotensi ditambahkan pada versi berikutnya:

- Fitur pencarian nama hewan.
- Kategori hewan berdasarkan jenisnya.
- Informasi habitat dan karakteristik hewan.
- Fitur favorit untuk menyimpan hewan pilihan.
- Desain antarmuka yang lebih modern dan responsif.

## Developer

**NexChannel**

GitHub: [@NexChannel](https://github.com/NexChannel)

Repository: [Simple-Aplication-GaleriHewan-with-Java](https://github.com/NexChannel/Simple-Aplication-GaleriHewan-with-Java)

## Lisensi

Proyek ini belum menetapkan lisensi open-source secara resmi.

Hak cipta atas kode program dan materi proyek tetap berada pada pemilik atau kontributor masing-masing. Penggunaan, penyalinan, modifikasi, dan distribusi ulang harus memperoleh izin dari pemilik hak cipta, kecuali dinyatakan lain.

---

\<p align="center">   \<strong>Developed with ❤️ by NexChannel\</strong>   \<br>   \<sub>Learning, Building, and Creating Android Applications.\</sub> \</p>
