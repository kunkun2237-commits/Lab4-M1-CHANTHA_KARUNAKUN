package com.example.lotusledger

import android.util.Log
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.res.stringResource
import kotlinx.coroutines.launch

private const val TAG = "LotusLedger"

// The CALLER: it owns the state (the list) and handles the events.
// DashboardScreen only shows what it is given.
@Composable
fun LotusLedgerApp() {
    val expenses = remember { mutableStateListOf<Expense>().apply { addAll(sampleExpenses) } }
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val deletedMessage = stringResource(R.string.expense_deleted)
    val undoLabel = stringResource(R.string.undo)

    DashboardScreen(
        expenses = expenses,
        snackbarHostState = snackbarHostState,
        onAddClick = {
            val expense = newSampleExpense()
            expenses.add(expense)
            Log.d(TAG, "Added: ${expense.category} ${expense.amount} ${expense.currency} (id ${expense.id})")
        },
        onDelete = { expense ->
            val index = expenses.indexOf(expense)
            if (index >= 0) {
                expenses.removeAt(index)
                Log.d(TAG, "Deleted: ${expense.category} ${expense.amount} ${expense.currency} (id ${expense.id})")

                scope.launch {
                    snackbarHostState.currentSnackbarData?.dismiss()
                    val result = snackbarHostState.showSnackbar(
                        message = deletedMessage,
                        actionLabel = undoLabel,
                        duration = SnackbarDuration.Long
                    )
                    if (result == SnackbarResult.ActionPerformed) {
                        // Undo: put it back where it was
                        expenses.add(index.coerceAtMost(expenses.size), expense)
                        Log.d(TAG, "Undo delete: ${expense.category} ${expense.amount} (id ${expense.id})")
                    }
                }
            }
        }
    )
}
