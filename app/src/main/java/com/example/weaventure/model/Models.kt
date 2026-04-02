package com.example.weaventure.model

data class Village(
    val id: String,
    val name: String,
    val location: String,
    val awardYear: Int,
    val story: String,
    val culturalProtocols: List<String>,
    val journeyPackages: List<JourneyPackage>,
    val experiences: List<Experience>,
    val products: List<Product>
)

data class JourneyPackage(
    val title: String,
    val days: Int,
    val basePricePhp: Int,
    val capacity: Int,
    val highlights: List<String>
)

data class Experience(
    val name: String,
    val durationHours: Int,
    val mode: String
)

data class Product(
    val name: String,
    val category: String,
    val pricePhp: Int
)

data class Booking(
    val code: String,
    val travelerName: String,
    val villageName: String,
    val journeyTitle: String,
    val status: String,
    val paid: Boolean
)

data class SustainabilitySnapshot(
    val villageName: String,
    val visitorFlowLevel: String,
    val environmentalAlert: String,
    val hostIncomeSharePercent: Int
)

