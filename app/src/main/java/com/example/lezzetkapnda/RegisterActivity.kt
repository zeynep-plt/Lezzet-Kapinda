package com.example.lezzetkapnda

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val name = findViewById<EditText>(R.id.edtName)
        val email = findViewById<EditText>(R.id.edtRegisterEmail)
        val phone = findViewById<EditText>(R.id.edtPhone)
        val password = findViewById<EditText>(R.id.edtRegisterPassword)
        val passwordAgain = findViewById<EditText>(R.id.edtPasswordAgain)

        val btnRegister = findViewById<Button>(R.id.btnRegisterSubmit)

        btnRegister.setOnClickListener {

            val nameText = name.text.toString().trim()
            val emailText = email.text.toString().trim()
            val phoneText = phone.text.toString().trim()
            val passwordText = password.text.toString()
            val passwordAgainText = passwordAgain.text.toString()

            if (nameText.isEmpty() || emailText.isEmpty() ||
                phoneText.isEmpty() || passwordText.isEmpty() ||
                passwordAgainText.isEmpty()
            ) {

                Toast.makeText(
                    this,
                    "Lütfen tüm alanları doldurun",
                    Toast.LENGTH_SHORT
                ).show()

            } else if (passwordText != passwordAgainText) {

                Toast.makeText(
                    this,
                    "Şifreler birbiriyle uyuşmuyor",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Kullanıcı bilgilerini telefona kaydediyoruz.
                val sharedPreferences = getSharedPreferences(
                    "KullaniciBilgileri",
                    MODE_PRIVATE
                )

                sharedPreferences.edit()
                    .putString("ad", nameText)
                    .putString("email", emailText)
                    .putString("telefon", phoneText)
                    .putString("sifre", passwordText)
                    .apply()

                Toast.makeText(
                    this,
                    "Kayıt başarılı! Şimdi giriş yapabilirsin.",
                    Toast.LENGTH_LONG
                ).show()

                // Giriş ekranına geçiyoruz.
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
                finish()
            }
        }
    }
}