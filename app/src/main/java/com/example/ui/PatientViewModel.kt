package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.model.Patient
import com.example.data.repository.PatientRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class PatientViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: PatientRepository

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _registerStatus = MutableStateFlow<RegisterState>(RegisterState.Idle)
    val registerStatus = _registerStatus.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = PatientRepository(database.patientDao())

        // Pré-popula o banco de dados com pacientes de exemplo do mockup caso esteja vazio
        viewModelScope.launch {
            repository.getAllPatients().first().let { currentList ->
                if (currentList.isEmpty()) {
                    val initialPatients = listOf(
                        Patient(
                            name = "Jane Doe",
                            birthDate = "12/05/1988",
                            email = "jane.doe@email.com",
                            phone = "+1 (555) 012-3456",
                            status = "Estável",
                            gender = "Feminino",
                            avatarUrl = "https://images.unsplash.com/photo-1559839734-2b71ea197ec2?auto=format&fit=crop&q=80&w=200",
                            notes = "Excelente evolução clínica. Todos os sinais vitais continuam estáveis."
                        ),
                        Patient(
                            name = "Robert Smith",
                            birthDate = "24/10/1975",
                            email = "robert.smith@email.com",
                            phone = "+1 (555) 987-6543",
                            status = "Em Recuperação",
                            gender = "Masculino",
                            avatarUrl = "https://images.unsplash.com/photo-1622253692010-333f2da6031d?auto=format&fit=crop&q=80&w=200",
                            notes = "Fisioterapia motora avançando bem. Redução significativa da dor."
                        ),
                        Patient(
                            name = "Maria Williams",
                            birthDate = "03/01/1992",
                            email = "m.williams@email.com",
                            phone = "+1 (555) 222-1111",
                            status = "Urgente",
                            gender = "Feminino",
                            avatarUrl = "https://images.unsplash.com/photo-1594824813573-246434de83fb?auto=format&fit=crop&q=80&w=200",
                            notes = "Crise asmática severa tratada. Recomenda-se descanso absoluto."
                        ),
                        Patient(
                            name = "Arthur Henderson",
                            birthDate = "20/07/1962",
                            email = "arthur.h@email.com",
                            phone = "+1 (555) 444-5555",
                            status = "Agendado",
                            gender = "Masculino",
                            avatarUrl = "https://images.unsplash.com/photo-1537368910025-700350fe46c7?auto=format&fit=crop&q=80&w=200",
                            notes = "Consulta periódica anual de rotina para check-up geral."
                        )
                    )
                    initialPatients.forEach { repository.insertPatient(it) }
                }
            }
        }
    }

    // Combina todos os pacientes obtidos do banco com as mudanças da barra de busca
    val patients: StateFlow<List<Patient>> = combine(
        repository.getAllPatients(),
        _searchQuery
    ) { allPatients, query ->
        if (query.isBlank()) {
            allPatients
        } else {
            allPatients.filter {
                it.name.contains(query, ignoreCase = true) ||
                it.email.contains(query, ignoreCase = true) ||
                it.phone.contains(query, ignoreCase = true) ||
                it.formattedId.contains(query, ignoreCase = true) ||
                it.status.contains(query, ignoreCase = true)
            }
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun search(query: String) {
        _searchQuery.value = query
    }

    fun insertPatient(
        name: String,
        birthDate: String,
        email: String,
        phone: String,
        status: String,
        gender: String,
        notes: String = "",
        avatarUrl: String = ""
    ) {
        if (name.isBlank() || birthDate.isBlank() || email.isBlank() || phone.isBlank()) {
            _registerStatus.value = RegisterState.Error("Por favor, preencha todos os campos obrigatórios.")
            return
        }

        viewModelScope.launch {
            try {
                val newPatient = Patient(
                    name = name.trim(),
                    birthDate = birthDate.trim(),
                    email = email.trim(),
                    phone = phone.trim(),
                    status = status,
                    gender = gender,
                    notes = notes.trim(),
                    avatarUrl = avatarUrl.trim()
                )
                repository.insertPatient(newPatient)
                _registerStatus.value = RegisterState.Success
            } catch (e: Exception) {
                _registerStatus.value = RegisterState.Error(e.localizedMessage ?: "Ocorreu um erro ao salvar o registro.")
            }
        }
    }

    fun resetRegisterStatus() {
        _registerStatus.value = RegisterState.Idle
    }

    fun deletePatient(id: Int) {
        viewModelScope.launch {
            repository.deletePatientById(id)
        }
    }
}

sealed interface RegisterState {
    object Idle : RegisterState
    object Success : RegisterState
    data class Error(val message: String) : RegisterState
}
