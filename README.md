# Aplikasi Android CRUD Mahasiswa

Aplikasi Android sederhana untuk mengelola data **Mahasiswa (CRUD)**  
dibangun menggunakan **Kotlin**, **XML Layout**, dan **Retrofit**  
dengan backend **REST API CodeIgniter 4**.

Project ini dibuat untuk keperluan **pembelajaran dan tugas perkuliahan**.

---

## 📱 Fitur Aplikasi
- Menampilkan daftar mahasiswa
- Menambah data mahasiswa
- Mengedit data mahasiswa
- Menghapus data mahasiswa
- Validasi input form
- Status mahasiswa (Aktif, Cuti, Lulus, Nonaktif)
- UI berbasis XML (Material Design)

> ⚠️ Aplikasi **tidak menggunakan upload foto**  
> ⚠️ Notifikasi menggunakan **Toast Android standar**

---

## 🧱 Arsitektur Aplikasi

Android App (Kotlin + Retrofit)
|
| HTTP REST API
|
Backend API (CodeIgniter 4)
|
| MySQL
|
Database mahasiswa


---

## 🗂️ Struktur Project Android

app/
├── build.gradle.kts
├── src/main/
├── AndroidManifest.xml
├── java/com/example/mahasiswaapp/
│   ├── MainActivity.kt
│   ├── FormMahasiswaActivity.kt
│   ├── model/
│   │   └── Mahasiswa.kt
│   ├── api/
│   │   ├── ApiInterface.kt
│   │   └── RetrofitClient.kt
│   └── adapter/
│       └── MahasiswaAdapter.kt
└── res/
├── layout/
│   ├── activity_main.xml
│   ├── activity_form.xml
│   └── item_mahasiswa.xml
└── drawable/
├── bg_status.xml
├── bg_image_preview.xml
├── bg_spinner.xml
└── ic_person.xml


---

## 🌐 Backend (CodeIgniter 4)

Backend API untuk aplikasi ini **berada di repository terpisah**:

🔗 **Repo Backend CodeIgniter 4**  
👉 https://github.com/ikhsansetiaji/TAMWSP-CI4.git

Di dalam repository backend tersebut sudah tersedia:
- Controller API Mahasiswa
- Routing REST API
- Model Mahasiswa
- File database **`db_mahasiswa.sql`**

---

## 🗄️ Struktur Database

File **`db_mahasiswa.sql`** tersedia di repository backend.
https://github.com/ikhsansetiaji/TAMWSP-CI4.git

Struktur tabel utama:

```sql
CREATE TABLE mahasiswa (
    id_mahasiswa INT(11) UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nim VARCHAR(20) NOT NULL UNIQUE,
    nama_lengkap VARCHAR(100) NOT NULL,
    jenis_kelamin ENUM('Laki-laki', 'Perempuan') NOT NULL,
    tempat_lahir VARCHAR(50),
    tanggal_lahir DATE,
    program_studi VARCHAR(50),
    fakultas VARCHAR(50),
    alamat TEXT,
    nomor_hp VARCHAR(20),
    email VARCHAR(50),
    angkatan YEAR,
    status_mahasiswa ENUM('Aktif', 'Cuti', 'Lulus', 'Nonaktif') DEFAULT 'Aktif',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```
🔗 Endpoint API

| Method | Endpoint                 | Keterangan       |
| ------ | ------------------------ | ---------------- |
| GET    | `/mahasiswa`             | Ambil semua data |
| GET    | `/mahasiswa/{id}`        | Ambil data by ID |
| POST   | `/mahasiswa`             | Tambah data      |
| POST   | `/mahasiswa/update/{id}` | Update data      |
| DELETE | `/mahasiswa/{id}`        | Hapus data       |

ℹ️ Update data menggunakan POST, bukan PUT
karena data dikirim sebagai application/x-www-form-urlencoded
dan mendukung method spoofing di CodeIgniter 4.

🔧 Konfigurasi Retrofit

1. Pastikan BASE_URL di Android disesuaikan dengan IP backend:

const val BASE_URL = "http://192.168.xxx.xxx:8080/"

▶️ Cara Menjalankan Aplikasi
1️⃣ Jalankan Backend
php -S 0.0.0.0:8080 -t public

2️⃣ Import Database

1. Import file db_mahasiswa.sql ke MySQL
2. Atur konfigurasi database di .env CodeIgniter

3️⃣ Jalankan Aplikasi Android

1. Android dan backend harus berada di jaringan yang sama
2. Jalankan melalui Android Studio

## 🖼️ Screenshot Aplikasi

<p align="center">
  <img src="screenshots/list_mahasiswa.jpg" width="250"/>
  <img src="screenshots/form_tambah.jpg" width="250"/>
  <img src="screenshots/form_edit.jpg" width="250"/>
</p>


🛠️ Teknologi yang Digunakan

Kotlin,
XML Layout,
Retrofit 2,
Gson Converter,
RecyclerView,
Material Design,
CodeIgniter 4,
MySQL

⚠️ Catatan

Tidak menggunakan upload foto
Update data menggunakan POST
Validasi NIM unik dilakukan di backend
Cocok untuk pembelajaran CRUD Android + REST API

👤 Author

**Ikhsan Setiaji**

Mahasiswa / Android Developer (Learning)

[Contact Me](mailto:ahmadikhsansetiaji@gmail.com)
