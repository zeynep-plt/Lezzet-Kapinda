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

        val email = findViewById<EditText>(R.id.edtEmail)
        val password = findViewById<EditText>(R.id.edtPassword)

        val btnLogin = findViewById<Button>(R.id.btnLoginSubmit)
        val txtRegister = findViewById<TextView>(R.id.txtGoRegister)

        btnLogin.setOnClickListener {

            val emailText = email.text.toString().trim()
            val passwordText = password.text.toString()

            if (emailText.isEmpty() || passwordText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Lütfen tüm alanları doldurun",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Daha önce kaydedilmiş kullanıcı bilgilerini alıyoruz.
                val sharedPreferences = getSharedPreferences(
                    "KullaniciBilgileri",
                    MODE_PRIVATE
                )

                val kayitliEmail = sharedPreferences.getString("email", "")
                val kayitliSifre = sharedPreferences.getString("sifre", "")

                // Girilen bilgilerle kayıtlı bilgileri karşılaştırıyoruz.
                if (emailText == kayitliEmail &&
                    passwordText == kayitliSifre
                ) {

                    Toast.makeText(
                        this,
                        "Giriş başarılı!",
                        Toast.LENGTH_SHORT
                    ).show()

                    val intent = Intent(this, HomeActivity::class.java)
                    startActivity(intent)
                    finish()

                } else {

                    Toast.makeText(
                        this,
                        "E-posta veya şifre hatalı!",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        txtRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}