package com.example.kitaabghar.database

import androidx.room.*
import com.example.kitaabghar.models.Book

@Dao
interface BookDao {

    @Insert
    fun insert(book: Book)

    @Delete
    fun delete(book: Book)

    @Query("SELECT * FROM Book")
    fun getAllBooks(): List<Book>
}