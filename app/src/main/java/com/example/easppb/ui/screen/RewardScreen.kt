package com.example.easppb.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocalCafe
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.easppb.ui.viewmodel.MemberViewModel
import com.example.easppb.ui.viewmodel.TransactionViewModel

private data class Reward(val name: String, val pointCost: Int, val description: String)

private val rewards = listOf(
    Reward("Espresso", 50, "1 cup espresso segar"),
    Reward("Cappuccino", 100, "1 cup cappuccino lembut"),
    Reward("Latte", 150, "1 cup latte creamy")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RewardScreen(
    navController: NavController,
    memberViewModel: MemberViewModel,
    transactionViewModel: TransactionViewModel,
    memberId: Int
) {
    val member by memberViewModel.getMemberFlow(memberId).collectAsState(initial = null)
    val result by transactionViewModel.operationResult.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(result) {
        if (result != null) {
            snackbarHostState.showSnackbar(result!!)
            transactionViewModel.clearResult()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tukar Reward", color = Color.White, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            member?.let { m ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column {
                            Text(
                                text = m.name,
                                fontWeight = FontWeight.Bold,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = m.level,
                                style = MaterialTheme.typography.bodySmall,
                                color = when (m.level) {
                                    "Gold" -> Color(0xFFC78B1C)
                                    "Silver" -> Color(0xFF757575)
                                    else -> MaterialTheme.colorScheme.primary
                                }
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "${m.points}",
                                fontWeight = FontWeight.Bold,
                                fontSize = 28.sp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "poin tersedia",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Pilih Reward",
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(bottom = 12.dp)
                )

                rewards.forEach { reward ->
                    val canRedeem = m.points >= reward.pointCost
                    RewardCard(
                        reward = reward,
                        canRedeem = canRedeem,
                        onRedeem = {
                            transactionViewModel.redeemReward(
                                memberId = m.id,
                                currentPoints = m.points,
                                rewardName = reward.name,
                                pointCost = reward.pointCost,
                                onDone = {}
                            )
                        }
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
private fun RewardCard(reward: Reward, canRedeem: Boolean, onRedeem: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (canRedeem) MaterialTheme.colorScheme.surface
            else MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (canRedeem) Color(0xFFFFF3E0) else Color(0xFFF5F5F5)
                ),
                modifier = Modifier.size(60.dp)
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Icon(
                        Icons.Default.LocalCafe,
                        contentDescription = null,
                        tint = if (canRedeem) Color(0xFFC78B1C) else Color(0xFFBDBDBD),
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 12.dp)
            ) {
                Text(
                    text = reward.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(
                    text = reward.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = "${reward.pointCost} poin",
                    fontWeight = FontWeight.SemiBold,
                    color = if (canRedeem) Color(0xFFC78B1C) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            Button(
                onClick = onRedeem,
                enabled = canRedeem,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFC78B1C),
                    disabledContainerColor = Color(0xFFBDBDBD)
                )
            ) {
                Text("Redeem", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
