package com.expensetracker.domain.model

enum class ExpenseCategory(val displayName: String, val emoji: String) {
    SALARY("Salary", "💰"),
    INVESTED("Invested", "📈"),
    CLOTHES("Clothes/wear", "👕"),
    ENTERTAINMENT("Entertainment/food", "🍕"),
    TRAVEL("Travel", "🚗"),
    GROCERIES("Groceries", "🛒"),
    NECESSITY("Necessity (appliances)", "🔌"),
    SUBSCRIPTIONS("Subscriptions", "📱"),
    RECEIVED("Received/oldbill", "💵"),
    MISCELLANEOUS("Miscellaneous", "📦"),
    SUPPLEMENTS("Supplements", "💊"),
    PRODUCTIVE("Productive/fee", "📚"),
    EMERGENCY_FUND("Emergency Fund", "🚨"),
    HOME("Home", "🏠"),
    HOME_GROCERY("Home Grocery", "🥬"),
    TRIPS("Trips", "✈️"),
    RENT("Rent", "🏘️"),
    STARTUP("Startup", "🚀");

    companion object {
        fun fromDisplayName(name: String): ExpenseCategory? {
            return entries.find { it.displayName.equals(name, ignoreCase = true) }
        }

        fun getDefaultCategory(): ExpenseCategory = MISCELLANEOUS
    }
}