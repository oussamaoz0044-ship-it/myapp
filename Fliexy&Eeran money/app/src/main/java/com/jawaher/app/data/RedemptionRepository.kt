package com.jawaher.app.data

import com.jawaher.app.data.models.Redemption
import com.jawaher.app.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

class RedemptionRepository {

    suspend fun getRedemptions(userId: String): List<Redemption> {
        return SupabaseClient.client.postgrest["redemptions"].select() {
            eq("user_id", userId)
        }.decodeList<Redemption>()
    }
}