package com.example.lotusledger

import java.time.YearMonth
import java.util.Locale

// Plain Kotlin helpers. The screen calls them with a plain val, so nothing is stored twice.

fun expensesInMonth(expenses: List<Expense>, month: YearMonth): List<Expense> =
    expenses.filter { YearMonth.from(it.date) == month }

// this month's total, worked out from the list
fun monthTotal(expenses: List<Expense>, month: YearMonth): Double =
    expensesInMonth(expenses, month).sumOf { it.amount }

// (category, amount) for this month, biggest first
fun totalsByCategory(expenses: List<Expense>, month: YearMonth): List<Pair<String, Double>> =
    expensesInMonth(expenses, month)
        .groupBy { it.category }
        .map { (category, items) -> category to items.sumOf { it.amount } }
        .sortedByDescending { it.second }

// newest first
fun recentFirst(expenses: List<Expense>): List<Expense> =
    expenses.sortedWith(compareByDescending<Expense> { it.date }.thenByDescending { it.id })

fun formatMoney(amount: Double, currency: String): String {
    val symbol = when (currency) {
        "USD" -> "$"
        "KHR" -> "៛"
        else -> "$currency "
    }
    return symbol + String.format(Locale.US, "%.2f", amount)
}
