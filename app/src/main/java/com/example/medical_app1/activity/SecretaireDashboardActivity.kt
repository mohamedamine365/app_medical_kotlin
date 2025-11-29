package com.example.medical_app1.activity



import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.medical_app1.databinding.ActivitySecretaireDashboardBinding

class SecretaireDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecretaireDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecretaireDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvWelcome.text = "Bienvenue Secrétaire"
        binding.tvRendezVous.text = "Rendez-vous à confirmer:\n- Dr. Dupont: 14h00 - M. Martin\n- Dr. Martin: 16h30 - Mme Bernard"
    }
}