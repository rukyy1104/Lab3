package com.example.lab3

data class Expense(
    val id: Int,
    val amount: Double,
    val currency: String,
    val category: String,
    val date: String,
    val remark: String? = null
)

val sampleExpenses = listOf(
    Expense(1, 3.50, "USD", "Food & Drink", "2026-11-20", "Iced coffee"),
    Expense(2, 10.00, "USD", "Transport", "2026-11-21", "PassApp ride"),
    Expense(3, 28.00, "USD", "Shopping", "2026-11-22", "Notebook & pens"),
    Expense(4, 7.25, "USD", "Food & Drink", "2026-11-24", "Lunch box"),
    Expense(5, 12.00, "USD", "Utilities", "2026-11-25", "Mobile data plan"),
    Expense(6, 18.50, "USD", "Entertainment", "2026-11-27", "Cinema ticket"),
    Expense(7, 5.00, "USD", "Food & Drink", "2026-11-28", null),
    Expense(8, 15.00, "USD", "Transport", "2026-11-30", "Gasoline")
)