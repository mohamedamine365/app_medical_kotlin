package com.example.medical_app1.model

class Patient(
    id: Int,
    nom: String,
    prenom: String,
    email: String,
    password: String,
    telephone: String,
    val dateNaissance: String,
    val groupeSanguin: String,
    val antecedents: String
) : User(id, nom, prenom, email, password, "PATIENT", telephone) {

    fun getAge(): String {
        return "30 ans" // Simplifié pour l'exemple
    }

    override fun toString(): String {
        return "Patient: $prenom $nom ($email)"
    }
}