package com.example.medical_app1.activity


import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.database.DatabaseHelper

import com.example.medical_app1.databinding.ActivityRegisterBinding
import com.example.medical_app1.model.Patient


class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)

        binding.btnRegister.setOnClickListener {
            val nom = binding.etNom.text.toString()
            val prenom = binding.etPrenom.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()
            val telephone = binding.etTelephone.text.toString()
            val dateNaissance = binding.etDateNaissance.text.toString()
            val groupeSanguin = binding.etGroupeSanguin.text.toString()
            val antecedents = binding.etAntecedents.text.toString()

            if (nom.isEmpty() || prenom.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs obligatoires", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val patient = Patient(
                id = 0,
                nom = nom,
                prenom = prenom,
                email = email,
                password = password,
                telephone = telephone,
                dateNaissance = dateNaissance,
                groupeSanguin = groupeSanguin,
                antecedents = antecedents
            )

            val result = dbHelper.ajouterPatient(patient)
            if (result != -1L) {
                Toast.makeText(this, "Compte créé avec succès", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Erreur lors de la création du compte", Toast.LENGTH_SHORT).show()
            }
        }
    }
}