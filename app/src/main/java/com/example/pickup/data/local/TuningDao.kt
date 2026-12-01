package com.example.pickup.data.local

// Reference: GenAi see prompt(s) (4) in report (AI_LOG.txt)

import androidx.room.Dao
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

// Adapted from NoteDao.kt (Lab 6/8). Flow re-emits when the table changes.
@Dao
interface TuningDao {
    // Every tuning, for the library list and dropdowns
    @Query("SELECT * FROM tunings ORDER BY id ASC")
    fun observeTunings(): Flow<List<TuningEntity>>

    // One tuning, for the detail screen
    @Query("SELECT * FROM tunings WHERE id = :tuningId")
    fun observeTuning(tuningId: Int): Flow<TuningEntity?>
}
