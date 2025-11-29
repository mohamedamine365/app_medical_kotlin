package com.example.medical_app1.model

class Medecin(
    id: Int,
    nom: String,
    prenom: String,
    email: String,
    password: String,
    telephone: String,
    val specialite: String,
    val numeroOrdre: String
) : User(id, nom, prenom, email, password, "MEDECIN", telephone) {

    fun getTitreSpecialite(): String {
        return "Dr. $prenom $nom - $specialite"
    }

    override fun toString(): String {
        return "Dr. $prenom $nom - $specialite"
    }
}