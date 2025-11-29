package com.example.medical_app1.activity

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.database.DatabaseHelper
import com.example.medical_app1.databinding.ActivityLoginBinding


class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = dbHelper.authentifierUtilisateur(email, password)
            if (user != null) {
                redirectUser(user)
            } else {
                Toast.makeText(this, "Email ou mot de passe incorrect", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun redirectUser(user: com.example.medical_app1.model.User) {
        val intent = when (user) {
            is com.example.medical_app1.model.Patient -> Intent(this, PatientDashboardActivity::class.java)
            is com.example.medical_app1.model.Medecin -> Intent(this, MedecinDashboardActivity::class.java)
            is com.example.medical_app1.model.Secretaire -> Intent(this, SecretaireDashboardActivity::class.java)
            else -> null
        }

        intent?.putExtra("USER_ID", user.id)
        intent?.let { startActivity(it) }
        finish()
    }
}