package com.aplicacionesmoviles.equipo4.eventify.planning.domain.model

data class FinancialStatus(
    val budgetRemaining: Double,
    val totalPaid: Double,
    val totalBudget: Double,
    val pendingPayments: List<Payment>,
    val paymentHistory: List<Payment>
)

data class Payment(
    val id: Int,
    val title: String,
    val description: String,
    val amount: Double,
    val dueDate: String? = null,
    val paidDate: String? = null,
    val isCompleted: Boolean,
    val type: String // "Location", "Photo", "Catering", etc.
)
