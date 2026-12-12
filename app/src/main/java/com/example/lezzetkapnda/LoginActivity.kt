package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // E-posta ve şifre alanlarını buluyoruz
        val email = findViewById<EditText>(R.id.edtEmail)
        val password = findViewById<EditText>(R.id.edtPassword)

        // Giriş yap butonunu buluyoruz
        val btnLogin = findViewById<Button>(R.id.btnLoginSubmit)

        // Kayıt ol yazısını buluyoruz
        val txtRegister = findViewById<TextView>(R.id.txtGoRegister)

        // Giriş yap butonuna tıklanınca
        btnLogin.setOnClickListener {

            val emailText = email.text.toString()
            val passwordText = password.text.toString()

            if (emailText.isEmpty() || passwordText.isEmpty()) {

                Toast.makeText(this, "Lütfen tüm alanları doldurun", Toast.LENGTH_SHORT).show()

            } else {

                Toast.makeText(this, "Giriş bilgileri alındı!", Toast.LENGTH_SHORT).show()

            }
        }

        // Kayıt ol yazısına tıklanınca
        txtRegister.setOnClickListener {

            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)

        }
    }
}