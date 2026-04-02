package com.example.weaventure.data

import com.example.weaventure.model.Booking
import com.example.weaventure.model.Experience
import com.example.weaventure.model.JourneyPackage
import com.example.weaventure.model.Product
import com.example.weaventure.model.SustainabilitySnapshot
import com.example.weaventure.model.Village

object PilotData {

    val villages = listOf(
        Village(
            id = "balbalasang",
            name = "Balbalasang Eco-Village",
            location = "Balbalan, Kalinga",
            awardYear = 2025,
            story = "Balbalasang welcomes travelers with forest trails, river stories, and living Kalinga traditions stewarded by local families.",
            culturalProtocols = listOf(
                "Ask permission before photographing people and rituals",
                "Follow host guidance on sacred spaces and river zones",
                "Use refill stations and avoid single-use plastics"
            ),
            journeyPackages = listOf(
                JourneyPackage("Forest and River Immersion", 3, 7200, 10, listOf("Ancestral trail walk", "Community meal", "River ecology session")),
                JourneyPackage("Kalinga Slow Living Weekender", 5, 12400, 8, listOf("Village stay", "Craft session", "Youth storytelling night"))
            ),
            experiences = listOf(
                Experience("Ancestral Trail Interpretation", 4, "Guided walk"),
                Experience("Traditional Cooking Circle", 3, "Hands-on"),
                Experience("River Guardians Briefing", 2, "Community dialogue")
            ),
            products = listOf(
                Product("Handwoven Kalinga Belt", "Textile", 1200),
                Product("Wild Honey", "Food", 450),
                Product("Forest Herb Tea Pack", "Wellness", 280)
            )
        ),
        Village(
            id = "damag-jacmal-bunhian",
            name = "Damag, Jacmal, and Bunhian Sustainable Tourism Village",
            location = "Aguinaldo, Ifugao",
            awardYear = 2024,
            story = "Three partner communities weave together rice terrace landscapes, oral history, and craft heritage for meaningful stays.",
            culturalProtocols = listOf(
                "Wear respectful attire during ritual demonstrations",
                "Coordinate weaving visits through local curators",
                "Observe quiet hours in homestay clusters"
            ),
            journeyPackages = listOf(
                JourneyPackage("Weaving and Terrace Heritage", 3, 6800, 12, listOf("Backstrap weaving", "Terrace mapping", "Local music evening")),
                JourneyPackage("Ifugao Community Co-creation", 5, 11600, 10, listOf("Host family immersion", "Farm-to-table cooking", "Shared weaving project"))
            ),
            experiences = listOf(
                Experience("Backstrap Weaving Lab", 3, "Hands-on"),
                Experience("Landscape Stewardship Walk", 4, "Guided walk"),
                Experience("Ifugao Epics Circle", 2, "Storytelling")
            ),
            products = listOf(
                Product("Ifugao Handwoven Shawl", "Textile", 1600),
                Product("Heirloom Rice Sampler", "Food", 550),
                Product("Bamboo Tableware Set", "Craft", 700)
            )
        ),
        Village(
            id = "bagumbayan-coffee",
            name = "Barangay Bagumbayan Coffee Village",
            location = "Tabuk City, Kalinga",
            awardYear = 2023,
            story = "Bagumbayan invites visitors to trace bean-to-brew stories, meet coffee growers, and celebrate agroforestry traditions.",
            culturalProtocols = listOf(
                "Join farm visits only with assigned village guides",
                "Support fair-trade pricing during product purchases",
                "Use designated waste segregation points"
            ),
            journeyPackages = listOf(
                JourneyPackage("Coffee Origins Trail", 3, 6400, 14, listOf("Farm walk", "Roasting workshop", "Cupping session")),
                JourneyPackage("Kalinga Coffee and Culture Journey", 5, 10900, 10, listOf("Homestay", "Cultural night", "Coffee enterprise tour"))
            ),
            experiences = listOf(
                Experience("Bean-to-Brew Workshop", 3, "Hands-on"),
                Experience("Agroforestry Learning Walk", 3, "Guided walk"),
                Experience("Farmers Dialogue", 2, "Community dialogue")
            ),
            products = listOf(
                Product("Single-Origin Roasted Beans", "Coffee", 450),
                Product("Drip Coffee Pouches", "Coffee", 250),
                Product("Locally Carved Coffee Scoop", "Craft", 320)
            )
        ),
        Village(
            id = "hapao-baang-nungulunan",
            name = "Hapao-Baang-Nungulunan Clustered Tourism Village",
            location = "Hungduan, Ifugao",
            awardYear = 2022,
            story = "The Hapao-Baang-Nungulunan cluster showcases terrace engineering, living rituals, and eco-guided routes in Hungduan.",
            culturalProtocols = listOf(
                "Stay on marked terrace paths to avoid crop damage",
                "Participate in orientation before waterfall treks",
                "Respect host instructions during ritual spaces"
            ),
            journeyPackages = listOf(
                JourneyPackage("Terrace and Waterfall Discovery", 3, 7000, 12, listOf("Rice terrace walk", "Waterfall trek", "Community dinner")),
                JourneyPackage("Ifugao Heritage Living Route", 5, 11800, 9, listOf("Homestay", "Ritual protocol briefing", "Craft exchange"))
            ),
            experiences = listOf(
                Experience("Rice Terrace Engineering Talk", 2, "Interpretive session"),
                Experience("Guided Waterfall Trek", 4, "Guided walk"),
                Experience("Heritage House Visit", 2, "Cultural visit")
            ),
            products = listOf(
                Product("Ifugao Woodcarving", "Craft", 900),
                Product("Terrace Salted Snacks", "Food", 180),
                Product("Naturally Dyed Wrap", "Textile", 1300)
            )
        )
    )

    val hostBookings = listOf(
        Booking("WV-1342", "Lea Gutierrez", "Balbalasang Eco-Village", "Forest and River Immersion", "Pending host confirmation", false),
        Booking("WV-1348", "Kenji Arata", "Barangay Bagumbayan Coffee Village", "Coffee Origins Trail", "Confirmed", true),
        Booking("WV-1360", "Mina Delos Reyes", "Hapao-Baang-Nungulunan Clustered Tourism Village", "Ifugao Heritage Living Route", "Awaiting payment", false)
    )

    val analytics = listOf(
        SustainabilitySnapshot("Balbalasang Eco-Village", "Moderate", "None", 78),
        SustainabilitySnapshot("Damag/Jacmal/Bunhian", "High", "Trail erosion watch", 74),
        SustainabilitySnapshot("Bagumbayan Coffee Village", "Low", "None", 81),
        SustainabilitySnapshot("Hapao-Baang-Nungulunan", "Moderate", "Waterfall route capacity nearing threshold", 76)
    )
}

