package edu.uopeople.bugsync.data.local

import androidx.room.TypeConverter

class IssueTypeConverters {

    @TypeConverter
    fun fromPriority(priority: IssuePriority): String {
        return priority.name
    }

    @TypeConverter
    fun  toPriority(priority: String): IssuePriority {
        return IssuePriority.valueOf(priority)
    }

    @TypeConverter
    fun fromStatus(status: IssueStatus): String {
        return status.name
    }

    @TypeConverter
    fun toStatus(status: String): IssueStatus {
        return IssueStatus.valueOf(status)
    }
}