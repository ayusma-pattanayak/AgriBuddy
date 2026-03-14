package com.farming.agribuddy.core.data.repository

import com.farming.agribuddy.core.data.model.UpdateLocationRequest
import com.farming.agribuddy.core.data.remote.UserApi
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val api: UserApi
) {
    suspend fun updateLocation(lat: Double, lon: Double) =
        api.updateLocation(UpdateLocationRequest(lat, lon))
}