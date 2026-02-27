package com.uassetgui.app.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.uassetgui.app.R
import com.uassetgui.app.main.MainActivity

class LoginActivity : AppCompatActivity() {
    private val authService = KeyAuthService()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val keyInput = findViewById<EditText>(R.id.inputKey)
        val loginButton = findViewById<Button>(R.id.btnLogin)

        loginButton.setOnClickListener {
            val key = keyInput.text.toString().trim()
            if (key.isEmpty()) {
                Toast.makeText(this, "Lütfen key girin", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = authService.verifyKey(key)
            if (result.success) {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            } else {
                Toast.makeText(this, result.message, Toast.LENGTH_LONG).show()
            }
        }
    }
}
