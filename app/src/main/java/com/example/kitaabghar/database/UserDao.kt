package com.example.kitaabghar.database

import androidx.room.*
import com.example.kitaabghar.models.User

@Dao
interface UserDao {

    @Insert
    fun insert(user: User)

    @Query("SELECT * FROM User WHERE username = :u AND password = :p")
    fun login(u: String, p: String): User?

    @Query("SELECT * FROM User")
    fun getAll(): List<User>

    @Query("SELECT * FROM User WHERE id = :id")
    fun getUserById(id: Int): User?

    @Update
    fun update(user: User)
}