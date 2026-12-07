package com.example.fincare.data.repository

import com.example.fincare.data.api.RemoteAccommodationApiDataSource
import com.example.fincare.data.db.AccommodationDao
import com.example.fincare.domain.Accommodation

class AccommodationRepository(
    private val localAccommodationDataSource: AccommodationDao,
    private val remoteAccommodationDataSource: RemoteAccommodationApiDataSource,
) {

    suspend fun findAll(): List<Accommodation> {
        var accommodation = emptyList<Accommodation>();

        try {
            accommodation = remoteAccommodationDataSource.findAll()
            localAccommodationDataSource.upsertAll(accommodation)
        } catch (e: Exception) {
            accommodation = localAccommodationDataSource.findAll()
        }

        return accommodation
    }

}