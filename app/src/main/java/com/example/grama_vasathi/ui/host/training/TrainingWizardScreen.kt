package com.example.grama_vasathi.ui.host.training

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_vasathi.domain.model.ChecklistItem

val stepTitles = listOf(
    "Room Readiness",
    "Water & Hygiene",
    "Food Service",
    "Farm Experiences",
    "Hospitality Attitude"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TrainingWizardScreen(
    viewModel: TrainingViewModel = hiltViewModel(),
    onFinished: () -> Unit,
    onBack: () -> Unit
) {
    val currentStep by viewModel.currentStep.collectAsState()
    val allItems by viewModel.allItems.collectAsState()
    val completedCount by viewModel.completedCount.collectAsState()
    val totalCount by viewModel.totalCount.collectAsState()
    val step4Completed by viewModel.step4CompletedCount.collectAsState()

    val score = if (totalCount > 0) (completedCount * 100) / totalCount else 0
    val stepItems = viewModel.getItemsForStep(currentStep, allItems)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Host Training") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                ),
                actions = {
                    Text(
                        text = "Score: $score%",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(end = 16.dp)
                    )
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            // Stepper indicator
            StepperIndicator(
                currentStep = currentStep,
                totalSteps = 5,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                allItems = allItems,
                onStepClick = { viewModel.goToStep(it) }
            )

            // Step title
            Text(
                text = "Step $currentStep: ${stepTitles[currentStep - 1]}",
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(horizontal = 24.dp, vertical = 8.dp)
            )

            if (currentStep == 4) {
                Text(
                    text = "Select at least 3 experiences to proceed",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "$step4Completed of 3 minimum selected",
                    style = MaterialTheme.typography.labelMedium,
                    color = if (step4Completed >= 3) MaterialTheme.colorScheme.tertiary
                    else MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Checklist items
            AnimatedContent(
                targetState = currentStep,
                transitionSpec = {
                    if (targetState > initialState) {
                        slideInHorizontally { it } + fadeIn() togetherWith
                                slideOutHorizontally { -it } + fadeOut()
                    } else {
                        slideInHorizontally { -it } + fadeIn() togetherWith
                                slideOutHorizontally { it } + fadeOut()
                    }
                },
                label = "stepContent",
                modifier = Modifier.weight(1f)
            ) { step ->
                val items = viewModel.getItemsForStep(step, allItems)
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        ChecklistItemCard(
                            item = item,
                            onToggle = { viewModel.toggleItem(item) }
                        )
                    }
                    item { Spacer(Modifier.height(8.dp)) }
                }
            }

            // Navigation buttons
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentStep > 1) {
                    OutlinedButton(
                        onClick = { viewModel.previousStep() },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Text("Previous")
                    }
                }

                if (currentStep < 5) {
                    val canProceed = if (currentStep == 4) step4Completed >= 3 else true
                    Button(
                        onClick = { viewModel.nextStep() },
                        modifier = Modifier.weight(1f),
                        enabled = canProceed,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.primary
                        )
                    ) {
                        Text("Next")
                    }
                } else {
                    Button(
                        onClick = onFinished,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = MaterialTheme.colorScheme.tertiary
                        )
                    ) {
                        Text("View Summary", color = MaterialTheme.colorScheme.onPrimary)
                    }
                }
            }
        }
    }
}

@Composable
private fun StepperIndicator(
    currentStep: Int,
    totalSteps: Int,
    allItems: List<ChecklistItem>,
    modifier: Modifier = Modifier,
    onStepClick: (Int) -> Unit
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        for (step in 1..totalSteps) {
            val stepItems = allItems.filter { it.step == step }
            val allComplete = stepItems.isNotEmpty() && stepItems.all { it.isCompleted }
            val isActive = step == currentStep
            val isPast = step < currentStep

            val bgColor by animateColorAsState(
                targetValue = when {
                    allComplete -> MaterialTheme.colorScheme.tertiary
                    isActive -> MaterialTheme.colorScheme.primary
                    isPast -> MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                    else -> MaterialTheme.colorScheme.surfaceVariant
                },
                label = "stepBg"
            )
            val contentColor by animateColorAsState(
                targetValue = when {
                    allComplete || isActive || isPast -> MaterialTheme.colorScheme.onPrimary
                    else -> MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                },
                label = "stepContent"
            )

            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(bgColor)
                    .clickable { onStepClick(step) },
                contentAlignment = Alignment.Center
            ) {
                if (allComplete) {
                    Icon(
                        Icons.Default.Check,
                        contentDescription = "Complete",
                        modifier = Modifier.size(18.dp),
                        tint = contentColor
                    )
                } else {
                    Text(
                        text = "$step",
                        style = MaterialTheme.typography.labelMedium,
                        color = contentColor,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            if (step < totalSteps) {
                val lineColor by animateColorAsState(
                    targetValue = if (step < currentStep || allComplete)
                        MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.outline,
                    label = "lineColor"
                )
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(2.dp)
                        .background(lineColor)
                )
            }
        }
    }
}

@Composable
private fun ChecklistItemCard(
    item: ChecklistItem,
    onToggle: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = if (item.isCompleted)
            MaterialTheme.colorScheme.tertiary.copy(alpha = 0.08f)
        else MaterialTheme.colorScheme.surface,
        animationSpec = spring(stiffness = Spring.StiffnessMedium),
        label = "itemBg"
    )

    Card(
        onClick = onToggle,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = if (item.isCompleted) Icons.Default.CheckCircle
                else Icons.Default.RadioButtonUnchecked,
                contentDescription = if (item.isCompleted) "Completed" else "Not completed",
                modifier = Modifier.size(28.dp),
                tint = if (item.isCompleted) MaterialTheme.colorScheme.tertiary
                else MaterialTheme.colorScheme.outline
            )
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = item.labelEnglish,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
