package com.farming.agribuddy.core.data.remote

import com.farming.agribuddy.core.data.model.LocationUpdate
import com.farming.agribuddy.core.data.model.UpdateLocationRequest
import retrofit2.http.Body
import retrofit2.http.POST

interface UserApi {
    @POST("location/update")
    suspend fun updateLocation(@Body req: UpdateLocationRequest): LocationUpdate
}