package com.jawaher.app.data

import com.jawaher.app.data.models.Reward
import com.jawaher.app.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

class RewardsRepository {

    suspend fun getRewards(): List<Reward> {
        return SupabaseClient.client.postgrest["rewards"].select().decodeList<Reward>()
    }
}