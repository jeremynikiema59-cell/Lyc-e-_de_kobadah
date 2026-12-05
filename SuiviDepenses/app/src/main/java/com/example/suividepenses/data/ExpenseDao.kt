package com.example.suividepenses.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    fun observeAll(): Flow<List<Expense>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses")
    fun observeTotal(): Flow<Double>

    @Query("SELECT * FROM expenses WHERE date >= :startOfMonth ORDER BY date DESC")
    fun observeAllForMonth(startOfMonth: Long): Flow<List<Expense>>

    @Query("SELECT COALESCE(SUM(amount), 0.0) FROM expenses WHERE date >= :startOfMonth")
    fun observeTotalForMonth(startOfMonth: Long): Flow<Double>

    @Insert
    suspend fun insert(expense: Expense)

    @Delete
    suspend fun delete(expense: Expense)
}
