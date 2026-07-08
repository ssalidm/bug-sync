package edu.uopeople.bugsync.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface IssueDao {

    @Query("SELECT * FROM issues ORDER BY createdAt DESC")
    fun observeAllIssues(): Flow<List<IssueEntity>>

    @Query("SELECT * FROM issues WHERE localId = :localId")
    suspend fun getIssuesById(localId: String): IssueEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertIssue(issue: IssueEntity)

    @Update
    suspend fun updateIssue(issue: IssueEntity)

    @Delete
    suspend fun deleteIssue(issue: IssueEntity)

    @Query("SELECT * FROM issues WHERE syncStatus != 'SYNCED'")
    suspend fun getPendingSyncIssues(): List<IssueEntity>
}