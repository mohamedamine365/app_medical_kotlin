package com.example.medical_app1.model

open class User(
    val id: Int,
    val nom: String,
    val prenom: String,
    val email: String,
    val password: String,
    val role: String,
    val telephone: String
) {
    fun getFullName(): String {
        return "$prenom $nom"
    }
}