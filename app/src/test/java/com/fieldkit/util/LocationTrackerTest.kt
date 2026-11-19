package com.fieldkit.util

import com.fieldkit.domain.model.GeoLocation
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class LocationTrackerTest {

    private lateinit var tracker: LocationTracker

    @Before
    fun setUp() {
        tracker = LocationTracker()
    }

    @Test
    fun formatCoordinates_returnsFormattedString_whenLocationPresent() {
        val location = GeoLocation(latitude = -23.5505, longitude = -46.6333)
        val result = tracker.formatCoordinates(location)

        assertEquals("Lat: -23.5505, Lon: -46.6333", result)
    }

    @Test
    fun formatCoordinates_returnsFallbackMessage_whenLocationNull() {
        val result = tracker.formatCoordinates(null)

        assertEquals("Localização não registrada", result)
    }
}
