package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val birthDate: String,
    val email: String,
    val phone: String,
    val status: String, // "Estável", "Em Recuperação", "Urgente", "Agendado"
    val gender: String, // "Masculino", "Feminino", "Outro"
    val notes: String = "",
    val avatarUrl: String = "", // Suporte para links de imagens do HTML
    val timestamp: Long = System.currentTimeMillis()
) {
    val formattedId: String
        get() = "CC-${1000 + (id % 9000)}"

    val initials: String
        get() = name.trim().split("\\s+".toRegex())
            .filter { it.isNotEmpty() }
            .take(2)
            .map { it.first().uppercase() }
            .joinToString("")
            .take(2)
}
