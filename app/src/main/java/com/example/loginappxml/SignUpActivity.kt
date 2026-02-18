package com.example.loginappxml

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SignUpActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sign_up)

        val email = findViewById<EditText>(R.id.signupEmail)
        val password = findViewById<EditText>(R.id.signupPassword)
        val registerBtn = findViewById<Button>(R.id.signupBtn)
        val backToLogin = findViewById<TextView>(R.id.backToLogin)

        registerBtn.setOnClickListener {

            val emailText = email.text.toString()
            val passwordText = password.text.toString()

            if (!Patterns.EMAIL_ADDRESS.matcher(emailText).matches()) {
                email.error = "Invalid email"
                return@setOnClickListener
            }

            if (passwordText.length < 8) {
                password.error = "Password must be at least 8 characters"
                return@setOnClickListener
            }

            Toast.makeText(this, "Account Created!", Toast.LENGTH_SHORT).show()
        }

        backToLogin.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
