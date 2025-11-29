package com.example.medical_app1.activity

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.R

class ConsultationActivity : AppCompatActivity() {

    private lateinit var etDiagnostic: EditText
    private lateinit var etPrescription: EditText
    private lateinit var etNotes: EditText
    private lateinit var btnSauvegarder: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consultation)

        initViews()
        setupUI()
    }

    private fun initViews() {
        etDiagnostic = findViewById(R.id.etDiagnostic)
        etPrescription = findViewById(R.id.etPrescription)
        etNotes = findViewById(R.id.etNotes)
        btnSauvegarder = findViewById(R.id.btnSauvegarder)
    }

    private fun setupUI() {
        btnSauvegarder.setOnClickListener {
            sauvegarderConsultation()
        }
    }

    private fun sauvegarderConsultation() {
        val diagnostic = etDiagnostic.text.toString().trim()
        val prescription = etPrescription.text.toString().trim()
        val notes = etNotes.text.toString().trim()

        when {
            diagnostic.isEmpty() -> {
                etDiagnostic.error = "Le diagnostic est obligatoire"
                etDiagnostic.requestFocus()
                return
            }
            prescription.isEmpty() -> {
                etPrescription.error = "La prescription est obligatoire"
                etPrescription.requestFocus()
                return
            }
            else -> {
                // Sauvegarder dans la base de données
                Toast.makeText(this, "Consultation sauvegardée avec succès", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}