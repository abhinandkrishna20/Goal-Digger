package com.trinityitsol.goaldigger.data.local




import android.content.Context
import androidx.room.Room
import com.trinityitsol.goaldigger.data.local.database.GoalDiggerDatabase


object DatabaseProvider {

    @Volatile
    private var INSTANCE: GoalDiggerDatabase? = null

    fun getDatabase(context: Context): GoalDiggerDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                GoalDiggerDatabase::class.java,
                "goal_digger_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}
