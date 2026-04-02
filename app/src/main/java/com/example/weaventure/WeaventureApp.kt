package com.example.weaventure

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weaventure.data.PilotData
import com.example.weaventure.model.Booking
import com.example.weaventure.model.JourneyPackage
import com.example.weaventure.model.SustainabilitySnapshot
import com.example.weaventure.model.Village

private object Routes {
    const val Hero = "hero"
    const val VillagePortal = "village_portal"
    const val JourneyBuilder = "journey_builder"
    const val HostDashboard = "host_dashboard"
    const val TravelerFlow = "traveler_flow"
    const val AdminAnalytics = "admin_analytics"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeaventureApp() {
    val navController = rememberNavController()

    Scaffold { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.Hero,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.Hero) {
                HeroScreen(navController)
            }
            composable(Routes.VillagePortal) {
                VillagePortalScreen()
            }
            composable(Routes.JourneyBuilder) {
                JourneyBuilderScreen()
            }
            composable(Routes.HostDashboard) {
                HostDashboardScreen()
            }
            composable(Routes.TravelerFlow) {
                TravelerBookingScreen()
            }
            composable(Routes.AdminAnalytics) {
                AdminAnalyticsScreen()
            }
        }
    }
}

@Composable
private fun HeroScreen(navController: NavHostController) {
    val accentGreen = Color(0xFF00D39A)
    val mutedText = Color(0xFFE9ECEB)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(740.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFF0C3526),
                            Color(0xFF1F3E2F),
                            Color(0xFF3B2C1D)
                        )
                    )
                )
                .padding(horizontal = 20.dp, vertical = 24.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.radialGradient(
                            colors = listOf(Color(0x4D0F8B62), Color.Transparent),
                            radius = 950f
                        )
                    )
            )

            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxSize()
            ) {
                Card(
                    shape = RoundedCornerShape(40.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0x5E4B6554)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Cordillera Best Tourism Villages 2022-2025",
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp, vertical = 12.dp),
                        textAlign = TextAlign.Center,
                        color = Color(0xFFBFFAE3),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))
                Text("Weaving", color = Color.White, style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)
                Text("Culture,", color = Color.White, style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)
                Text("Connecting", color = Color(0xFF67F0B8), style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)
                Text("Journeys", color = Color(0xFF9EF3C2), style = MaterialTheme.typography.displayLarge, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(18.dp))
                Text(
                    text = "An intelligent digital marketplace for slow, immersive tourism in indigenous Cordillera communities.",
                    color = mutedText,
                    style = MaterialTheme.typography.titleMedium,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Spacer(modifier = Modifier.height(28.dp))
                Button(
                    onClick = { navController.navigate(Routes.TravelerFlow) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(18.dp),
                    contentPadding = PaddingValues(horizontal = 18.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = accentGreen,
                        contentColor = Color.White
                    )
                ) {
                    Text("Discover Villages")
                }
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { navController.navigate(Routes.JourneyBuilder) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Text("Create Journey")
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF3F3F3))
                .padding(horizontal = 14.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "OUR VALUES",
                color = Color(0xFF00A67A),
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Experience\nAuthentic Slow\nTourism",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF222222),
                lineHeight = 34.sp
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Connect with indigenous communities through immersive, culturally-respectful journeys",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF6C6C6C),
                modifier = Modifier.padding(horizontal = 18.dp)
            )

            Spacer(modifier = Modifier.height(18.dp))
            ValueCard(
                title = "Community-Centered",
                description = "Your journey directly benefits local families, cooperatives, and cultural preservation initiatives.",
                accent = Color(0xFFE60073),
                iconBg = Color(0xFF00C896),
                glow = Color(0x3300C896),
                iconLabel = "CC"
            )
            Spacer(modifier = Modifier.height(12.dp))
            ValueCard(
                title = "Culturally Immersive",
                description = "Learn ancestral traditions, participate in sacred rituals, and forge meaningful human connections.",
                accent = Color(0xFFFF7B00),
                iconBg = Color(0xFFFFB600),
                glow = Color(0x33FFB600),
                iconLabel = "CI"
            )
            Spacer(modifier = Modifier.height(12.dp))
            ValueCard(
                title = "Slow and Mindful",
                description = "No star ratings, no rush. Travel at the rhythm of mountain life and seasonal cycles.",
                accent = Color(0xFF4A78FF),
                iconBg = Color(0xFF3E80FF),
                glow = Color(0x333E80FF),
                iconLabel = "SM"
            )
        }
    }
}

