package com.example.grama_vasathi.ui.host.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.grama_vasathi.ui.shared.ActivityChip
import com.example.grama_vasathi.ui.shared.ScoreRing

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HostProfileScreen(
    viewModel: HostProfileViewModel = hiltViewModel(),
    onPublished: () -> Unit,
    onBack: () -> Unit
) {
    val farmName by viewModel.farmName.collectAsState()
    val hostName by viewModel.hostName.collectAsState()
    val district by viewModel.district.collectAsState()
    val village by viewModel.village.collectAsState()
    val about by viewModel.about.collectAsState()
    val nightlyRate by viewModel.nightlyRate.collectAsState()
    val selectedActivities by viewModel.selectedActivities.collectAsState()
    val selectedAmenities by viewModel.selectedAmenities.collectAsState()
    val isSaving by viewModel.isSaving.collectAsState()
    val score by viewModel.readinessScore.collectAsState()

    val textFieldColors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = MaterialTheme.colorScheme.surface,
        unfocusedContainerColor = MaterialTheme.colorScheme.surface
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Build Your Farm-Stay") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Readiness score badge
            Card(
                modifier = Modifier.fillMaxWidth(),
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
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ScoreRing(score = score, size = 64.dp, strokeWidth = 7.dp, animated = false)
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(
                            text = "Your Readiness Score",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "This score will be visible to guests",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- FORM FIELDS ---

            SectionLabel("Farm-Stay Name")
            OutlinedTextField(
                value = farmName,
                onValueChange = { viewModel.updateFarmName(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. Green Valley Farm Stay") },
                shape = RoundedCornerShape(14.dp),
                colors = textFieldColors,
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            SectionLabel("Host Name")
            OutlinedTextField(
                value = hostName,
                onValueChange = { viewModel.updateHostName(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Your full name") },
                shape = RoundedCornerShape(14.dp),
                colors = textFieldColors,
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // District dropdown
            SectionLabel("District")
            var districtExpanded by remember { mutableStateOf(false) }
            ExposedDropdownMenuBox(
                expanded = districtExpanded,
                onExpandedChange = { districtExpanded = it }
            ) {
                OutlinedTextField(
                    value = district,
                    onValueChange = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    readOnly = true,
                    placeholder = { Text("Select district") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = districtExpanded) },
                    shape = RoundedCornerShape(14.dp),
                    colors = textFieldColors
                )
                ExposedDropdownMenu(
                    expanded = districtExpanded,
                    onDismissRequest = { districtExpanded = false }
                ) {
                    HostProfileViewModel.allDistricts.forEach { d ->
                        DropdownMenuItem(
                            text = { Text(d) },
                            onClick = {
                                viewModel.updateDistrict(d)
                                districtExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            SectionLabel("Village / Town")
            OutlinedTextField(
                value = village,
                onValueChange = { viewModel.updateVillage(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. Hunsur") },
                shape = RoundedCornerShape(14.dp),
                colors = textFieldColors,
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            SectionLabel("About Your Farm")
            OutlinedTextField(
                value = about,
                onValueChange = { viewModel.updateAbout(it) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                placeholder = { Text("Describe your farm, surroundings, and what makes it special...") },
                shape = RoundedCornerShape(14.dp),
                colors = textFieldColors,
                maxLines = 5
            )

            Spacer(modifier = Modifier.height(16.dp))

            SectionLabel("Nightly Rate")
            OutlinedTextField(
                value = nightlyRate,
                onValueChange = { viewModel.updateNightlyRate(it) },
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("e.g. 1500") },
                leadingIcon = {
                    Icon(Icons.Default.CurrencyRupee, contentDescription = null,
                        modifier = Modifier.size(20.dp))
                },
                suffix = { Text("per night") },
                shape = RoundedCornerShape(14.dp),
                colors = textFieldColors,
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Activities
            SectionLabel("Activities You Offer")
            Text(
                text = "Select activities guests can enjoy at your farm",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HostProfileViewModel.allActivities.forEach { activity ->
                    ActivityChip(
                        label = activity,
                        selected = activity in selectedActivities,
                        onClick = { viewModel.toggleActivity(activity) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Amenities
            SectionLabel("Amenities Provided")
            Text(
                text = "What facilities do you offer to guests",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
            )
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                HostProfileViewModel.allAmenities.forEach { amenity ->
                    ActivityChip(
                        label = amenity,
                        selected = amenity in selectedAmenities,
                        onClick = { viewModel.toggleAmenity(amenity) },
                        showIcon = false
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Publish button
            Button(
                onClick = { viewModel.publishFarmStay(onPublished) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                enabled = viewModel.isFormValid() && !isSaving,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.tertiary,
                    disabledContainerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Icon(Icons.Default.Check, "Publish", modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (isSaving) "Publishing..." else "Publish Farm-Stay",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            if (!viewModel.isFormValid()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Fill in all required fields and select at least one activity",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.error.copy(alpha = 0.7f)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleMedium.copy(
            fontWeight = FontWeight.SemiBold
        ),
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(bottom = 6.dp)
    )
}
