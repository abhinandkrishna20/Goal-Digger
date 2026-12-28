package com.trinityitsol.goaldigger.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.trinityitsol.goaldigger.data.local.dao.TaskDao
import com.trinityitsol.goaldigger.data.local.entity.TaskEntity

@Database(entities = [TaskEntity::class],
    version = 1,
    exportSchema = false

)
abstract class GoalDiggerDatabase : RoomDatabase(){
    abstract fun taskDao() : TaskDao
}