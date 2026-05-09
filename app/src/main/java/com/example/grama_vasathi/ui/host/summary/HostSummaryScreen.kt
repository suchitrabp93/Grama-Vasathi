package com.example.grama_vasathi.ui.host.summary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Publish
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_vasathi.ui.host.training.stepTitles
import com.example.grama_vasathi.ui.shared.ConfettiAnimation
import com.example.grama_vasathi.ui.shared.ScoreRing
import com.example.grama_vasathi.ui.shared.getScoreBadgeLabel
import com.example.grama_vasathi.ui.theme.GramaVasathiThemeExtended

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HostSummaryScreen(
    viewModel: HostSummaryViewModel = hiltViewModel(),
    onBackToWizard: () -> Unit,
    onBackToRoles: () -> Unit,
    onPublishFarmStay: () -> Unit
) {
    val completedCount by viewModel.completedCount.collectAsState()
    val totalCount by viewModel.totalCount.collectAsState()
    val allItems by viewModel.allItems.collectAsState()

    val score = if (totalCount > 0) (completedCount * 100) / totalCount else 0
    val canPublish = score >= 71
    val isStarHost = score >= 91
    val extColors = GramaVasathiThemeExtended.colors

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Readiness") },
                navigationIcon = {
                    IconButton(onClick = onBackToWizard) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = {
                    if (canPublish) {
                        onPublishFarmStay()
                    }
                },
                containerColor = if (canPublish) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (canPublish) MaterialTheme.colorScheme.onPrimary
                else MaterialTheme.colorScheme.onSurface.copy(alpha = 0.4f),
                icon = { Icon(Icons.Default.Publish, "Publish") },
                text = { Text("Publish My Farm-Stay") }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .background(MaterialTheme.colorScheme.background)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(24.dp))

                // Score Ring
                ScoreRing(score = score, size = 180.dp, strokeWidth = 14.dp)

                Spacer(modifier = Modifier.height(16.dp))

                // Badge
                Text(
                    text = getScoreBadgeLabel(score),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = com.example.grama_vasathi.ui.shared.getScoreBadgeColor(score, extColors)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "$completedCount of $totalCount items completed",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )

                if (!canPublish) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 24.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.error.copy(alpha = 0.1f)
                        )
                    ) {
                        Text(
                            text = "Complete more items to enable publishing (need 71% or higher)",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Step breakdown
                for (step in 1..5) {
                    val stepItems = allItems.filter { it.step == step }
                    val stepCompleted = stepItems.count { it.isCompleted }
                    val stepTotal = stepItems.size

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 4.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surface
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stepTitles[step - 1],
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    text = "$stepCompleted / $stepTotal completed",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                                )
                            }
                            Icon(
                                imageVector = if (stepCompleted == stepTotal) Icons.Default.Check
                                else Icons.Default.Close,
                                contentDescription = null,
                                modifier = Modifier.size(24.dp),
                                tint = if (stepCompleted == stepTotal)
                                    MaterialTheme.colorScheme.tertiary
                                else MaterialTheme.colorScheme.error.copy(alpha = 0.5f)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Back to wizard button
                Button(
                    onClick = onBackToWizard,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Text("Continue Training", modifier = Modifier.padding(vertical = 4.dp))
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Switch role button
                Button(
                    onClick = onBackToRoles,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                ) {
                    Text("Switch Role", modifier = Modifier.padding(vertical = 4.dp))
                }

                Spacer(modifier = Modifier.height(100.dp))
            }

            // Confetti overlay for Star Host
            if (isStarHost) {
                ConfettiAnimation(
                    trigger = true,
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}
