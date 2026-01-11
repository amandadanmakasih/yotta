package com.example.yotta

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.fragment.app.Fragment

class MenuFragment : Fragment(R.layout.fragment_menu) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val lvMenu = view.findViewById<ListView>(R.id.lvMenuYotta)

        val daftarMenu = arrayOf(
            "Choco Belgian", "Thai Tea Original", "Brown Sugar Milk",
            "Mango Smoothies", "Es Kopi Susu Yotta", "Green Tea Latte",
            "Korean Strawberry", "Taro Delight", "Red Velvet", "Cookies & Cream"
        )

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, daftarMenu)
        lvMenu.adapter = adapter

        // PERBAIKAN: Pindah ke DetailMenuActivity saat list diklik
        lvMenu.setOnItemClickListener { _, _, position, _ ->
            val pilihan = daftarMenu[position]

            val intent = Intent(requireContext(), DetailMenuActivity::class.java)
            intent.putExtra("NAMA_MENU", pilihan)
            intent.putExtra("HARGA_MENU", "Rp 15.000") // Harga default untuk menu list
            startActivity(intent)
        }
    }
}