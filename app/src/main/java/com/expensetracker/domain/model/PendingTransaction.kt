package com.expensetracker.domain.model

import java.time.LocalDateTime

/**
 * Domain model for pending (unconfirmed) transactions from SMS
 */
data class PendingTransaction(
    val id: Long = 0,
    val amount: Double,
    val suggestedCategory: ExpenseCategory,
    val transactionType: TransactionType,
    val merchantName: String,
    val date: LocalDateTime,
    val bankInfo: BankInfo,
    val accountBalance: Double? = null,
    val rawSmsText: String,
    val smsSender: String,
    val smsReceivedAt: LocalDateTime = LocalDateTime.now(),
    val isDuplicate: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now()
) {
    /**
     * Get formatted amount with sign
     */
    fun getFormattedAmount(): String {
        val sign = if (transactionType == TransactionType.DEBIT) "-" else "+"
        return "$sign₹${String.format("%.2f", amount)}"
    }

    /**
     * Get notification title
     */
    fun getNotificationTitle(): String {
        return "${bankInfo.emoji} ${bankInfo.displayName}"
    }

    /**
     * Get notification text
     */
    fun getNotificationText(): String {
        return "${getFormattedAmount()} at $merchantName"
    }

    /**
     * Convert to Expense when confirmed
     */
    fun toExpense(
        category: ExpenseCategory = suggestedCategory,
        note: String = "",
        customMerchantName: String? = null,
        customDate: LocalDateTime? = null
    ): Expense {
        return Expense(
            amount = amount,
            category = category,
            transactionType = transactionType,
            merchantName = customMerchantName ?: merchantName,
            note = note,
            date = customDate ?: date,
            bankInfo = bankInfo,
            accountBalance = accountBalance,
            isFromSms = true,
            rawSmsText = rawSmsText
        )
    }

    /**
     * Check if transaction is recent (within last hour)
     */
    fun isRecent(): Boolean {
        val hoursSinceReceived = java.time.Duration.between(smsReceivedAt, LocalDateTime.now()).toHours()
        return hoursSinceReceived < 1
    }

    /**
     * Get time elapsed since SMS received
     */
    fun getTimeElapsed(): String {
        val duration = java.time.Duration.between(smsReceivedAt, LocalDateTime.now())
        return when {
            duration.toMinutes() < 1 -> "Just now"
            duration.toMinutes() < 60 -> "${duration.toMinutes()} min ago"
            duration.toHours() < 24 -> "${duration.toHours()} hours ago"
            else -> "${duration.toDays()} days ago"
        }
    }
}