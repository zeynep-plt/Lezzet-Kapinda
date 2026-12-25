package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val sharedPreferences = getSharedPreferences(
            "KullaniciBilgileri",
            MODE_PRIVATE
        )

        val kullaniciAdi = sharedPreferences.getString("ad", "Kullanıcı")
        val email = sharedPreferences.getString("email", "E-posta bilgisi yok")

        findViewById<TextView>(R.id.txtProfileName).text = kullaniciAdi
        findViewById<TextView>(R.id.txtProfileEmail).text = email

        findViewById<TextView>(R.id.btnMyOrders).setOnClickListener {
            Toast.makeText(this, "Siparişlerim ekranı hazırlanıyor.", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnMyAddresses).setOnClickListener {
            Toast.makeText(this, "Adreslerim ekranı hazırlanıyor.", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnPaymentMethods).setOnClickListener {
            Toast.makeText(this, "Ödeme yöntemleri ekranı hazırlanıyor.", Toast.LENGTH_SHORT).show()
        }

        findViewById<TextView>(R.id.btnNotifications).setOnClickListener {
            Toast.makeText(this, "Bildirimler ekranı hazırlanıyor.", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            sharedPreferences.edit().clear().apply()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }
}