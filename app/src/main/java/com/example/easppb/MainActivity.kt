package com.example.easppb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.easppb.ui.navigation.AppNavigation
import com.example.easppb.ui.theme.EASPPBTheme
import com.example.easppb.ui.viewmodel.MemberViewModel
import com.example.easppb.ui.viewmodel.MemberViewModelFactory
import com.example.easppb.ui.viewmodel.TransactionViewModel
import com.example.easppb.ui.viewmodel.TransactionViewModelFactory

class MainActivity : ComponentActivity() {

    private val memberViewModel: MemberViewModel by viewModels {
        MemberViewModelFactory((application as CoffeeBlissApp).memberRepository)
    }

    private val transactionViewModel: TransactionViewModel by viewModels {
        TransactionViewModelFactory(
            (application as CoffeeBlissApp).memberRepository,
            (application as CoffeeBlissApp).transactionRepository
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EASPPBTheme {
                AppNavigation(
                    memberViewModel = memberViewModel,
                    transactionViewModel = transactionViewModel
                )
            }
        }
    }
}
