package com.example.suividepenses.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.suividepenses.data.AppDatabase
import com.example.suividepenses.data.Expense
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Calendar

@OptIn(ExperimentalCoroutinesApi::class)
class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.get(application).expenseDao()

    val monthFilter = kotlinx.coroutines.flow.MutableStateFlow(false)

    val expenses: StateFlow<List<Expense>> = monthFilter
        .flatMapLatest { onlyThisMonth ->
            if (onlyThisMonth) {
                val cal = Calendar.getInstance().apply {
                    set(Calendar.DAY_OF_MONTH, 1)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                dao.observeAllForMonth(cal.timeInMillis)
            } else {
                dao.observeAll()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    val total: StateFlow<Double> = monthFilter
        .flatMapLatest { onlyThisMonth ->
            if (onlyThisMonth) {
                val cal = Calendar.getInstance().apply {
                    set(Calendar.DAY_OF_MONTH, 1)
                    set(Calendar.HOUR_OF_DAY, 0)
                    set(Calendar.MINUTE, 0)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                dao.observeTotalForMonth(cal.timeInMillis)
            } else {
                dao.observeTotal()
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), 0.0)

    fun addExpense(label: String, amount: Double, category: String) {
        if (label.isBlank() || amount <= 0.0) return
        viewModelScope.launch {
            dao.insert(
                Expense(
                    label = label.trim(),
                    amount = amount,
                    category = category
                )
            )
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch { dao.delete(expense) }
    }

    fun toggleMonthFilter() {
        monthFilter.value = !monthFilter.value
    }
}
