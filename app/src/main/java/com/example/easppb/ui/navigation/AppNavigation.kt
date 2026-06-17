package com.example.easppb.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.easppb.ui.screen.AddMemberScreen
import com.example.easppb.ui.screen.AddTransactionScreen
import com.example.easppb.ui.screen.HomeScreen
import com.example.easppb.ui.screen.MemberCardScreen
import com.example.easppb.ui.screen.MemberDetailScreen
import com.example.easppb.ui.screen.RewardScreen
import com.example.easppb.ui.screen.SplashScreen
import com.example.easppb.ui.screen.TransactionHistoryScreen
import com.example.easppb.ui.viewmodel.MemberViewModel
import com.example.easppb.ui.viewmodel.TransactionViewModel

@Composable
fun AppNavigation(
    memberViewModel: MemberViewModel,
    transactionViewModel: TransactionViewModel
) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("home") {
            HomeScreen(navController, memberViewModel)
        }

        composable("add_member") {
            AddMemberScreen(navController, memberViewModel)
        }

        composable(
            route = "member_detail/{memberId}",
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            MemberDetailScreen(navController, memberViewModel, memberId)
        }

        composable(
            route = "member_card/{memberId}",
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            MemberCardScreen(navController, memberViewModel, memberId)
        }

        composable(
            route = "add_transaction/{memberId}",
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            AddTransactionScreen(navController, memberViewModel, transactionViewModel, memberId)
        }

        composable(
            route = "transaction_history/{memberId}",
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            TransactionHistoryScreen(navController, transactionViewModel, memberId)
        }

        composable(
            route = "reward/{memberId}",
            arguments = listOf(navArgument("memberId") { type = NavType.IntType })
        ) { backStackEntry ->
            val memberId = backStackEntry.arguments?.getInt("memberId") ?: return@composable
            RewardScreen(navController, memberViewModel, transactionViewModel, memberId)
        }
    }
}
