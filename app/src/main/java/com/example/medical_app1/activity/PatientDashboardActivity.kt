package com.example.medical_app1.activity



import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.database.DatabaseHelper
import com.example.medical_app1.databinding.ActivityPatientDashboardBinding
import com.example.medical_app1.model.RendezVous


class PatientDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPatientDashboardBinding
    private lateinit var dbHelper: DatabaseHelper
    private var patientId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPatientDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        dbHelper = DatabaseHelper(this)
        patientId = intent.getIntExtra("USER_ID", 0)

        chargerRendezVous()
        chargerMedecins()

        binding.btnPrendreRendezVous.setOnClickListener {
            prendreRendezVous()
        }
    }

    private fun chargerRendezVous() {
        val rendezVousList = dbHelper.getRendezVousPatient(patientId)
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            rendezVousList.map { "Dr. ${it.medecinId} - ${it.date} ${it.heure} - ${it.statut}" }
        )
        binding.listViewRendezVous.adapter = adapter
    }

    private fun chargerMedecins() {
        val medecins = dbHelper.getMedecins()
        val medecinNames = medecins.map { "Dr. ${it.prenom} ${it.nom} - ${it.specialite}" }
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, medecinNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerMedecins.adapter = adapter
    }

    private fun prendreRendezVous() {
        val date = binding.etDate.text.toString()
        val heure = binding.etHeure.text.toString()
        val motif = binding.etMotif.text.toString()
        val medecinIndex = binding.spinnerMedecins.selectedItemPosition
        val medecins = dbHelper.getMedecins()

        if (date.isEmpty() || heure.isEmpty() || medecinIndex < 0) {
            Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
            return
        }

        val medecin = medecins[medecinIndex]
        val rendezVous = RendezVous(
            id = 0,
            patientId = patientId,
            medecinId = medecin.id,
            date = date,
            heure = heure,
            motif = motif,
            statut = "PLANIFIE"
        )

        val result = dbHelper.prendreRendezVous(rendezVous)
        if (result != -1L) {
            Toast.makeText(this, "Rendez-vous pris avec succès", Toast.LENGTH_SHORT).show()
            chargerRendezVous()
            binding.etDate.text.clear()
            binding.etHeure.text.clear()
            binding.etMotif.text.clear()
        } else {
            Toast.makeText(this, "Erreur lors de la prise de rendez-vous", Toast.LENGTH_SHORT).show()
        }
    }
}