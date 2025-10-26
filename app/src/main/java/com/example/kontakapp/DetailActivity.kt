package com.example.kontakapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val txtNama = findViewById<TextView>(R.id.txtNama)
        val txtEmail = findViewById<TextView>(R.id.txtEmail)
        val txtTelepon = findViewById<TextView>(R.id.txtTelepon)
        val btnBukaWeb = findViewById<Button>(R.id.btnWebsite)
        val btnKembaliList = findViewById<Button>(R.id.btnactivity)

        val nama = intent.getStringExtra("nama")
        val email = intent.getStringExtra("email")
        val telepon = intent.getStringExtra("telepon")

        txtNama.text = "Nama: $nama"
        txtEmail.text = "Email: $email"
        txtTelepon.text = "Telepon: $telepon"

        // 🔗 Tombol buka web (contoh: buka email di browser)
        btnBukaWeb.setOnClickListener {
            val url = "https://www.google.com/search?q=$nama"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            startActivity(intent)
        }

        // 🔙 Tombol kembali ke ListActivity
        btnKembaliList.setOnClickListener {
            val intent = Intent(this, ListActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
