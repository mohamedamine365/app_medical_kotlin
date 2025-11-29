package com.example.medical_app1.database

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.medical_app1.model.Consultation
import com.example.medical_app1.model.Medecin
import com.example.medical_app1.model.Patient
import com.example.medical_app1.model.RendezVous
import com.example.medical_app1.model.Secretaire
import com.example.medical_app1.model.User

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    companion object {
        private const val DATABASE_NAME = "MedicalApp.db"
        private const val DATABASE_VERSION = 1

        // Tables
        const val TABLE_USERS = "users"
        const val TABLE_RENDEZ_VOUS = "rendez_vous"
        const val TABLE_CONSULTATIONS = "consultations"

        // Colonnes communes
        const val COL_ID = "id"

        // Colonnes users
        const val COL_NOM = "nom"
        const val COL_PRENOM = "prenom"
        const val COL_EMAIL = "email"
        const val COL_PASSWORD = "password"
        const val COL_ROLE = "role"
        const val COL_TELEPHONE = "telephone"
        const val COL_DATE_NAISSANCE = "date_naissance"
        const val COL_GROUPE_SANGUIN = "groupe_sanguin"
        const val COL_ANTECEDENTS = "antecedents"
        const val COL_SPECIALITE = "specialite"
        const val COL_NUMERO_ORDRE = "numero_ordre"

        // Colonnes rendez-vous
        const val COL_PATIENT_ID = "patient_id"
        const val COL_MEDECIN_ID = "medecin_id"
        const val COL_DATE = "date"
        const val COL_HEURE = "heure"
        const val COL_MOTIF = "motif"
        const val COL_STATUT = "statut"

        // Colonnes consultations
        const val COL_RENDEZ_VOUS_ID = "rendez_vous_id"
        const val COL_DIAGNOSTIC = "diagnostic"
        const val COL_PRESCRIPTION = "prescription"
        const val COL_NOTES = "notes"
        const val COL_CONSULTATION_DATE = "consultation_date"
    }

    override fun onCreate(db: SQLiteDatabase) {
        val createUsersTable = """
            CREATE TABLE $TABLE_USERS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_NOM TEXT NOT NULL,
                $COL_PRENOM TEXT NOT NULL,
                $COL_EMAIL TEXT UNIQUE NOT NULL,
                $COL_PASSWORD TEXT NOT NULL,
                $COL_ROLE TEXT NOT NULL,
                $COL_TELEPHONE TEXT,
                $COL_DATE_NAISSANCE TEXT,
                $COL_GROUPE_SANGUIN TEXT,
                $COL_ANTECEDENTS TEXT,
                $COL_SPECIALITE TEXT,
                $COL_NUMERO_ORDRE TEXT
            )
        """.trimIndent()

        val createRendezVousTable = """
            CREATE TABLE $TABLE_RENDEZ_VOUS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_PATIENT_ID INTEGER NOT NULL,
                $COL_MEDECIN_ID INTEGER NOT NULL,
                $COL_DATE TEXT NOT NULL,
                $COL_HEURE TEXT NOT NULL,
                $COL_MOTIF TEXT,
                $COL_STATUT TEXT DEFAULT 'PLANIFIE'
            )
        """.trimIndent()

        val createConsultationsTable = """
            CREATE TABLE $TABLE_CONSULTATIONS (
                $COL_ID INTEGER PRIMARY KEY AUTOINCREMENT,
                $COL_RENDEZ_VOUS_ID INTEGER NOT NULL,
                $COL_PATIENT_ID INTEGER NOT NULL,
                $COL_MEDECIN_ID INTEGER NOT NULL,
                $COL_DIAGNOSTIC TEXT NOT NULL,
                $COL_PRESCRIPTION TEXT,
                $COL_NOTES TEXT,
                $COL_CONSULTATION_DATE TEXT NOT NULL
            )
        """.trimIndent()

        db.execSQL(createUsersTable)
        db.execSQL(createRendezVousTable)
        db.execSQL(createConsultationsTable)

        insererDonneesInitiales(db)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_CONSULTATIONS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_RENDEZ_VOUS")
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    // ==================== MÉTHODES UTILISATEURS ====================

    fun insererDonneesInitiales(db: SQLiteDatabase) {
        // Insertion de médecins
        val medecins = listOf(
            arrayOf("Dupont", "Pierre", "p.dupont@hopital.fr", "med123", "Cardiologie", "MED12345"),
            arrayOf("Martin", "Sophie", "s.martin@hopital.fr", "med123", "Pédiatrie", "MED12346"),
            arrayOf("Bernard", "Luc", "l.bernard@hopital.fr", "med123", "Généraliste", "MED12347")
        )

        medecins.forEach { medecin ->
            val values = ContentValues().apply {
                put(COL_NOM, medecin[0])
                put(COL_PRENOM, medecin[1])
                put(COL_EMAIL, medecin[2])
                put(COL_PASSWORD, medecin[3])
                put(COL_ROLE, "MEDECIN")
                put(COL_TELEPHONE, "01 23 45 67 89")
                put(COL_SPECIALITE, medecin[4])
                put(COL_NUMERO_ORDRE, medecin[5])
            }
            db.insert(TABLE_USERS, null, values)
        }

        // Insertion d'une secrétaire
        val secretaireValues = ContentValues().apply {
            put(COL_NOM, "Leroy")
            put(COL_PRENOM, "Marie")
            put(COL_EMAIL, "m.leroy@hopital.fr")
            put(COL_PASSWORD, "sec123")
            put(COL_ROLE, "SECRETAIRE")
            put(COL_TELEPHONE, "01 23 45 67 90")
        }
        db.insert(TABLE_USERS, null, secretaireValues)

        // Insertion d'un patient test
        val patientValues = ContentValues().apply {
            put(COL_NOM, "Test")
            put(COL_PRENOM, "Patient")
            put(COL_EMAIL, "patient@test.com")
            put(COL_PASSWORD, "patient123")
            put(COL_ROLE, "PATIENT")
            put(COL_TELEPHONE, "01 23 45 67 91")
            put(COL_DATE_NAISSANCE, "15/05/1985")
            put(COL_GROUPE_SANGUIN, "A+")
            put(COL_ANTECEDENTS, "Aucun")
        }
        db.insert(TABLE_USERS, null, patientValues)
    }

    fun ajouterPatient(patient: Patient): Long {
        val values = ContentValues().apply {
            put(COL_NOM, patient.nom)
            put(COL_PRENOM, patient.prenom)
            put(COL_EMAIL, patient.email)
            put(COL_PASSWORD, patient.password)
            put(COL_ROLE, "PATIENT")
            put(COL_TELEPHONE, patient.telephone)
            put(COL_DATE_NAISSANCE, patient.dateNaissance)
            put(COL_GROUPE_SANGUIN, patient.groupeSanguin)
            put(COL_ANTECEDENTS, patient.antecedents)
        }
        return writableDatabase.insert(TABLE_USERS, null, values)
    }

    fun authentifierUtilisateur(email: String, password: String): User? {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_USERS,
            null,
            "$COL_EMAIL = ? AND $COL_PASSWORD = ?",
            arrayOf(email, password),
            null, null, null
        )

        return if (cursor.moveToFirst()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
            val nom = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOM))
            val prenom = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRENOM))
            val role = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROLE))
            val telephone = cursor.getString(cursor.getColumnIndexOrThrow(COL_TELEPHONE))

            when (role) {
                "PATIENT" -> {
                    val dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE_NAISSANCE))
                    val groupeSanguin = cursor.getString(cursor.getColumnIndexOrThrow(COL_GROUPE_SANGUIN))
                    val antecedents = cursor.getString(cursor.getColumnIndexOrThrow(COL_ANTECEDENTS))
                    Patient(id, nom, prenom, email, password, telephone, dateNaissance, groupeSanguin, antecedents)
                }
                "MEDECIN" -> {
                    val specialite = cursor.getString(cursor.getColumnIndexOrThrow(COL_SPECIALITE))
                    val numeroOrdre = cursor.getString(cursor.getColumnIndexOrThrow(COL_NUMERO_ORDRE))
                    Medecin(id, nom, prenom, email, password, telephone, specialite, numeroOrdre)
                }
                "SECRETAIRE" -> {
                    Secretaire(id, nom, prenom, email, password, telephone)
                }
                else -> null
            }
        } else {
            null
        }.also { cursor.close() }
    }

    fun getMedecins(): List<Medecin> {
        val medecins = mutableListOf<Medecin>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_USERS,
            null,
            "$COL_ROLE = ?",
            arrayOf("MEDECIN"),
            null, null, null
        )

        while (cursor.moveToNext()) {
            val medecin = Medecin(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                nom = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOM)),
                prenom = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRENOM)),
                email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL)),
                password = cursor.getString(cursor.getColumnIndexOrThrow(COL_PASSWORD)),
                telephone = cursor.getString(cursor.getColumnIndexOrThrow(COL_TELEPHONE)),
                specialite = cursor.getString(cursor.getColumnIndexOrThrow(COL_SPECIALITE)),
                numeroOrdre = cursor.getString(cursor.getColumnIndexOrThrow(COL_NUMERO_ORDRE))
            )
            medecins.add(medecin)
        }
        cursor.close()
        return medecins
    }

    fun getUserById(userId: Int): User? {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_USERS,
            null,
            "$COL_ID = ?",
            arrayOf(userId.toString()),
            null, null, null
        )

        return if (cursor.moveToFirst()) {
            val id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID))
            val nom = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOM))
            val prenom = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRENOM))
            val email = cursor.getString(cursor.getColumnIndexOrThrow(COL_EMAIL))
            val password = cursor.getString(cursor.getColumnIndexOrThrow(COL_PASSWORD))
            val role = cursor.getString(cursor.getColumnIndexOrThrow(COL_ROLE))
            val telephone = cursor.getString(cursor.getColumnIndexOrThrow(COL_TELEPHONE))

            when (role) {
                "PATIENT" -> {
                    val dateNaissance = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE_NAISSANCE))
                    val groupeSanguin = cursor.getString(cursor.getColumnIndexOrThrow(COL_GROUPE_SANGUIN))
                    val antecedents = cursor.getString(cursor.getColumnIndexOrThrow(COL_ANTECEDENTS))
                    Patient(id, nom, prenom, email, password, telephone, dateNaissance, groupeSanguin, antecedents)
                }
                "MEDECIN" -> {
                    val specialite = cursor.getString(cursor.getColumnIndexOrThrow(COL_SPECIALITE))
                    val numeroOrdre = cursor.getString(cursor.getColumnIndexOrThrow(COL_NUMERO_ORDRE))
                    Medecin(id, nom, prenom, email, password, telephone, specialite, numeroOrdre)
                }
                "SECRETAIRE" -> {
                    Secretaire(id, nom, prenom, email, password, telephone)
                }
                else -> null
            }
        } else {
            null
        }.also { cursor.close() }
    }

    // ==================== MÉTHODES RENDEZ-VOUS ====================

    fun prendreRendezVous(rendezVous: RendezVous): Long {
        val values = ContentValues().apply {
            put(COL_PATIENT_ID, rendezVous.patientId)
            put(COL_MEDECIN_ID, rendezVous.medecinId)
            put(COL_DATE, rendezVous.date)
            put(COL_HEURE, rendezVous.heure)
            put(COL_MOTIF, rendezVous.motif)
            put(COL_STATUT, rendezVous.statut)
        }
        return writableDatabase.insert(TABLE_RENDEZ_VOUS, null, values)
    }

    fun getRendezVousPatient(patientId: Int): List<RendezVous> {
        val rendezVousList = mutableListOf<RendezVous>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_RENDEZ_VOUS,
            null,
            "$COL_PATIENT_ID = ?",
            arrayOf(patientId.toString()),
            null, null, "$COL_DATE DESC, $COL_HEURE DESC"
        )

        while (cursor.moveToNext()) {
            val rendezVous = RendezVous(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                heure = cursor.getString(cursor.getColumnIndexOrThrow(COL_HEURE)),
                motif = cursor.getString(cursor.getColumnIndexOrThrow(COL_MOTIF)),
                statut = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUT))
            )
            rendezVousList.add(rendezVous)
        }
        cursor.close()
        return rendezVousList
    }

    fun getRendezVousMedecin(medecinId: Int): List<RendezVous> {
        val rendezVousList = mutableListOf<RendezVous>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_RENDEZ_VOUS,
            null,
            "$COL_MEDECIN_ID = ?",
            arrayOf(medecinId.toString()),
            null, null, "$COL_DATE ASC, $COL_HEURE ASC"
        )

        while (cursor.moveToNext()) {
            val rendezVous = RendezVous(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                heure = cursor.getString(cursor.getColumnIndexOrThrow(COL_HEURE)),
                motif = cursor.getString(cursor.getColumnIndexOrThrow(COL_MOTIF)),
                statut = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUT))
            )
            rendezVousList.add(rendezVous)
        }
        cursor.close()
        return rendezVousList
    }

    fun getAllRendezVous(): List<RendezVous> {
        val rendezVousList = mutableListOf<RendezVous>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_RENDEZ_VOUS,
            null,
            null,
            null,
            null, null, "$COL_DATE DESC, $COL_HEURE DESC"
        )

        while (cursor.moveToNext()) {
            val rendezVous = RendezVous(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                heure = cursor.getString(cursor.getColumnIndexOrThrow(COL_HEURE)),
                motif = cursor.getString(cursor.getColumnIndexOrThrow(COL_MOTIF)),
                statut = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUT))
            )
            rendezVousList.add(rendezVous)
        }
        cursor.close()
        return rendezVousList
    }

    fun updateStatutRendezVous(rendezVousId: Int, nouveauStatut: String): Boolean {
        val values = ContentValues().apply {
            put(COL_STATUT, nouveauStatut)
        }
        val rowsAffected = writableDatabase.update(
            TABLE_RENDEZ_VOUS,
            values,
            "$COL_ID = ?",
            arrayOf(rendezVousId.toString())
        )
        return rowsAffected > 0
    }

    fun supprimerRendezVous(rendezVousId: Int): Boolean {
        val rowsDeleted = writableDatabase.delete(
            TABLE_RENDEZ_VOUS,
            "$COL_ID = ?",
            arrayOf(rendezVousId.toString())
        )
        return rowsDeleted > 0
    }

    // ==================== MÉTHODES CONSULTATIONS ====================

    fun ajouterConsultation(consultation: Consultation): Long {
        val values = ContentValues().apply {
            put(COL_RENDEZ_VOUS_ID, consultation.rendezVousId)
            put(COL_PATIENT_ID, consultation.patientId)
            put(COL_MEDECIN_ID, consultation.medecinId)
            put(COL_DIAGNOSTIC, consultation.diagnostic)
            put(COL_PRESCRIPTION, consultation.prescription)
            put(COL_NOTES, consultation.notes)
            put(COL_CONSULTATION_DATE, consultation.date)
        }
        return writableDatabase.insert(TABLE_CONSULTATIONS, null, values)
    }

    fun getConsultationsPatient(patientId: Int): List<Consultation> {
        val consultations = mutableListOf<Consultation>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_CONSULTATIONS,
            null,
            "$COL_PATIENT_ID = ?",
            arrayOf(patientId.toString()),
            null, null, "$COL_CONSULTATION_DATE DESC"
        )

        while (cursor.moveToNext()) {
            val consultation = Consultation(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                rendezVousId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_RENDEZ_VOUS_ID)),
                diagnostic = cursor.getString(cursor.getColumnIndexOrThrow(COL_DIAGNOSTIC)),
                prescription = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRESCRIPTION)),
                notes = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTES)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONSULTATION_DATE)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID))
            )
            consultations.add(consultation)
        }
        cursor.close()
        return consultations
    }

    fun getConsultationsMedecin(medecinId: Int): List<Consultation> {
        val consultations = mutableListOf<Consultation>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_CONSULTATIONS,
            null,
            "$COL_MEDECIN_ID = ?",
            arrayOf(medecinId.toString()),
            null, null, "$COL_CONSULTATION_DATE DESC"
        )

        while (cursor.moveToNext()) {
            val consultation = Consultation(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                rendezVousId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_RENDEZ_VOUS_ID)),
                diagnostic = cursor.getString(cursor.getColumnIndexOrThrow(COL_DIAGNOSTIC)),
                prescription = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRESCRIPTION)),
                notes = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTES)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONSULTATION_DATE)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID))
            )
            consultations.add(consultation)
        }
        cursor.close()
        return consultations
    }

    fun getConsultationById(consultationId: Int): Consultation? {
        val db = readableDatabase
        val cursor = db.query(
            TABLE_CONSULTATIONS,
            null,
            "$COL_ID = ?",
            arrayOf(consultationId.toString()),
            null, null, null
        )

        return if (cursor.moveToFirst()) {
            Consultation(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                rendezVousId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_RENDEZ_VOUS_ID)),
                diagnostic = cursor.getString(cursor.getColumnIndexOrThrow(COL_DIAGNOSTIC)),
                prescription = cursor.getString(cursor.getColumnIndexOrThrow(COL_PRESCRIPTION)),
                notes = cursor.getString(cursor.getColumnIndexOrThrow(COL_NOTES)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_CONSULTATION_DATE)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID))
            )
        } else {
            null
        }.also { cursor.close() }
    }

    // ==================== MÉTHODES STATISTIQUES ====================

    fun getNombreRendezVousParStatut(): Map<String, Int> {
        val stats = mutableMapOf<String, Int>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT $COL_STATUT, COUNT(*) FROM $TABLE_RENDEZ_VOUS GROUP BY $COL_STATUT",
            null
        )

        while (cursor.moveToNext()) {
            val statut = cursor.getString(0)
            val count = cursor.getInt(1)
            stats[statut] = count
        }
        cursor.close()
        return stats
    }

    fun getProchainsRendezVous(limit: Int = 5): List<RendezVous> {
        val rendezVousList = mutableListOf<RendezVous>()
        val db = readableDatabase
        val cursor = db.query(
            TABLE_RENDEZ_VOUS,
            null,
            "$COL_DATE >= date('now') AND $COL_STATUT IN (?, ?)",
            arrayOf("PLANIFIE", "CONFIRME"),
            null, null,
            "$COL_DATE ASC, $COL_HEURE ASC",
            limit.toString()
        )

        while (cursor.moveToNext()) {
            val rendezVous = RendezVous(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_ID)),
                patientId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_PATIENT_ID)),
                medecinId = cursor.getInt(cursor.getColumnIndexOrThrow(COL_MEDECIN_ID)),
                date = cursor.getString(cursor.getColumnIndexOrThrow(COL_DATE)),
                heure = cursor.getString(cursor.getColumnIndexOrThrow(COL_HEURE)),
                motif = cursor.getString(cursor.getColumnIndexOrThrow(COL_MOTIF)),
                statut = cursor.getString(cursor.getColumnIndexOrThrow(COL_STATUT))
            )
            rendezVousList.add(rendezVous)
        }
        cursor.close()
        return rendezVousList
    }
}