package com.example.medical_app1.model

class Secretaire(
    id: Int,
    nom: String,
    prenom: String,
    email: String,
    password: String,
    telephone: String
) : User(id, nom, prenom, email, password, "SECRETAIRE", telephone) {

    override fun toString(): String {
        return "Secrétaire: $prenom $nom"
    }
}