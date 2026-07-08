package edu.uopeople.bugsync.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "issues")
data class IssueEntity(
    @PrimaryKey
    val localId: String = UUID.randomUUID().toString(),

    val remoteId: Long? = null,

    val title: String,
    val description: String,
    val priority: IssuePriority,
    val status: IssueStatus,

    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),

    val syncStatus: String = "PENDING_CREATE",
    val retryCount: Int = 0,
    val lastError: String? = null
)
