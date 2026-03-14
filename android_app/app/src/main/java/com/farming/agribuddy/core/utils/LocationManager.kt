package com.farming.agribuddy.core.utils

import android.annotation.SuppressLint
import android.content.Context
import android.os.Looper
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class LocationManager @Inject constructor(
    @ApplicationContext private val context: Context
) {
    @SuppressLint("MissingPermission")
    fun startLocationUpdates(onLocationChanged: (Double, Double) -> Unit) {
        val provider = LocationServices.getFusedLocationProviderClient(context)

        val request = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY,
            10 * 60 * 1000  // request every 10 minutes
        ).setMinUpdateDistanceMeters(500f)  // notify if moved 500 meters internally
            .build()

        provider.requestLocationUpdates(request, object : LocationCallback() {
            override fun onLocationResult(result: LocationResult) {
                val loc = result.lastLocation ?: return
                onLocationChanged(loc.latitude, loc.longitude)
            }
        }, Looper.getMainLooper())
    }
}