package com.example.e5a1.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.e5a1.ui.screens.expense_form.ExpenseFormScreen
import com.example.e5a1.ui.screens.expense_list.ExpenseListScreen
import com.example.e5a1.viewmodel.ExpenseViewModel

sealed class Screen(val route: String) {
    object ExpenseList : Screen("expense_list")
    object ExpenseForm : Screen("expense_form?expenseId={expenseId}") {
        fun createRoute(expenseId: Long? = null): String {
            return if (expenseId != null) {
                "expense_form?expenseId=$expenseId"
            } else {
                "expense_form"
            }
        }
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: ExpenseViewModel = viewModel()
) {
    NavHost(
        navController = navController,
        startDestination = Screen.ExpenseList.route
    ) {
        composable(Screen.ExpenseList.route) {
            ExpenseListScreen(
                viewModel = viewModel,
                onAddExpense = {
                    navController.navigate(Screen.ExpenseForm.createRoute())
                },
                onEditExpense = { expenseId ->
                    navController.navigate(Screen.ExpenseForm.createRoute(expenseId))
                }
            )
        }

        composable(
            route = Screen.ExpenseForm.route,
            arguments = listOf(
                navArgument("expenseId") {
                    type = NavType.LongType
                    defaultValue = -1L
                }
            )
        ) { backStackEntry ->
            val expenseId = backStackEntry.arguments?.getLong("expenseId") ?: -1L
            ExpenseFormScreen(
                viewModel = viewModel,
                expenseId = if (expenseId == -1L) null else expenseId,
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
