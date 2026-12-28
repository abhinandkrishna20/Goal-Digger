package com.trinityitsol.goaldigger.feature.dashboard

//enum class TaskFilter ( val label: String){
//    All("All"),
//    COMPLETED("Completed"),
//    PENDING("Pending")
//}
//data class DashboardTask(
//    val id: Int,
//    val title: String,
//    val course: String,
//    val duration: Int,
//    val mandatory: Boolean,
//    val category: String
//)
//





enum class TaskFilter(val label: String) {
    ALL("All"),
    COMPLETED("Completed"),
    PENDING("Pending")
}

data class DashboardTask(
    val id: Int,
    val title: String,
    val course: String,
    val duration: Int,
    val mandatory: Boolean,
    val category: String
)

//data class DashboardUiState(
//
//    val tasks: List<DashboardTask> = emptyList(),
//
//    val completedTaskIds: Set<Int> = emptySet(),
//
//    val selectedFilter: TaskFilter = TaskFilter.ALL,
//
//    val dailyTargetMinutes: Int = 180,
//
//    val isLoading: Boolean = false
//
//)
data class DashboardUiState(
    val tasks: List<DashboardTask> = emptyList(),
    val completedTaskIds: Set<Int> = emptySet(),
    val selectedFilter: TaskFilter = TaskFilter.ALL,
    val dailyTargetMinutes: Int = 180,
    val isLoading: Boolean = false
)
