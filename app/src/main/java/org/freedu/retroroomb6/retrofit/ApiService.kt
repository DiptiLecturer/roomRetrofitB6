package org.freedu.retroroomb6.retrofit

import org.freedu.retroroomb6.shared.User
import retrofit2.Call
import retrofit2.http.GET



interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>
}
