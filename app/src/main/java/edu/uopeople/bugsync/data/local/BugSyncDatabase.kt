package edu.uopeople.bugsync.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [IssueEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(IssueTypeConverters::class)
abstract class BugSyncDatabase : RoomDatabase() {
    abstract fun issueDao(): IssueDao
}