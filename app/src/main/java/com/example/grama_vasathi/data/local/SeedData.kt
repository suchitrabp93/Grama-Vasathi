package com.example.grama_vasathi.data.local

import com.example.grama_vasathi.domain.model.ChecklistItem
import com.example.grama_vasathi.domain.model.FarmStay
import com.example.grama_vasathi.domain.model.Review

object SeedData {

    val checklistItems = listOf(
        // Step 1 — Room Readiness
        ChecklistItem(1, 1, "Clean bedsheets changed daily"),
        ChecklistItem(2, 1, "Mosquito net provided"),
        ChecklistItem(3, 1, "Functional door lock with key"),
        ChecklistItem(4, 1, "Adequate ventilation (window or fan)"),
        ChecklistItem(5, 1, "Western-style toilet available"),

        // Step 2 — Water & Hygiene
        ChecklistItem(6, 2, "Safe filtered drinking water"),
        ChecklistItem(7, 2, "Hot water available (bucket/geyser)"),
        ChecklistItem(8, 2, "Clean bathroom with soap and towel"),
        ChecklistItem(9, 2, "Waste bin with lid in room"),
        ChecklistItem(10, 2, "Hand sanitiser at entrance"),

        // Step 3 — Food Service
        ChecklistItem(11, 3, "Home-cooked meals offered (veg/non-veg option)"),
        ChecklistItem(12, 3, "Covered food storage (no open vessels)"),
        ChecklistItem(13, 3, "Dining area separate from kitchen"),
        ChecklistItem(14, 3, "Guest informed of meal timings"),
        ChecklistItem(15, 3, "Allergy/dietary preference asked on arrival"),

        // Step 4 — Farm Experiences Offered (multi-select, need ≥3)
        ChecklistItem(16, 4, "Cow Milking"),
        ChecklistItem(17, 4, "Field Plowing"),
        ChecklistItem(18, 4, "Local Cooking"),
        ChecklistItem(19, 4, "Birdwatching"),
        ChecklistItem(20, 4, "Bullock Cart Ride"),
        ChecklistItem(21, 4, "Harvest Participation"),
        ChecklistItem(22, 4, "Village Market Visit"),
        ChecklistItem(23, 4, "Yoga at Sunrise"),

        // Step 5 — Hospitality Attitude
        ChecklistItem(24, 5, "Basic phrase card shared with guest on arrival"),
        ChecklistItem(25, 5, "Emergency contact number displayed in room"),
        ChecklistItem(26, 5, "Local transport info provided"),
        ChecklistItem(27, 5, "Feedback form given at checkout"),
        ChecklistItem(28, 5, "Farm photos uploaded to profile (minimum 3)")
    )