@Composable
private fun ValueCard(
    title: String,
    description: String,
    accent: Color,
    iconBg: Color,
    glow: Color,
    iconLabel: String
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    brush = Brush.verticalGradient(
                        listOf(accent, accent),
                        startY = 0f,
                        endY = 3f
                    )
                )
                .padding(top = 2.dp)
                .background(Color.White)
                .padding(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp)
                    .background(glow, RoundedCornerShape(12.dp))
                    .padding(horizontal = 8.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .background(iconBg, RoundedCornerShape(10.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(iconLabel, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(description, style = MaterialTheme.typography.bodySmall, color = Color(0xFF6E6E6E))
        }
    }
}

@Composable
private fun VillagePortalScreen() {
    var selectedVillage by rememberSaveable { mutableStateOf(PilotData.villages.first()) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text("Village Portal", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Public-facing narrative portal focused on culture, safety protocols, journeys, experiences, and products.")
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                PilotData.villages.forEach { village ->
                    FilterChip(
                        selected = selectedVillage.id == village.id,
                        onClick = { selectedVillage = village },
                        label = { Text(village.awardYear.toString()) }
                    )
                }
            }
        }
        item {
            VillageDetailCard(selectedVillage)
        }
    }
}

@Composable
private fun VillageDetailCard(village: Village) {
    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F9F4))) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(village.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("${village.location} - Winner ${village.awardYear}")
            Text(village.story)

            Text("Safety and Cultural Protocols", fontWeight = FontWeight.SemiBold)
            village.culturalProtocols.forEach { Text("- $it") }

            Text("Journey Packages (3-5 days)", fontWeight = FontWeight.SemiBold)
            village.journeyPackages.forEach {
                Text("- ${it.title}: ${it.days} days, PHP ${it.basePricePhp}, cap ${it.capacity}")
            }

            Text("Experiences", fontWeight = FontWeight.SemiBold)
            village.experiences.forEach { Text("- ${it.name} (${it.durationHours}h ${it.mode})") }

            Text("Products", fontWeight = FontWeight.SemiBold)
            village.products.forEach { Text("- ${it.name} (${it.category}) PHP ${it.pricePhp}") }
        }
    }
}

@Composable
private fun JourneyBuilderScreen() {
    var selectedVillage by rememberSaveable { mutableStateOf(PilotData.villages.first()) }
    var selectedPackage by rememberSaveable { mutableStateOf(selectedVillage.journeyPackages.first()) }
    var slots by rememberSaveable { mutableIntStateOf(selectedPackage.capacity) }
    var localGuideNeeded by rememberSaveable { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Journey Builder", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Co-create a host-curated itinerary with controlled options for activity mix, capacity, pricing, and resources.")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PilotData.villages.forEach {
                FilterChip(
                    selected = selectedVillage.id == it.id,
                    onClick = {
                        selectedVillage = it
                        selectedPackage = it.journeyPackages.first()
                        slots = selectedPackage.capacity
                    },
                    label = { Text(it.name.substringBefore(" ")) }
                )
            }
        }

        Text("Choose base package", fontWeight = FontWeight.SemiBold)
        selectedVillage.journeyPackages.forEach { pack ->
            JourneyPackageOption(pack, selected = pack.title == selectedPackage.title) {
                selectedPackage = pack
                slots = pack.capacity
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Capacity slots: $slots", modifier = Modifier.weight(1f))
            OutlinedButton(onClick = { if (slots > 1) slots-- }) { Text("-") }
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedButton(onClick = { slots++ }) { Text("+") }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Include local guide pool", modifier = Modifier.weight(1f))
            Switch(checked = localGuideNeeded, onCheckedChange = { localGuideNeeded = it })
        }

        Card {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Draft journey plan", fontWeight = FontWeight.Bold)
                Text("Village: ${selectedVillage.name}")
                Text("Package: ${selectedPackage.title}")
                Text("Price rule: PHP ${selectedPackage.basePricePhp} base + seasonal adjustments")
                Text("Capacity: $slots travelers")
                Text("Resources: ${if (localGuideNeeded) "Guide + homestay + transport" else "Homestay + transport"}")
            }
        }
    }
}

