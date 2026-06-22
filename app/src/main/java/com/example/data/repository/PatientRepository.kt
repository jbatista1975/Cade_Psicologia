package com.example.data.repository

import com.example.data.database.PatientDao
import com.example.data.model.Patient
import kotlinx.coroutines.flow.Flow

class PatientRepository(private val patientDao: PatientDao) {
    fun getAllPatients(): Flow<List<Patient>> = patientDao.getAllPatients()

    fun searchPatients(query: String): Flow<List<Patient>> {
        return if (query.isBlank()) {
            patientDao.getAllPatients()
        } else {
            patientDao.searchPatients("%$query%")
        }
    }

    suspend fun insertPatient(patient: Patient) {
        patientDao.insertPatient(patient)
    }

    suspend fun deletePatientById(id: Int) {
        patientDao.deletePatientById(id)
    }
}
