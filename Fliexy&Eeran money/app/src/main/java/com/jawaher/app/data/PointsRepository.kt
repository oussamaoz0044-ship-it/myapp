package com.jawaher.app.data

import com.jawaher.app.data.models.Points
import com.jawaher.app.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns

class PointsRepository {

    suspend fun getPoints(userId: String): Points? {
        return SupabaseClient.client.postgrest["points"].select(columns = Columns.list("balance")) {
            eq("user_id", userId)
        }.decodeSingleOrNull<Points>()
    }

    suspend fun updatePoints(userId: String, newBalance: Int) {
        SupabaseClient.client.postgrest["points"].update({ "balance" to newBalance }) {
            eq("user_id", userId)
        }
    }

    suspend fun addAdView(userId: String, reward: Int) {
        val adView = com.jawaher.app.data.models.AdView(user_id = userId, reward_amount = reward)
        SupabaseClient.client.postgrest["ad_views"].insert(adView)
    }
}