package com.trinityitsol.goaldigger.feature.dashboard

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

import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

private val Background = Color(0xFF101827)
private val SurfaceDark = Color(0xFF1E293B)
private val AccentGreen = Color(0xFF22C55E)
private val SecondaryText = Color(0xFF94A3B8)

private data class DashboardTask(
    val id: Int,
    val title: String,
    val course: String,
    val duration: Int,
    val mandatory: Boolean
)

@Composable
fun DashboardScreen() {

    val tasks = listOf(
        DashboardTask(
            1, "Compose fundamentals",
            "Android", 36, true
        ),
        DashboardTask(
            2, "Rust – Structs and Enums",
            "Rust-Basics", 36, true
        ),

        DashboardTask(
            3, "Rust ownership",
            "Rust", 36, true
        ),
        DashboardTask(
            4, "TCP/IP fundamentals",
            "Networking", 36, true
        ),
        DashboardTask(
            5, "React state management",
            "MERN", 36, true
        ),
        DashboardTask(6,"Database","SQLite" ,15,false)
        , DashboardTask(7,"Tailwind CSS Review","UI/UX",10,false),
        DashboardTask(8,"GUPI - History","Technology Updates",10,true)



    )

    var completedTasks by rememberSaveable {
        mutableStateOf(setOf<Int>())
    }

    val completedCount = tasks.count {
        it.id in completedTasks
    }

    val dailyTargetMinutes = 180


    val completedMinutes = tasks
        .filter { it.id in completedTasks }
        .sumOf { it.duration }
    val progress = (
            completedMinutes.toFloat() / dailyTargetMinutes
            ).coerceIn(0f, 1f)

    Scaffold(
        containerColor = Background
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(Background)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {

            // Header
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

            // Statistics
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

            // Daily Progress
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
                            text = "$completedMinutes / 180 minutes",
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

            // Daily Tasks
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Text(
                    text = "Today's Tasks",
                    color = Color.White,
                    fontSize = 20.sp
                )

                tasks.forEach { task ->

                    TaskItem(
                        task = task,
                        checked = task.id in completedTasks,
                        onCheckedChange = { checked ->

                            completedTasks =
                                if (checked) {
                                    completedTasks + task.id
                                } else {
                                    completedTasks - task.id
                                }
                        }
                    )
                }
            }

//            Spacer(modifier = Modifier.weight(1f))

            Text(
                text = "Small progress every day.",
                color = SecondaryText,
                fontSize = 12.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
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

    Card(
        colors = CardDefaults.cardColors(
            containerColor = SurfaceDark
        ),
        shape = RoundedCornerShape(14.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 6.dp)
            ) {

                Text(
                    text = task.title,
                    color = if (checked) SecondaryText
                    else Color.White,
                    fontSize = 14.sp
                )

                Text(
                    text = "${task.course} • ${task.duration} min",
                    color = SecondaryText,
                    fontSize = 11.sp
                )
            }
        }
    }
}
