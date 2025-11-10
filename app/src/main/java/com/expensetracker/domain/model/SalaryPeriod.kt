package com.expensetracker.domain.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Domain model for salary period (cycle)
 * Tracks expenses from one salary date to the next
 */
data class SalaryPeriod(
    val id: Long = 0,
    val salaryAmount: Double,
    val startDate: LocalDate,
    val endDate: LocalDate,
    val totalSpent: Double = 0.0,
    val totalReceived: Double = 0.0,
    val createdAt: LocalDate = LocalDate.now()
) {
    /**
     * Calculate remaining balance
     */
    fun getBalance(): Double {
        return salaryAmount + totalReceived - totalSpent
    }

    /**
     * Calculate spending percentage
     */
    fun getSpendingPercentage(): Float {
        if (salaryAmount <= 0) return 0f
        return ((totalSpent / salaryAmount) * 100).toFloat().coerceIn(0f, 100f)
    }

    /**
     * Get formatted period name (e.g., "Jan 2024")
     */
    fun getPeriodName(): String {
        val formatter = DateTimeFormatter.ofPattern("MMM yyyy")
        return startDate.format(formatter)
    }

    /**
     * Get detailed period range (e.g., "Jan 1 - Jan 31, 2024")
     */
    fun getPeriodRange(): String {
        val formatter = DateTimeFormatter.ofPattern("MMM d")
        val yearFormatter = DateTimeFormatter.ofPattern("yyyy")
        return "${startDate.format(formatter)} - ${endDate.format(formatter)}, ${endDate.format(yearFormatter)}"
    }

    /**
     * Check if a date falls within this salary period
     */
    fun containsDate(date: LocalDate): Boolean {
        return !date.isBefore(startDate) && !date.isAfter(endDate)
    }

    /**
     * Check if this is the current active period
     */
    fun isCurrentPeriod(): Boolean {
        val today = LocalDate.now()
        return containsDate(today)
    }

    /**
     * Get number of days in this period
     */
    fun getDaysInPeriod(): Int {
        return java.time.temporal.ChronoUnit.DAYS.between(startDate, endDate).toInt() + 1
    }

    /**
     * Get days remaining in period
     */
    fun getDaysRemaining(): Int {
        if (!isCurrentPeriod()) return 0
        val today = LocalDate.now()
        return java.time.temporal.ChronoUnit.DAYS.between(today, endDate).toInt()
    }

    /**
     * Calculate daily average spending
     */
    fun getDailyAverageSpending(): Double {
        val daysInPeriod = getDaysInPeriod()
        return if (daysInPeriod > 0) totalSpent / daysInPeriod else 0.0
    }

    /**
     * Get health status of spending
     */
    fun getSpendingHealth(): SpendingHealth {
        val percentage = getSpendingPercentage()
        return when {
            percentage < 50 -> SpendingHealth.GOOD
            percentage < 75 -> SpendingHealth.MODERATE
            percentage < 90 -> SpendingHealth.WARNING
            else -> SpendingHealth.CRITICAL
        }
    }

    enum class SpendingHealth {
        GOOD,      // < 50%
        MODERATE,  // 50-75%
        WARNING,   // 75-90%
        CRITICAL   // > 90%
    }

    companion object {
        /**
         * Create a salary period from salary date
         */
        fun create(
            salaryAmount: Double,
            salaryDate: Int, // Day of month (1-31)
            startMonth: LocalDate = LocalDate.now()
        ): SalaryPeriod {
            val startDate = startMonth.withDayOfMonth(salaryDate.coerceIn(1, 28))
            val endDate = startDate.plusMonths(1).minusDays(1)

            return SalaryPeriod(
                salaryAmount = salaryAmount,
                startDate = startDate,
                endDate = endDate
            )
        }
    }
}