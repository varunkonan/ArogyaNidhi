package com.example.arogyanidhi.ui.eligibility

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EligibilityScreen(
    viewModel: EligibilityViewModel,
    onNavigateBack: () -> Unit
) {
    val eligibilityData by viewModel.eligibilityData.collectAsState()
    val eligibleSchemes by viewModel.eligibleSchemes.collectAsState()
    var currentStep by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eligibility Checker") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            if (eligibleSchemes.isEmpty()) {
                when (currentStep) {
                    0 -> {
                        Text("Step 1: Financial Information", style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        OutlinedTextField(
                            value = if (eligibilityData.income == 0.0) "" else eligibilityData.income.toString(),
                            onValueChange = { viewModel.updateIncome(it.toDoubleOrNull() ?: 0.0) },
                            label = { Text("Annual Income") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = { currentStep = 1 },
                            modifier = Modifier.fillMaxWidth()
                        ) { Text("Next") }
                    }
                    1 -> {
                        Text("Step 2: BPL Status", style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Checkbox(
                                checked = eligibilityData.isBpl,
                                onCheckedChange = { viewModel.updateBpl(it) }
                            )
                            Text("Do you have a BPL Card?")
                        }
                        
                        if (eligibilityData.isBpl) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text("Select BPL Card Type:", style = MaterialTheme.typography.titleMedium)
                            val bplTypes = listOf(
                                "Antyodaya Anna Yojana (AAY)",
                                "Priority Household (PHH)",
                                "State-Specific BPL Cards"
                            )
                            bplTypes.forEach { type ->
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                ) {
                                    RadioButton(
                                        selected = eligibilityData.bplCardType == type,
                                        onClick = { viewModel.updateBplCardType(type) }
                                    )
                                    Text(type)
                                }
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(onClick = { currentStep = 0 }) { Text("Back") }
                            Button(onClick = { currentStep = 2 }) { Text("Next") }
                        }
                    }
                    2 -> {
                        Text("Step 3: Professional Information", style = MaterialTheme.typography.titleLarge)
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text("Select Occupation:", style = MaterialTheme.typography.titleMedium)
                        val occupations = listOf("Farmer", "Labour", "Self employee", "Business")
                        occupations.forEach { occ ->
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(vertical = 4.dp)
                            ) {
                                RadioButton(
                                    selected = eligibilityData.occupation == occ,
                                    onClick = { viewModel.updateOccupation(occ) }
                                )
                                Text(occ)
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Button(onClick = { currentStep = 1 }) { Text("Back") }
                            Button(onClick = { 
                                viewModel.checkEligibility()
                            }) { Text("Check Eligibility") }
                        }
                    }
                }
            } else {
                Text("Eligible Schemes", style = MaterialTheme.typography.titleLarge)
                Spacer(modifier = Modifier.height(16.dp))
                LazyColumn(modifier = Modifier.weight(1f)) {
                    items(eligibleSchemes) { scheme ->
                        Card(modifier = Modifier.padding(vertical = 8.dp).fillMaxWidth()) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(text = scheme.name, style = MaterialTheme.typography.titleMedium)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = scheme.description, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { 
                        onNavigateBack()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) { Text("Finish") }
            }
        }
    }
}
