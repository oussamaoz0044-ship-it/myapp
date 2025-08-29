package com.jawaher.app.data

import android.content.Context
import com.jawaher.app.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import java.util.UUID

class UserRepository(private val context: Context) {

    private val sharedPreferences = context.getSharedPreferences("jawaher_prefs", Context.MODE_PRIVATE)

    suspend fun getOrCreateUser(): String {
        var userId = getLocalUserId()
        if (userId == null) {
            userId = createUserRemote()
            saveLocalUserId(userId)
            createUserPoints(userId)
        }
        return userId
    }

    private fun getLocalUserId(): String? {
        return sharedPreferences.getString("user_id", null)
    }

    private fun saveLocalUserId(userId: String) {
        sharedPreferences.edit().putString("user_id", userId).apply()
    }

    private suspend fun createUserRemote(): String {
        val userId = UUID.randomUUID().toString()
        val user = com.jawaher.app.data.models.User(id = userId, created_at = "") // created_at will be set by db
        SupabaseClient.client.postgrest["users"].insert(user)
        return userId
    }

    private suspend fun createUserPoints(userId: String) {
        val points = com.jawaher.app.data.models.Points(user_id = userId, balance = 0)
        SupabaseClient.client.postgrest["points"].insert(points)
    }
}