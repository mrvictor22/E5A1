package com.example.e5a1.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.e5a1.data.local.ExpenseDatabase
import com.example.e5a1.data.model.Expense
import com.example.e5a1.data.model.ExpenseCategory
import com.example.e5a1.data.repository.ExpenseRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class ExpenseListUiState(
    val expenses: List<Expense> = emptyList(),
    val totalAmount: Double = 0.0,
    val isLoading: Boolean = true
)

data class ExpenseFormUiState(
    val expense: Expense? = null,
    val isLoading: Boolean = false,
    val isSaved: Boolean = false
)

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: ExpenseRepository

    private val _listUiState = MutableStateFlow(ExpenseListUiState())
    val listUiState: StateFlow<ExpenseListUiState> = _listUiState.asStateFlow()

    private val _formUiState = MutableStateFlow(ExpenseFormUiState())
    val formUiState: StateFlow<ExpenseFormUiState> = _formUiState.asStateFlow()

    init {
        val database = ExpenseDatabase.getDatabase(application)
        repository = ExpenseRepository(database.expenseDao())

        viewModelScope.launch {
            combine(
                repository.allExpenses,
                repository.totalAmount
            ) { expenses, total ->
                ExpenseListUiState(
                    expenses = expenses,
                    totalAmount = total ?: 0.0,
                    isLoading = false
                )
            }.collect { state ->
                _listUiState.value = state
            }
        }
    }

    fun loadExpense(id: Long) {
        viewModelScope.launch {
            _formUiState.value = ExpenseFormUiState(isLoading = true)
            val expense = repository.getExpenseById(id)
            _formUiState.value = ExpenseFormUiState(expense = expense, isLoading = false)
        }
    }

    fun resetFormState() {
        _formUiState.value = ExpenseFormUiState()
    }

    fun saveExpense(
        id: Long?,
        description: String,
        amount: Double,
        category: ExpenseCategory
    ) {
        viewModelScope.launch {
            val expense = Expense(
                id = id ?: 0,
                description = description,
                amount = amount,
                category = category
            )
            if (id == null || id == 0L) {
                repository.insertExpense(expense)
            } else {
                repository.updateExpense(expense)
            }
            _formUiState.value = _formUiState.value.copy(isSaved = true)
        }
    }

    fun deleteExpense(expense: Expense) {
        viewModelScope.launch {
            repository.deleteExpense(expense)
        }
    }
}
