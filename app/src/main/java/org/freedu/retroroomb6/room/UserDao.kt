package org.freedu.retroroomb6.room

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import org.freedu.retroroomb6.shared.User

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(users: List<User>)   // ✅ accepts list

    @Query("DELETE FROM users")
    suspend fun clearAll()
}

