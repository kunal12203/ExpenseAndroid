package com.expensetracker.data.local.database

import androidx.room.TypeConverter
import com.expensetracker.domain.model.BankInfo
import com.expensetracker.domain.model.ExpenseCategory
import com.expensetracker.domain.model.TransactionType
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

/**
 * Type converters for Room Database
 * Converts complex types to/from primitive types that Room can store
 */
class Converters {

    // LocalDateTime converters
    @TypeConverter
    fun fromLocalDateTime(value: LocalDateTime?): String? {
        return value?.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME)
    }

    @TypeConverter
    fun toLocalDateTime(value: String?): LocalDateTime? {
        return value?.let { LocalDateTime.parse(it, DateTimeFormatter.ISO_LOCAL_DATE_TIME) }
    }

    // LocalDate converters
    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? {
        return value?.format(DateTimeFormatter.ISO_LOCAL_DATE)
    }

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? {
        return value?.let { LocalDate.parse(it, DateTimeFormatter.ISO_LOCAL_DATE) }
    }

    // ExpenseCategory converters
    @TypeConverter
    fun fromExpenseCategory(category: ExpenseCategory): String {
        return category.name
    }

    @TypeConverter
    fun toExpenseCategory(value: String): ExpenseCategory {
        return try {
            ExpenseCategory.valueOf(value)
        } catch (e: IllegalArgumentException) {
            ExpenseCategory.MISCELLANEOUS
        }
    }

    // TransactionType converters
    @TypeConverter
    fun fromTransactionType(type: TransactionType): String {
        return type.name
    }

    @TypeConverter
    fun toTransactionType(value: String): TransactionType {
        return try {
            TransactionType.valueOf(value)
        } catch (e: IllegalArgumentException) {
            TransactionType.DEBIT
        }
    }

    // BankInfo converters
    @TypeConverter
    fun fromBankInfo(bank: BankInfo?): String? {
        return bank?.name
    }

    @TypeConverter
    fun toBankInfo(value: String?): BankInfo? {
        return value?.let {
            try {
                BankInfo.valueOf(it)
            } catch (e: IllegalArgumentException) {
                null
            }
        }
    }
}