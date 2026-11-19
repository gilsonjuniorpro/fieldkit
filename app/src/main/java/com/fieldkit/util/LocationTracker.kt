package com.fieldkit.util

import com.fieldkit.domain.model.GeoLocation
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LocationTracker @Inject constructor() {
    fun formatCoordinates(location: GeoLocation?): String {
        return if (location != null) {
            "Lat: ${location.latitude}, Lon: ${location.longitude}"
        } else {
            "Localização não registrada"
        }
    }
}
