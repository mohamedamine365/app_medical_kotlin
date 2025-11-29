package com.example.medical_app1.model

class RendezVous(
    val id: Int,
    val patientId: Int,
    val medecinId: Int,
    val date: String,
    val heure: String,
    val motif: String,
    val statut: String // PLANIFIE, CONFIRME, ANNULE, TERMINE
) {
    fun getDateTime(): String {
        return "$date à $heure"
    }

    fun getStatutColor(): String {
        return when (statut) {
            "PLANIFIE" -> "#FFA500" // Orange
            "CONFIRME" -> "#008000" // Vert
            "ANNULE" -> "#FF0000"   // Rouge
            "TERMINE" -> "#0000FF"  // Bleu
            else -> "#808080"       // Gris
        }
    }

    fun getStatutDisplay(): String {
        return when (statut) {
            "PLANIFIE" -> "Planifié"
            "CONFIRME" -> "Confirmé"
            "ANNULE" -> "Annulé"
            "TERMINE" -> "Terminé"
            else -> statut
        }
    }

    fun peutAnnuler(): Boolean {
        return statut == "PLANIFIE" || statut == "CONFIRME"
    }

    fun peutConfirmer(): Boolean {
        return statut == "PLANIFIE"
    }

    override fun toString(): String {
        return "RDV $date $heure - $motif (${getStatutDisplay()})"
    }

    companion object {
        const val STATUT_PLANIFIE = "PLANIFIE"
        const val STATUT_CONFIRME = "CONFIRME"
        const val STATUT_ANNULE = "ANNULE"
        const val STATUT_TERMINE = "TERMINE"
    }
}