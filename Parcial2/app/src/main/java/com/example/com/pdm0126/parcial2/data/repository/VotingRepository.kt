package com.example.com.pdm0126.parcial2.data.repository

import com.example.com.pdm0126.parcial2.model.Place

interface VotingRepository {
    suspend fun getOptions(): Result<List<Place>>
    suspend fun vote(optionId: Int): Result<Unit>
}
