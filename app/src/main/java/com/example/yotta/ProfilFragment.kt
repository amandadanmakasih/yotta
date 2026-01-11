package com.example.yotta

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth

class ProfilFragment : Fragment(R.layout.fragment_profil) {

    private lateinit var mAuth: FirebaseAuth

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mAuth = FirebaseAuth.getInstance()

        val tvEmail = view.findViewById<TextView>(R.id.tvUserEmail)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        // 1. Ambil data user yang sedang login
        val currentUser = mAuth.currentUser
        if (currentUser != null) {
            tvEmail.text = currentUser.email
        }

        // 2. Logika Logout
        btnLogout.setOnClickListener {
            mAuth.signOut() // Keluar dari Firebase

            Toast.makeText(requireContext(), "Berhasil Logout", Toast.LENGTH_SHORT).show()

            // Kembali ke halaman Login
            val intent = Intent(requireContext(), LoginActivity::class.java)
            // Hapus semua history activity sebelumnya agar user tidak bisa 'back' ke profile
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}