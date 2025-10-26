package com.example.kontakapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Data default
        val dataList = mutableListOf(
            "Nama: Andi\nEmail: andi@gmail.com\nTelepon: 081234567890",
            "Nama: Budi\nEmail: budi@gmail.com\nTelepon: 081212121212",
            "Nama: Citra\nEmail: citra@gmail.com\nTelepon: 081333444555"
        )

        // Ambil data baru dari Intent (jika ada)
        val namaBaru = intent.getStringExtra("nama")
        val emailBaru = intent.getStringExtra("email")
        val teleponBaru = intent.getStringExtra("telepon")

        if (!namaBaru.isNullOrEmpty()) {
            dataList.add("Nama: $namaBaru\nEmail: $emailBaru\nTelepon: $teleponBaru")
        }

        // Adapter + klik listener
        recyclerView.adapter = ItemAdapter(dataList) { item ->
            // Parsing data (dari format teks)
            val lines = item.split("\n")
            val nama = lines.getOrNull(0)?.substringAfter("Nama: ") ?: ""
            val email = lines.getOrNull(1)?.substringAfter("Email: ") ?: ""
            val telepon = lines.getOrNull(2)?.substringAfter("Telepon: ") ?: ""

            // Pindah ke DetailActivity
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("nama", nama)
            intent.putExtra("email", email)
            intent.putExtra("telepon", telepon)
            startActivity(intent)
        }
    }
}
