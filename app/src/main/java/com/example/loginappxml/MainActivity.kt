package com.example.loginappxml

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val email = findViewById<EditText>(R.id.loginEmail)
        val password = findViewById<EditText>(R.id.loginPassword)
        val loginBtn = findViewById<Button>(R.id.loginBtn)
        val goToSignUp = findViewById<TextView>(R.id.goToSignUp)

        loginBtn.setOnClickListener {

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

            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show()
        }

        goToSignUp.setOnClickListener {
            val intent = Intent(this, SignUpActivity::class.java)
            startActivity(intent)
        }
    }
}
