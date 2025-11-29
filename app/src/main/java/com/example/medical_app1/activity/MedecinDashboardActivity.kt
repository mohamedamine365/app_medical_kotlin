package com.example.medical_app1.activity



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.databinding.ActivityMedecinDashboardBinding

class MedecinDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMedecinDashboardBinding
    private var medecinId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMedecinDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        medecinId = intent.getIntExtra("USER_ID", 0)

        binding.tvWelcome.text = "Bienvenue Docteur"
        binding.tvAgenda.text = "Agenda du jour:\n- 09:00: Consultation M. Dupont\n- 11:00: Suivi Mme Martin"
    }
}