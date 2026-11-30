package com.juliaduran.calculadoraav2.data.local

import androidx.room.*
import kotlinx.coroutines.flow.Flow
@Entity(tableName = "measurements")
data class BmiEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0, val weight: Double, val height: Double, val bmi: Double, val createdAt: Long = System.currentTimeMillis())
@Dao interface BmiDao {
 @Query("SELECT * FROM measurements ORDER BY createdAt DESC, id DESC") fun observe(): Flow<List<BmiEntity>>
 @Insert suspend fun insert(item: BmiEntity)
 @Delete suspend fun delete(item: BmiEntity)
}
@Database(entities = [BmiEntity::class], version = 1, exportSchema = false)
abstract class BmiDatabase : RoomDatabase() { abstract fun dao(): BmiDao }
