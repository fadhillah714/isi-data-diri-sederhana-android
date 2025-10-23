package com.fadhil.post3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.fadhil.post3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSubmit.setOnClickListener {
            val fullName = binding.etFullName.text.toString()
            val username = binding.etUsername.text.toString()
            val age = binding.etAge.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()
            val gender = when {
                binding.rbMale.isChecked -> "Laki-laki"
                binding.rbFemale.isChecked -> "Perempuan"
                else -> ""
            }

            if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() ||
                email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() || gender.isEmpty()
            ) {
                Toast.makeText(this, "Semua data diri harus diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!age.matches(Regex("\\d+"))) {
                Toast.makeText(this, "Kolom umur hanya boleh diisi angka!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (password != confirmPassword) {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val intent = Intent(this, MainActivity2::class.java)
            intent.putExtra("fullName", fullName)
            intent.putExtra("username", username)
            intent.putExtra("age", age)
            intent.putExtra("email", email)
            intent.putExtra("gender", gender)
            startActivity(intent)
        }
    }
}
