package com.example.kontakapp

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNama = findViewById<EditText>(R.id.edtNama)
        val edtEmail = findViewById<EditText>(R.id.edtEmail)
        val edtTelepon = findViewById<EditText>(R.id.edtTelepon)
        val btnKirim = findViewById<Button>(R.id.btnKirim)

        btnKirim.setOnClickListener {
            val nama = edtNama.text.toString().trim()
            val email = edtEmail.text.toString().trim()
            val telepon = edtTelepon.text.toString().trim()

            when {
                nama.isEmpty() || email.isEmpty() || telepon.isEmpty() -> {
                    Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_SHORT).show()
                }
                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    Toast.makeText(this, "Format email tidak valid!", Toast.LENGTH_SHORT).show()
                }
                else -> {
                    // Kirim data ke ListActivity, bukan DetailActivity
                    val intent = Intent(this, ListActivity::class.java)
                    intent.putExtra("nama", nama)
                    intent.putExtra("email", email)
                    intent.putExtra("telepon", telepon)
                    startActivity(intent)
                }
            }
        }
    }
}
