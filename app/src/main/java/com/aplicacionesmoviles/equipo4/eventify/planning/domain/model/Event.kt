package com.aplicacionesmoviles.equipo4.eventify.planning.domain.model

data class Event(
    val id: Int,
    val title: String,
    val date: String,
    val type: String,
    val daysRemaining: Int,
    val progress: Int, // 0-100
    val tasksCompleted: Int,
    val totalTasks: Int,
    val budgetUsed: Double,
    val budgetTotal: Double,
    val location: String = "",
    val guests: Int = 0,
    val organizerName: String = "",
    val organizerRole: String = ""
)
