package com.example.yotta

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.FirebaseDatabase

class PesananAdapter(private val pesananList: ArrayList<Pesanan>) :
    RecyclerView.Adapter<PesananAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val itemView = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_pesanan, parent, false)
        return ViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val currentItem = pesananList[position]

        // Menampilkan data ke UI
        holder.tvNama.text = currentItem.nama
        holder.tvHarga.text = currentItem.harga
        holder.tvStatus.text = currentItem.status

        // --- 1. FITUR UPDATE (Klik Biasa untuk ubah status) ---
        holder.itemView.setOnClickListener {
            val dbRef = FirebaseDatabase.getInstance().getReference("Pesanan")

            // Pastikan ID tidak null sebelum update
            currentItem.id?.let { id ->
                val statusBaru = if (currentItem.status == "Diproses") "Selesai" else "Diproses"

                dbRef.child(id).child("status").setValue(statusBaru)
                    .addOnSuccessListener {
                        Toast.makeText(holder.itemView.context, "Status diperbarui: $statusBaru", Toast.LENGTH_SHORT).show()
                    }
            }
        }

        // --- 2. FITUR DELETE (Klik Lama untuk hapus pesanan) ---
        holder.itemView.setOnLongClickListener {
            val dbRef = FirebaseDatabase.getInstance().getReference("Pesanan")

            currentItem.id?.let { id ->
                dbRef.child(id).removeValue()
                    .addOnSuccessListener {
                        Toast.makeText(holder.itemView.context, "Pesanan berhasil dihapus", Toast.LENGTH_SHORT).show()
                    }
            }
            true // Mengembalikan true agar sistem tahu klik lama sudah ditangani
        }
    }

    override fun getItemCount(): Int {
        return pesananList.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNamaPesanan)
        val tvHarga: TextView = itemView.findViewById(R.id.tvHargaPesanan)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }
}