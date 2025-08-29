package com.jawaher.app.data.remote

import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient {

    val client: SupabaseClient = createSupabaseClient(
        supabaseUrl = "https://juyoivvhwohxqemtcjtq.supabase.co",
        supabaseKey = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJzdXBhYmFzZSIsInJlZiI6Imp1eW9pdnZod29oeHFlbXRjanRxIiwicm9sZSI6ImFub24iLCJpYXQiOjE3NTYyNzAyMzgsImV4cCI6MjA3MTg0NjIzOH0.apQmgokcqnTsYwEP_wktiCzH_Ma7ZZQLdKP5ZdgZWw8"
    ) {
        install(Postgrest)
    }
}