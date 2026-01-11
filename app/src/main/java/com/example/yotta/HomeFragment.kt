package com.example.yotta

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.google.firebase.auth.FirebaseAuth

class HomeFragment : Fragment(R.layout.fragment_home) {

    private lateinit var auth: FirebaseAuth

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        val tvWelcome = view.findViewById<TextView>(R.id.tvWelcome)
        val cardChoco = view.findViewById<CardView>(R.id.menuChoco)

        cardChoco.setOnClickListener {
            // Intent sekarang akan mengarah ke DetailMenuActivity yang asli
            val intent = Intent(requireContext(), DetailMenuActivity::class.java)
            intent.putExtra("NAMA_MENU", "Choco Belgian")
            intent.putExtra("HARGA_MENU", "Rp 25.000")
            startActivity(intent)
        }

        val user = auth.currentUser
        if (user != null) {
            tvWelcome.text = "Hai, ${user.displayName ?: user.email}"
        }
    }
    // JANGAN ADA 'annotation class DetailMenuActivity' DI SINI!
}