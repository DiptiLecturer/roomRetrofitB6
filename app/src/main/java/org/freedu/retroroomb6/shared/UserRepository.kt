package org.freedu.retroroomb6.shared

import org.freedu.retroroomb6.retrofit.ApiClient
import org.freedu.retroroomb6.room.AppDatabase

class UserRepository(private val db: AppDatabase) {

    private val api = ApiClient.api

    suspend fun getUsers(): List<User> {
        return try {
            val users = api.getUsers()      // Fetch from API
            db.userDao().clearAll()         // Clear old data
            db.userDao().insertUser(users) // Insert new data
            users                           // Return API data
        } catch (e: Exception) {
            db.userDao().getAllUsers()      // Fallback to local DB
        }
    }
}

