package com.example.microfinanciera.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.microfinanciera.features.menu.ui.AdvisorMenuScreen
import com.example.microfinanciera.features.auth.ui.LoginScreen
import com.example.microfinanciera.features.auth.ui.RegisterScreen
import com.example.microfinanciera.features.clients.ui.ClientDetailScreen
import com.example.microfinanciera.features.clients.ui.ClientsListScreen
import com.example.microfinanciera.features.loans.ui.LoanDetailScreen
import com.example.microfinanciera.features.loans.ui.LoanFormScreen
import com.example.microfinanciera.features.payments.ui.PaymentsListScreen
import com.example.microfinanciera.features.tasks.ui.TaskDetailScreen
import com.example.microfinanciera.features.tasks.ui.TasksScreen
import com.example.microfinanciera.features.reports.ui.ReportsScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Destinations.LOGIN) {
        composable(Destinations.MENU) { AdvisorMenuScreen(onNavigate = { navController.navigate(it) }) }
        composable(Destinations.LOGIN) {
            LoginScreen(
                onLogin = { _, _ ->
                    navController.navigate(Destinations.MENU) {
                        popUpTo(Destinations.LOGIN) { inclusive = true }
                    }
                },
                onGoRegister = { navController.navigate(Destinations.REGISTER) }
            )
        }
        composable(Destinations.REGISTER) {
            RegisterScreen(
                onBack = { navController.popBackStack() },
                onRegister = { _, _, _ -> navController.popBackStack() }
            )
        }
        composable(Destinations.CLIENTS_LIST) { ClientsListScreen(onOpenDetail = { navController.navigate(Destinations.CLIENT_DETAIL) }) }
        composable(Destinations.CLIENT_DETAIL) { ClientDetailScreen() }
        composable(Destinations.LOAN_FORM) { LoanFormScreen(onSaved = { navController.navigate(Destinations.LOAN_DETAIL) }) }
        composable(Destinations.LOAN_DETAIL) { LoanDetailScreen() }
        composable(Destinations.PAYMENTS_LIST) { PaymentsListScreen() }
        composable(Destinations.TASKS_LIST) { TasksScreen(onOpenDetail = { navController.navigate(Destinations.TASK_DETAIL) }) }
        composable(Destinations.TASK_DETAIL) { TaskDetailScreen() }
        composable(Destinations.REPORTS) { ReportsScreen() }
    }
}
