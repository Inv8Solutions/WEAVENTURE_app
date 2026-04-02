package com.example.weaventure

import com.example.weaventure.data.PilotData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExampleUnitTest {
    @Test
    fun pilotVillagesContainExpectedWinners() {
        val years = PilotData.villages.map { it.awardYear }.sorted()

        assertEquals(listOf(2022, 2023, 2024, 2025), years)
        assertEquals(4, PilotData.villages.size)
        assertTrue(PilotData.villages.all { it.journeyPackages.all { pack -> pack.days in 3..5 } })
    }
}