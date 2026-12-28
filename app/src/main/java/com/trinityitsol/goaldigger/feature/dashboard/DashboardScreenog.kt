package com.trinityitsol.goaldigger.feature.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue

private val Background = Color(0xFF101827)
private val SurfaceDark = Color(0xFF1E293B)
private val AccentGreen = Color(0xFF22C55E)
private val SecondaryText = Color(0xFF94A3B8)
private val MandatoryAmber = Color(0xFFF59E0B)





@Composable
fun DashboardScreen(
//    viewModel: DashboardViewModel = viewModel()
) {

    val context = androidx.compose.ui.platform.LocalContext.current

    val viewModel: DashboardViewModel = viewModel(
        factory = DashboardViewModelFactory(
            context.applicationContext
        )
    )

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val tasks = uiState.tasks
    val completedTasks = uiState.completedTaskIds
    val selectedFilter = uiState.selectedFilter

//    val tasks = sampleTasks

    // Parent owns the task completion state
//    var completedTasks by rememberSaveable {
//        mutableStateOf(setOf<Int>())
//    }
//
//    var selectedFilter by rememberSaveable {
//        mutableStateOf(TaskFilter.ALL)
//    }

    val filteredTasks = remember(tasks, completedTasks, selectedFilter) {
        when (selectedFilter) {
            TaskFilter.ALL -> tasks
            TaskFilter.COMPLETED -> tasks.filter { it.id in completedTasks }
            TaskFilter.PENDING -> tasks.filter { it.id !in completedTasks }
        }
    }

    // Calculate task statistics from full task list
    val completedCount = remember(tasks, completedTasks) {
        tasks.count { it.id in completedTasks }
    }

    val completedMinutes = remember(tasks, completedTasks) {
        tasks.filter { it.id in completedTasks }.sumOf { it.duration }
    }

    val dailyTargetMinutes = 180

    val progress = (completedMinutes.toFloat() / dailyTargetMinutes)
        .coerceIn(0f, 1f)

    Scaffold(
        containerColor = Background
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = innerPadding.calculateTopPadding() + 20.dp,
                bottom = innerPadding.calculateBottomPadding() + 20.dp
            ),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // 1. Dashboard Header
            item {
                Column {
                    Text(
                        text = "GOAL DIGGER",
                        color = AccentGreen,
                        fontSize = 13.sp
                    )
                    Text(
                        text = "Let's make progress!",
                        color = Color.White,
                        fontSize = 25.sp
                    )
                    Text(
                        text = "Your daily learning journey starts here.",
                        color = SecondaryText,
                        fontSize = 13.sp
                    )
                }
            }

            // 2. Statistics
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatCard(
                        title = "Study Time",
                        value = "${completedMinutes}m",
                        modifier = Modifier.weight(1f)
                    )
                    StatCard(
                        title = "Tasks Done",
                        value = "$completedCount/${tasks.size}",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // 3. Daily Progress
            item {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = SurfaceDark
                    ),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Daily Progress",
                            color = Color.White,
                            fontSize = 18.sp
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "$completedMinutes / $dailyTargetMinutes minutes",
                                color = SecondaryText
                            )
                            Text(
                                text = "${(progress * 100).toInt()}%",
                                color = AccentGreen
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(9.dp)
                                .background(
                                    Color(0xFF334155),
                                    RoundedCornerShape(20.dp)
                                )
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth(progress)
                                    .height(9.dp)
                                    .background(
                                        AccentGreen,
                                        RoundedCornerShape(20.dp)
                                    )
                            )
                        }
                    }
                }
            }

            // 4. Task Section Header + Filter Chips
            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = "Today's Tasks",
                        color = Color.White,
                        fontSize = 20.sp
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        TaskFilter.entries.forEach { filter ->
                            FilterChip(
                                selected = selectedFilter == filter,
                                onClick = {
                                    viewModel.updateFilter(filter) },
                                label = {
                                    Text(
                                        text = filter.label,
                                        fontSize = 12.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    containerColor = SurfaceDark,
                                    labelColor = SecondaryText,
                                    selectedContainerColor = AccentGreen.copy(alpha = 0.2f),
                                    selectedLabelColor = AccentGreen
                                ),
                                border = FilterChipDefaults.filterChipBorder(
                                    enabled = true,
                                    selected = selectedFilter == filter,
                                    borderColor = Color.Transparent,
                                    selectedBorderColor = AccentGreen.copy(alpha = 0.5f)
                                )
                            )
                        }
                    }
                }
            }

            // 5. Lazy Task List (filtered)
            if (filteredTasks.isEmpty()) {
                item {
                    Text(
                        text = when (selectedFilter) {
                            TaskFilter.COMPLETED -> "No completed tasks yet."
                            TaskFilter.PENDING -> "All tasks completed! Great job."
                            TaskFilter.ALL -> "No tasks available."
                        },
                        color = SecondaryText,
                        fontSize = 13.sp,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        textAlign = TextAlign.Center
                    )
                }
            } else {
                items(
                    items = filteredTasks,
                    key = { task -> task.id }
                ) { task ->
                    TaskItem(
                        task = task,
                        checked = task.id in completedTasks,
                        onCheckedChange = { viewModel.toggleTask(task.id)
                        }
                    )
                }
            }

            // 6. Footer
            item {
                Text(
                    text = "Small progress every day.",
                    color = SecondaryText,
                    fontSize = 12.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = SurfaceDark
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = title,
                color = SecondaryText,
                fontSize = 12.sp
            )
            Text(
                text = value,
                color = AccentGreen,
                fontSize = 25.sp
            )
        }
    }
}

@Composable
private fun TaskItem(
    task: DashboardTask,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    val badgeColor = if (task.mandatory) MandatoryAmber else SecondaryText

    Card(
        colors = CardDefaults.cardColors(
            containerColor = SurfaceDark
        ),
        shape = RoundedCornerShape(14.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = CheckboxDefaults.colors(
                    checkedColor = AccentGreen,
                    uncheckedColor = SecondaryText
                )
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = task.title,
                    color = if (checked) SecondaryText else Color.White,
                    fontSize = 14.sp
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = task.course,
                        color = AccentGreen,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .background(
                                color = AccentGreen.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(6.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )

                    Text(
                        text = "${task.duration} min",
                        color = SecondaryText,
                        fontSize = 11.sp
                    )
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = task.category,
                        color = SecondaryText,
                        fontSize = 12.sp
                    )

                    Text(
                        text = if (task.mandatory) "Mandatory" else "Optional",
                        color = badgeColor,
                        fontSize = 11.sp,
                        modifier = Modifier
                            .background(
                                color = badgeColor.copy(alpha = 0.14f),
                                shape = RoundedCornerShape(6.dp)
                            )
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}