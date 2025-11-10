package com.expensetracker.domain.model

import java.time.LocalDateTime

/**
 * Domain model for a confirmed expense
 */
data class Expense(
    val id: Long = 0,
    val amount: Double,
    val category: ExpenseCategory,
    val transactionType: TransactionType,
    val merchantName: String,
    val note: String = "",
    val date: LocalDateTime,
    val bankInfo: BankInfo? = null,
    val accountBalance: Double? = null,
    val isFromSms: Boolean = false,
    val rawSmsText: String? = null,
    val salaryPeriodId: Long? = null,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val isDeleted: Boolean = false,
    val deletedAt: LocalDateTime? = null
) {
    /**
     * Get formatted amount with sign
     */
    fun getFormattedAmount(): String {
        val sign = if (transactionType == TransactionType.DEBIT) "-" else "+"
        return "$sign₹${String.format("%.2f", amount)}"
    }

    /**
     * Get display text for merchant
     */
    fun getDisplayMerchant(): String {
        return merchantName.ifEmpty { "Unknown" }
    }

    /**
     * Check if expense is in trash (soft deleted)
     */
    fun isInTrash(): Boolean {
        return isDeleted && deletedAt != null
    }

    /**
     * Check if trash item should be auto-deleted (24 hours passed)
     */
    fun shouldAutoDelete(): Boolean {
        if (!isDeleted || deletedAt == null) return false
        val hoursSinceDeletion = java.time.Duration.between(deletedAt, LocalDateTime.now()).toHours()
        return hoursSinceDeletion >= 24
    }

    /**
     * Create a copy for editing
     */
    fun copyForEdit(
        amount: Double = this.amount,
        category: ExpenseCategory = this.category,
        merchantName: String = this.merchantName,
        note: String = this.note,
        date: LocalDateTime = this.date
    ): Expense {
        return copy(
            amount = amount,
            category = category,
            merchantName = merchantName,
            note = note,
            date = date
        )
    }
}