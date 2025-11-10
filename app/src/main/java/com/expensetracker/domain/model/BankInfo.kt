package com.expensetracker.domain.model

enum class BankInfo(
    val displayName: String,
    val senderIds: List<String>,
    val emoji: String
) {
    SBI(
        displayName = "State Bank of India",
        senderIds = listOf("SBIINB", "SBI", "VM-SBI"),
        emoji = "🏦"
    ),
    KOTAK(
        displayName = "Kotak Bank",
        senderIds = listOf("KOTAK", "VM-KOTAK"),
        emoji = "🏦"
    ),
    SBI_CARD(
        displayName = "SBI Card",
        senderIds = listOf("SBICARD", "VM-SBICARD"),
        emoji = "💳"
    );

    companion object {
        /**
         * Detect bank from SMS sender
         */
        fun fromSender(sender: String): BankInfo? {
            val normalizedSender = sender.uppercase().replace("-", "")
            return entries.find { bank ->
                bank.senderIds.any { senderId ->
                    normalizedSender.contains(senderId.replace("-", ""))
                }
            }
        }

        /**
         * Get all known sender IDs
         */
        fun getAllSenderIds(): List<String> {
            return entries.flatMap { it.senderIds }
        }

        /**
         * Check if sender is from a known bank
         */
        fun isBankSender(sender: String): Boolean {
            return fromSender(sender) != null
        }
    }
}