package com.trinityitsol.goaldigger.feature.task


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun AddTaskScreen() {

    // Get application context
    val context = LocalContext.current

    // Create ViewModel using our custom factory
    val viewModel: AddTaskViewModel = viewModel(
        factory = AddTaskViewModelFactory(
            context.applicationContext
        )
    )

    // Observe ViewModel state
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),

            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            // Screen heading
            Text(
                text = "Create New Task"
            )

            Text(
                text = "Add a new learning task to your plan."
            )

            // Task title
            OutlinedTextField(
                value = uiState.title,
                onValueChange = viewModel::updateTitle,
                label = {
                    Text("Task Title")
                },
                placeholder = {
                    Text("Enter task title")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Course
            OutlinedTextField(
                value = uiState.course,
                onValueChange = viewModel::updateCourse,
                label = {
                    Text("Course")
                },
                placeholder = {
                    Text("e.g. Android, MERN, Rust")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Duration
            OutlinedTextField(
                value = uiState.duration,
                onValueChange = viewModel::updateDuration,
                label = {
                    Text("Duration (minutes)")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Category
            OutlinedTextField(
                value = uiState.category,
                onValueChange = viewModel::updateCategory,
                label = {
                    Text("Category")
                },
                placeholder = {
                    Text("e.g. Programming")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Mandatory checkbox
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Checkbox(
                    checked = uiState.mandatory,
                    onCheckedChange = viewModel::updateMandatory
                )

                Text(
                    text = "Mandatory Task"
                )
            }

            // Validation error
            uiState.errorMessage?.let { error ->

                Text(
                    text = error,
                    color = androidx.compose.ui.graphics.Color.Red
                )
            }

            // Success message
            if (uiState.isTaskSaved) {

                Text(
                    text = "Task saved successfully!",
                    color = androidx.compose.ui.graphics.Color(0xFF16A34A)
                )
            }

            Spacer(
                modifier = Modifier.height(8.dp)
            )

            // Save button
            Button(
                onClick = {
                    viewModel.saveTask()
                },
                enabled = !uiState.isSaving,
                modifier = Modifier.fillMaxWidth()
            ) {

                Text(
                    text = if (uiState.isSaving) {
                        "Saving..."
                    } else {
                        "Save Task"
                    }
                )
            }
        }
    }
}
