package com.example.yotta

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.core.app.NotificationCompat
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.*

class PesananFragment : Fragment(R.layout.fragment_pesanan) {

    private lateinit var database: DatabaseReference
    private lateinit var pesananList: ArrayList<Pesanan>
    private lateinit var adapter: PesananAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        database = FirebaseDatabase.getInstance().getReference("Pesanan")

        // Inisialisasi UI
        val etNama = view.findViewById<EditText>(R.id.etNamaPesanan)
        val etJumlah = view.findViewById<EditText>(R.id.etJumlah)
        val btnSimpan = view.findViewById<Button>(R.id.btnSimpan)

        // Ganti ListView ke RecyclerView
        val rvPesanan = view.findViewById<RecyclerView>(R.id.rvPesanan)
        rvPesanan.layoutManager = LinearLayoutManager(requireContext())

        pesananList = ArrayList()
        adapter = PesananAdapter(pesananList)
        rvPesanan.adapter = adapter

        // 2. CREATE: Simpan Data
        btnSimpan.setOnClickListener {
            val nama = etNama.text.toString()
            val jumlah = etJumlah.text.toString()

            if (nama.isNotEmpty() && jumlah.isNotEmpty()) {
                val pesananId = database.push().key ?: ""
                // Gunakan Model Pesanan agar terbaca oleh Adapter
                val data = Pesanan(pesananId, nama, "Rp 15.000", "Diproses", jumlah)

                database.child(pesananId).setValue(data).addOnSuccessListener {
                    etNama.text.clear()
                    etJumlah.text.clear()
                    tampilkanNotifikasi(nama)
                    Toast.makeText(context, "Berhasil dipesan!", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 3. READ: Ambil Data Realtime
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                pesananList.clear()
                for (dataItem in snapshot.children) {
                    val pesanan = dataItem.getValue(Pesanan::class.java)
                    if (pesanan != null) pesananList.add(pesanan)
                }
                adapter.notifyDataSetChanged()
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    private fun tampilkanNotifikasi(namaMenu: String) {
        val channelId = "yotta_notif"
        val notificationManager = requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(channelId, "Pesanan Yotta", NotificationManager.IMPORTANCE_DEFAULT)
            notificationManager.createNotificationChannel(channel)
        }

        val builder = NotificationCompat.Builder(requireContext(), channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Pesanan Berhasil!")
            .setContentText("Menu $namaMenu telah ditambahkan.")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        notificationManager.notify(1, builder.build())
    }
}