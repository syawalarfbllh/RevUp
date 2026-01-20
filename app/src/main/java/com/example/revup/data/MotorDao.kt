package com.example.revup.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface MotorDao {
    @Query("SELECT * FROM motor_table ORDER BY id DESC")
    fun getAllMotors(): Flow<List<MotorEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMotor(motor: MotorEntity)

    @Update
    suspend fun updateMotor(motor: MotorEntity)

    @Delete
    suspend fun deleteMotor(motor: MotorEntity)

    @Query("UPDATE motor_table SET isFavorite = :isFavorite WHERE id = :id")
    suspend fun updateFavoriteStatus(id: Int, isFavorite: Boolean)

    @Query("SELECT * FROM motor_table WHERE isFavorite = 1 ORDER BY id DESC")
    fun getFavoriteMotors(): Flow<List<MotorEntity>>
}