@Composable
private fun JourneyPackageOption(pack: JourneyPackage, selected: Boolean, onSelect: () -> Unit) {
    Card(
        onClick = onSelect,
        colors = CardDefaults.cardColors(
            containerColor = if (selected) Color(0xFFDFF6E8) else MaterialTheme.colorScheme.surface
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Text(pack.title, fontWeight = FontWeight.SemiBold)
            Text("${pack.days} days | PHP ${pack.basePricePhp} | Capacity ${pack.capacity}")
            Text(pack.highlights.joinToString(separator = " | "))
        }
    }
}

@Composable
private fun HostDashboardScreen() {
    var offlineMode by rememberSaveable { mutableStateOf(true) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Text("Host Dashboard", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("Offline-capable host management for bookings, confirmations, wallet payout status, and visitor profiles.")
        }
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("Offline-first confirmations", modifier = Modifier.weight(1f))
                Switch(checked = offlineMode, onCheckedChange = { offlineMode = it })
            }
            Text(if (offlineMode) "Local queue enabled; sync when signal returns." else "Live sync active.")
        }

        items(PilotData.hostBookings) { booking ->
            BookingCard(booking)
        }
    }
}

@Composable
private fun BookingCard(booking: Booking) {
    Card {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("${booking.code} - ${booking.travelerName}", fontWeight = FontWeight.SemiBold)
            Text(booking.villageName)
            Text(booking.journeyTitle)
            Text("Status: ${booking.status}")
            Text(if (booking.paid) "Wallet payout ready" else "Payment pending")
        }
    }
}

@Composable
private fun TravelerBookingScreen() {
    var selectedVillage by rememberSaveable { mutableStateOf(PilotData.villages.first()) }
    var selectedPackage by rememberSaveable { mutableStateOf(selectedVillage.journeyPackages.first()) }
    var travelers by rememberSaveable { mutableIntStateOf(2) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Traveler App / Booking Flow", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Discover villages, choose preset customizations, reserve securely, and receive cultural briefings.")

        PilotData.villages.forEach { village ->
            Card(
                onClick = {
                    selectedVillage = village
                    selectedPackage = village.journeyPackages.first()
                },
                colors = CardDefaults.cardColors(
                    containerColor = if (selectedVillage.id == village.id) Color(0xFFE5F6EE) else MaterialTheme.colorScheme.surface
                )
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                    Text("${village.name} (${village.awardYear})", fontWeight = FontWeight.SemiBold)
                    Text(village.location)
                    Text(village.story)
                }
            }
        }

        Text("Choose package", fontWeight = FontWeight.SemiBold)
        selectedVillage.journeyPackages.forEach { journeyPackage ->
            JourneyPackageOption(journeyPackage, selected = selectedPackage.title == journeyPackage.title) {
                selectedPackage = journeyPackage
            }
        }

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Travelers: $travelers", modifier = Modifier.weight(1f))
            OutlinedButton(onClick = { if (travelers > 1) travelers-- }) { Text("-") }
            Spacer(modifier = Modifier.width(8.dp))
            OutlinedButton(onClick = { travelers++ }) { Text("+") }
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F7EC))) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Pre-visit cultural briefing", fontWeight = FontWeight.Bold)
                selectedVillage.culturalProtocols.forEach { Text("- $it") }
            }
        }

        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Reserve and Pay (Mock)")
        }
        Text("Estimated total: PHP ${selectedPackage.basePricePhp * travelers}")
    }
}

@Composable
private fun AdminAnalyticsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Weave Admin & Analytics", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text("Platform operations view for project team, DOT-CAR, and village cooperatives.")

        Card {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Platform health", fontWeight = FontWeight.SemiBold)
                Text("Live prototypes: 5 modules")
                Text("Transactions monitored: 38 mock bookings")
                Text("Sync status: Stable")
            }
        }

        PilotData.analytics.forEach { snap ->
            SustainabilityCard(snap)
        }

        Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0F0))) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text("Environmental alerts", fontWeight = FontWeight.SemiBold)
                Text("Damag/Jacmal/Bunhian: trail erosion watch")
                Text("Hapao-Baang-Nungulunan: route near carrying capacity")
            }
        }
    }
}

@Composable
private fun SustainabilityCard(snapshot: SustainabilitySnapshot) {
    Card {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(snapshot.villageName, fontWeight = FontWeight.SemiBold)
            Text("Visitor flow: ${snapshot.visitorFlowLevel}")
            Text("Environmental alert: ${snapshot.environmentalAlert}")
            Text("Host income share: ${snapshot.hostIncomeSharePercent}%")
        }
    }
}


