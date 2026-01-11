package com.example.yotta

import android.annotation.SuppressLint
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import com.google.firebase.database.FirebaseDatabase

class DetailMenuActivity : AppCompatActivity() {

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_menu)

        // 1. Inisialisasi View dari XML (Pastikan ID sesuai dengan XML kamu)
        val tvNama = findViewById<TextView>(R.id.tvDetailNama)
        val tvHarga = findViewById<TextView>(R.id.tvDetailHarga)
        val etJumlah = findViewById<EditText>(R.id.etJumlahPesanan)
        val btnBack = findViewById<ImageView>(R.id.btnBack)
        val btnPesan = findViewById<Button>(R.id.btnPesanSekarang)

        // 2. Ambil data yang dikirim dari HomeFragment / MenuFragment
        val namaMenu = intent.getStringExtra("NAMA_MENU") ?: "Menu Tidak Diketahui"
        val hargaMenu = intent.getStringExtra("HARGA_MENU") ?: "Rp 0"

        // 3. Tampilkan data ke TextView
        tvNama.text = namaMenu
        tvHarga.text = hargaMenu

        // 4. Tombol Kembali
        btnBack.setOnClickListener { finish() }

        // 5. Tombol Pesan Sekarang
        btnPesan.setOnClickListener {
            val jumlah = etJumlah.text.toString()

            if (jumlah.isEmpty()) {
                etJumlah.error = "Masukkan jumlah pesanan"
                return@setOnClickListener
            }

            // A. Simpan ke Firebase Realtime Database
            val database = FirebaseDatabase.getInstance().getReference("Pesanan")
            val pesananId = database.push().key ?: return@setOnClickListener

            // Menggunakan data class Pesanan agar sinkron dengan Adapter
            val dataPesanan = Pesanan(
                id = pesananId,
                nama = namaMenu,
                harga = hargaMenu,
                status = "Diproses",
                jumlah = jumlah
            )

            database.child(pesananId).setValue(dataPesanan).addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    // B. Munculkan Notifikasi Status Bar
                    tampilkanNotifikasi(namaMenu, jumlah)

                    // C. Munculkan Toast & Tutup Halaman
                    Toast.makeText(this, "Pesanan Berhasil Dibuat!", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this, "Gagal: ${task.exception?.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun tampilkanNotifikasi(nama: String, qty: String) {
        val channelId = "yotta_notif_channel"
        val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Buat Channel untuk Android 8.0+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "Notifikasi Pesanan",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_launcher_foreground) // Pastikan ikon ini ada di drawable
            .setContentTitle("Pesanan Yotta Berhasil!")
            .setContentText("Kamu memesan $nama sebanyak $qty cup.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)

        notificationManager.notify(101, builder.build())
    }
}