    val farmStays = listOf(
        FarmStay(
            id = "fs_001",
            name = "Green Valley Farm Stay",
            district = "Mysuru",
            village = "Hunsur",
            hostName = "Raju Gowda",
            readinessScore = 92,
            nightlyRate = 1800,
            activities = listOf("Cow Milking", "Local Cooking", "Birdwatching", "Yoga at Sunrise"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1500382017468-9049fed747ef?w=800",
                "https://images.unsplash.com/photo-1516253593875-bd7ba052b560?w=800",
                "https://images.unsplash.com/photo-1464226184884-fa280b87c399?w=800"
            ),
            about = "Nestled in the lush green foothills near Hunsur, Green Valley offers an authentic rural Karnataka experience. Wake up to birdsong, milk cows at dawn, and enjoy home-cooked meals made from farm-fresh ingredients.",
            amenities = listOf("Meals", "Hot Water", "WiFi", "Parking", "First Aid"),
            reviews = listOf(
                Review("Priya S.", 4.5f, "Absolutely magical experience! The sunrise yoga session was unforgettable.", "2025-12-15"),
                Review("Arjun M.", 5.0f, "Best farm stay in Karnataka. Raju uncle is an amazing host.", "2025-11-20"),
                Review("Sneha R.", 4.0f, "Great food, peaceful surroundings. Will visit again!", "2025-10-05")
            )
        ),
        FarmStay(
            id = "fs_002",
            name = "Malnad Heritage Homestay",
            district = "Chikkamagaluru",
            village = "Mudigere",
            hostName = "Lakshmi Devi",
            readinessScore = 85,
            nightlyRate = 2200,
            activities = listOf("Harvest Participation", "Local Cooking", "Village Market Visit", "Birdwatching"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1595877244574-e90ce41ce089?w=800",
                "https://images.unsplash.com/photo-1472214103451-9374bd1c798e?w=800",
                "https://images.unsplash.com/photo-1501785888041-af3ef285b470?w=800"
            ),
            about = "A 100-year-old heritage home in the coffee country of Malnad. Experience traditional Karnataka hospitality with coffee plantation walks and home-style Malnad cuisine.",
            amenities = listOf("Meals", "Hot Water", "Parking", "Library", "Garden"),
            reviews = listOf(
                Review("Karthik V.", 4.5f, "The coffee plantation walk was amazing. Heritage architecture is stunning.", "2025-11-10"),
                Review("Meera P.", 4.0f, "Lakshmi aunty's cooking is out of this world!", "2025-09-22")
            )
        ),
        FarmStay(
            id = "fs_003",
            name = "River Edge Farm",
            district = "Kodagu",
            village = "Kushalnagar",
            hostName = "Mohan Kumar",
            readinessScore = 78,
            nightlyRate = 1500,
            activities = listOf("Field Plowing", "Cow Milking", "Bullock Cart Ride", "Harvest Participation"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1500076656116-558758c991c1?w=800",
                "https://images.unsplash.com/photo-1530968464165-7a1861cbaf9f?w=800",
                "https://images.unsplash.com/photo-1440342359743-84fcb8c21f21?w=800"
            ),
            about = "Located along the banks of the Cauvery river, this working farm offers hands-on agricultural experiences. Try your hand at plowing fields and enjoy bullock cart rides through the village.",
            amenities = listOf("Meals", "Hot Water", "Parking", "River Access"),
            reviews = listOf(
                Review("Deepa N.", 4.0f, "Kids loved the bullock cart ride! Very authentic experience.", "2025-12-01"),
                Review("Rahul K.", 3.5f, "Good stay, food was excellent. Rooms could be better.", "2025-10-15")
            )
        ),
        FarmStay(
            id = "fs_004",
            name = "Sahyadri Sunset Retreat",
            district = "Hassan",
            village = "Sakleshpur",
            hostName = "Nagendra",
            readinessScore = 95,
            nightlyRate = 2500,
            activities = listOf("Yoga at Sunrise", "Birdwatching", "Local Cooking", "Village Market Visit", "Harvest Participation"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=800",
                "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=800",
                "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=800"
            ),
            about = "Perched on the Western Ghats with breathtaking sunset views. This premium farm stay combines luxury with authentic rural living. Organic farming, bird sanctuaries, and yoga retreats.",
            amenities = listOf("Meals", "Hot Water", "WiFi", "Parking", "Yoga Studio", "Organic Garden"),
            reviews = listOf(
                Review("Ananya B.", 5.0f, "The sunset views are unreal! Best stay I've ever had.", "2025-12-20"),
                Review("Vikram S.", 5.0f, "Premium experience. Nagendra is a fantastic host.", "2025-11-05"),
                Review("Kavitha R.", 4.5f, "Yoga sessions with mountain views - absolutely divine!", "2025-10-28")
            )
        ),
        FarmStay(
            id = "fs_005",
            name = "Patel's Organic Homestead",
            district = "Mysuru",
            village = "Nanjangud",
            hostName = "Venkatesh Patel",
            readinessScore = 65,
            nightlyRate = 1200,
            activities = listOf("Cow Milking", "Field Plowing", "Harvest Participation"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1625246333195-78d9c38ad449?w=800",
                "https://images.unsplash.com/photo-1574943320219-553eb213f72d?w=800"
            ),
            about = "A simple, honest working farm near Nanjangud. Experience life as a Karnataka farmer - wake up early, tend to cattle, and enjoy simple home-cooked meals.",
            amenities = listOf("Meals", "Parking"),
            reviews = listOf(
                Review("Sunil T.", 3.5f, "Very basic but authentic. Good for those wanting real farm life.", "2025-09-10")
            )
        ),
        FarmStay(
            id = "fs_006",
            name = "Spice Garden Villa",
            district = "Kodagu",
            village = "Madikeri",
            hostName = "Kaveri Amma",
            readinessScore = 88,
            nightlyRate = 3000,
            activities = listOf("Local Cooking", "Birdwatching", "Village Market Visit", "Yoga at Sunrise"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1596394516093-501ba68a0ba6?w=800",
                "https://images.unsplash.com/photo-1582610116397-edb318620f90?w=800",
                "https://images.unsplash.com/photo-1518732714860-b62714ce0c59?w=800"
            ),
            about = "Set amidst cardamom and pepper plantations in Coorg, this villa offers spice garden tours, cooking classes with local spices, and misty mountain mornings.",
            amenities = listOf("Meals", "Hot Water", "WiFi", "Parking", "Spice Garden Tour", "Swimming Pool"),
            reviews = listOf(
                Review("Nisha G.", 4.5f, "The cooking class was incredible! Learned to make authentic Coorg pandi curry.", "2025-11-30"),
                Review("Amit D.", 4.5f, "Beautiful property. Kaveri aunty is very warm and welcoming.", "2025-10-20"),
                Review("Pooja M.", 4.0f, "Perfect getaway from Bangalore. Highly recommend!", "2025-09-15")
            )
        ),
        FarmStay(
            id = "fs_007",
            name = "Tungabhadra Farm House",
            district = "Hassan",
            village = "Belur",
            hostName = "Basavaraj",
            readinessScore = 72,
            nightlyRate = 1600,
            activities = listOf("Bullock Cart Ride", "Field Plowing", "Cow Milking", "Village Market Visit"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1499529112087-3cb3b73cec95?w=800",
                "https://images.unsplash.com/photo-1586348943529-beaae6c28db9?w=800"
            ),
            about = "Near the historic Belur temples, this farm offers a blend of culture and agriculture. Explore ancient temples by day and enjoy farm life in the evenings.",
            amenities = listOf("Meals", "Hot Water", "Parking", "Temple Tours"),
            reviews = listOf(
                Review("Rajesh P.", 4.0f, "Great location near Belur temple. Farm life experience was good.", "2025-12-05"),
                Review("Suma K.", 3.5f, "Nice and peaceful. Bullock cart ride was fun for kids.", "2025-11-01")
            )
        ),
        FarmStay(
            id = "fs_008",
            name = "Nandi Hills Farmstead",
            district = "Chikkamagaluru",
            village = "Kadur",
            hostName = "Manjunath",
            readinessScore = 40,
            nightlyRate = 900,
            activities = listOf("Cow Milking", "Field Plowing"),
            imageUrls = listOf(
                "https://images.unsplash.com/photo-1500595046743-cd271d694d30?w=800",
                "https://images.unsplash.com/photo-1523348837708-15d4a09cfac2?w=800"
            ),
            about = "A small family farm in Kadur offering basic accommodation and authentic farming experiences. Ideal for budget travelers seeking a no-frills rural experience.",
            amenities = listOf("Meals"),
            reviews = listOf(
                Review("Vinod R.", 3.0f, "Very basic. Only for those who want true village life.", "2025-08-20")
            )
        )
    )
}
