package com.example.medical_app1.activity

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.R

class RendezVousActivity : AppCompatActivity() {

    private lateinit var listViewRendezVous: ListView
    private lateinit var btnConfirmer: Button
    private lateinit var btnAnnuler: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.item_rendez_vous)

        initViews()
        setupUI()
        chargerRendezVous()
    }

    private fun initViews() {
        listViewRendezVous = findViewById(R.id.listViewRendezVous)
        btnConfirmer = findViewById(R.id.btnConfirmer)
        btnAnnuler = findViewById(R.id.btnAnnuler)
    }

    private fun setupUI() {
        btnConfirmer.setOnClickListener {
            confirmerRendezVous()
        }

        btnAnnuler.setOnClickListener {
            annulerRendezVous()
        }
    }

    private fun chargerRendezVous() {
        val rendezVousList = arrayOf(
            "Dr. Dupont - 10/12/2024 14:30 - Consultation générale",
            "Dr. Martin - 11/12/2024 10:00 - Suivi médical",
            "Dr. Bernard - 12/12/2024 16:15 - Examen de routine"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, rendezVousList)
        listViewRendezVous.adapter = adapter
    }

    private fun confirmerRendezVous() {
        Toast.makeText(this, "Rendez-vous confirmé", Toast.LENGTH_SHORT).show()
    }

    private fun annulerRendezVous() {
        Toast.makeText(this, "Rendez-vous annulé", Toast.LENGTH_SHORT).show()
    }
}