# Tugas Besar Pemrograman Mobile - Yotta Lite

### Identitas
5I RPL 1
AMANDA SRI REJEKI DANMAKASIH(2304411622)
NUR FADILLAH (2304411650)

### Tema Aplikasi
* **Tema:** Aplikasi Pemesanan Minuman (Yotta)
* **Aplikasi Rujukan:** Yotta (https://play.google.com/store/apps/details?id=com.yotta.app)

### Fitur Utama (Checklist)
* [x] Autentikasi (Login Email & Google Sign-In)
* [x] Create Data (Tambah Pesanan)
* [x] Read Data (Daftar Riwayat Pesanan)
* [x] Update Data (Ubah Status Pesanan via Click)
* [x] Delete Data (Hapus Pesanan via Long Click)
* [x] Firebase Realtime Database Integration
* [x] Notification Manager (Notifikasi saat pesan)

### Screenshot Aplikasi
(Masukkan 6 gambar yang sudah kamu capture ke folder 'screenshot' di GitHub)
1. Login: (![login](https://github.com/user-attachments/assets/b04e1001-099f-45f4-a29e-1e799e31b7f7)
2. List Pesanan: ![list](https://github.com/user-attachments/assets/0a6fb328-b3e6-4f3a-829c-b2d97a342da7)
3. Add Data: ![tambah](https://github.com/user-attachments/assets/b062f7dd-f1ff-48c9-a840-356ffb005feb)
4. Edit/Update: ![edit](https://github.com/user-attachments/assets/e9fb8b55-fa4a-4d72-8785-52b9818ac296)
5. Detail Menu: ![detail2](https://github.com/user-attachments/assets/f474a092-a157-4d58-873f-24f11f419ee1)
6. Notifikasi: ![notifikasi](https://github.com/user-attachments/assets/3fc33e95-7ea1-418c-813d-22796bca6b22)

### Cara Menjalankan Aplikasi
1. Tahap Persiapan (Koneksi)
Pastikan Internet Aktif: Karena aplikasi menggunakan Firebase Realtime Database, HP harus terhubung ke Wi-Fi atau Data Seluler.
Buka Aplikasi: Klik ikon logo Yotta yang sudah kamu buat di layar utama HP.
2. Tahap Login (Autentikasi)
Ada dua cara untuk masuk ke aplikasi yang telah kamu sediakan:
Login Email & Password: Daftarkan akun email dan password apabila belum terdaftar. Masukkan email dan password yang sudah kamu daftarkan (Register). Klik tombol Login.
Login Google (Fitur Unggulan): 1. Klik tombol Login with Google. 2. Pilih salah satu akun Gmail yang ada di HP kamu. 3. Jika berhasil, aplikasi akan langsung berpindah ke halaman Home.
3. Tahap Pemesanan (Create & Notification)
Pada halaman utama, pilih menu minuman (misal: Choco Belgian).
Kamu akan diarahkan ke halaman Detail Menu.
Klik tombol Pesan Sekarang.
Kamu akan otomatis berpindah ke tab Pesanan (Fragment Pesanan).
Isi Nama Minuman dan Jumlah.
Klik tombol Simpan.
Lihat Notifikasi: Sesaat setelah klik simpan, tarik bar status HP kamu dari atas ke bawah. Akan muncul notifikasi bertuliskan: "Pesanan Berhasil! Menu [Nama] telah ditambahkan."
4. Mengelola Riwayat (Read, Update, Delete)
Di bagian bawah halaman Pesanan, terdapat daftar riwayat yang diambil secara realtime dari Firebase:
Read (Melihat): Daftar pesanan yang baru saja kamu buat akan langsung muncul paling bawah.
Update (Ubah Status): Klik satu kali pada salah satu item pesanan. Status yang tadinya "Diproses" akan berubah menjadi "Selesai".
Delete (Hapus): Klik dan tahan lama (Long Click) pada salah satu item pesanan. Data tersebut akan hilang dari daftar dan juga terhapus otomatis di Firebase Console.
5. Tahap Logout (Keluar)
Cari tombol Logout (biasanya kamu letakkan di bagian Profile atau di pojok halaman Home).
Klik tombol tersebut.
Aplikasi akan menghapus sesi login dan mengarahkan kamu kembali ke halaman Login. Pengguna tidak bisa masuk lagi ke Home tanpa melakukan login ulang.
