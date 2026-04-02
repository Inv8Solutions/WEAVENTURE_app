# Weaventure Prototype

Weaventure is a mobile-first prototype for community-based and slow tourism in four Cordillera Best Tourism Villages winners (2022-2025).

## Implemented Prototype Modules

- **Village Portal (public):** Story-led village pages with protocols, 3-5 day journeys, experiences, and products.
- **Journey Builder (co-creation):** Guided host-facing itinerary drafting with package, capacity, and resource toggles.
- **Host Dashboard (offline-aware):** Mock booking queue with offline confirmation switch and payout status.
- **Traveler Booking Flow (user):** Village discovery, package selection, simple customization, and mock reserve/pay CTA.
- **Weave Admin & Analytics (ops):** Platform health cards plus sustainability indicators and environmental alerts.

## Pilot Villages Included

1. **2025:** Balbalasang Eco-Village (Balbalan, Kalinga)
2. **2024:** Damag, Jacmal, and Bunhian Sustainable Tourism Village (Aguinaldo, Ifugao)
3. **2023:** Barangay Bagumbayan Coffee Village (Tabuk City, Kalinga)
4. **2022:** Hapao-Baang-Nungulunan Clustered Tourism Village (Hungduan, Ifugao)

## Project Structure

- `app/src/main/java/com/example/weaventure/MainActivity.kt`
- `app/src/main/java/com/example/weaventure/WeaventureApp.kt`
- `app/src/main/java/com/example/weaventure/model/Models.kt`
- `app/src/main/java/com/example/weaventure/data/PilotData.kt`

## Quick Run

```powershell
./gradlew.bat test
./gradlew.bat assembleDebug
```

Then run the app from Android Studio on a device/emulator.

