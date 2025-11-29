package com.example.medical_app1.model

class Consultation(
    val id: Int,
    val rendezVousId: Int,
    val diagnostic: String,
    val prescription: String,
    val notes: String,
    val date: String,
    val medecinId: Int,
    val patientId: Int
) {
    fun getResume(): String {
        return "Consultation du $date\nDiagnostic: $diagnostic"
    }

    fun getPrescriptionDisplay(): String {
        return if (prescription.isNotEmpty()) {
            "Prescription: $prescription"
        } else {
            "Aucune prescription"
        }
    }

    fun getNotesDisplay(): String {
        return if (notes.isNotEmpty()) {
            "Notes: $notes"
        } else {
            "Aucune note supplémentaire"
        }
    }

    fun hasPrescription(): Boolean {
        return prescription.isNotEmpty()
    }

    fun hasNotes(): Boolean {
        return notes.isNotEmpty()
    }

    override fun toString(): String {
        return "Consultation du $date - $diagnostic"
    }

    companion object {
        fun createFromRendezVous(rendezVous: RendezVous, diagnostic: String, prescription: String, notes: String): Consultation {
            return Consultation(
                id = 0,
                rendezVousId = rendezVous.id,
                diagnostic = diagnostic,
                prescription = prescription,
                notes = notes,
                date = rendezVous.date,
                medecinId = rendezVous.medecinId,
                patientId = rendezVous.patientId
            )
        }
    }
}