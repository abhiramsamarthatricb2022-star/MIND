package com.farmfeed.pro.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.farmfeed.pro.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val usernameInput = binding.etUsername.text.toString().trim()
            val contactInput = binding.etContact.text.toString().trim()

            if (validateInput(usernameInput, contactInput)) {
                // Save username and contact to SharedPreferences
                val sharedPref = getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
                sharedPref.edit().apply {
                    putString("user_name", usernameInput)
                    putString("user_id", contactInput)
                    apply()
                }

                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }
    }

    private fun validateInput(username: String, contact: String): Boolean {
        var isValid = true

        if (username.isEmpty()) {
            binding.tilUsername.error = "Please enter your username"
            isValid = false
        } else {
            binding.tilUsername.error = null
        }

        if (contact.isEmpty()) {
            binding.tilContact.error = "Please enter email or phone"
            isValid = false
        } else {
            val isEmail = Patterns.EMAIL_ADDRESS.matcher(contact).matches()
            val isPhone = contact.all { it.isDigit() } && contact.length == 10
            
            if (isEmail || isPhone) {
                binding.tilContact.error = null
            } else {
                binding.tilContact.error = "Enter valid email or 10-digit phone"
                isValid = false
            }
        }

        return isValid
    }
}
