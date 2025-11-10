package com.expensetracker.domain.model

enum class TransactionType {
    DEBIT,   // Money spent
    CREDIT;  // Money received

    companion object {
        fun fromString(value: String): TransactionType {
            return when (value.lowercase()) {
                "debit", "debited", "spent", "dr" -> DEBIT
                "credit", "credited", "received", "cr" -> CREDIT
                else -> DEBIT // Default to debit for expenses
            }
        }
    }

    fun getSign(): String {
        return when (this) {
            DEBIT -> "-"
            CREDIT -> "+"
        }
    }
}