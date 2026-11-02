package com.example.lotusledger

import java.time.LocalDate
import java.time.YearMonth
import java.util.UUID
import kotlin.random.Random

// Starting data. (Replace with your own expenses from Lab 3.)
// Dates are built from today so this month's total always has data.

private fun thisMonth(day: Int): LocalDate {
    val today = LocalDate.now()
    return YearMonth.from(today).atDay(day.coerceAtMost(today.dayOfMonth))
}

private fun lastMonth(day: Int): LocalDate =
    YearMonth.from(LocalDate.now()).minusMonths(1).atDay(day)

private fun id(): String = UUID.randomUUID().toString()

val sampleExpenses: List<Expense> = listOf(
    Expense(id(), 4.50, "USD", "Food", thisMonth(2), "Lunch near campus"),
    Expense(id(), 1.25, "USD", "Transport", thisMonth(1), "Tuk-tuk"),
    Expense(id(), 12.00, "USD", "Bills", thisMonth(3), "Phone top-up"),
    Expense(id(), 18.90, "USD", "Shopping", thisMonth(5), "USB cable"),
    Expense(id(), 6.00, "USD", "Fun", thisMonth(6), "Movie ticket"),
    Expense(id(), 3.75, "USD", "Food", thisMonth(8)),
    Expense(id(), 2.00, "USD", "Transport", thisMonth(9), "Bus"),
    Expense(id(), 25.00, "USD", "Study", thisMonth(12), "Textbook"),
    Expense(id(), 9.80, "USD", "Food", thisMonth(14), "Dinner with friends"),
    Expense(id(), 30.00, "USD", "Bills", thisMonth(15), "Internet"),
    // last month: shown in the list, but NOT counted in this month's total
    Expense(id(), 20.00, "USD", "Bills", lastMonth(28), "Electricity"),
    Expense(id(), 8.00, "USD", "Food", lastMonth(25), "Groceries")
)

// D5: each press of the add button creates ONE of these, dated today.
private data class Template(val amount: Double, val category: String, val remark: String?)

private val templates = listOf(
    Template(2.50, "Food", "Iced coffee"),
    Template(1.50, "Transport", "Tuk-tuk"),
    Template(7.00, "Fun", "Game cafe"),
    Template(15.00, "Shopping", "Notebook and pens"),
    Template(3.20, "Food", null),
    Template(10.00, "Study", "Printing")
)

fun newSampleExpense(): Expense {
    val t = templates[Random.nextInt(templates.size)]
    return Expense(
        id = id(),
        amount = t.amount,
        currency = "USD",
        category = t.category,
        date = LocalDate.now(),
        remark = t.remark
    )
}
