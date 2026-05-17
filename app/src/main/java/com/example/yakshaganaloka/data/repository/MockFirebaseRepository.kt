package com.example.yakshaganaloka.data.repository

import com.example.yakshaganaloka.data.model.Artist
import com.example.yakshaganaloka.data.model.Event
import com.example.yakshaganaloka.data.model.Mela
import com.example.yakshaganaloka.data.model.RadioTrack
import com.example.yakshaganaloka.data.model.VeshaImage
import java.util.Calendar

/**
 * Mock repository simulating Firebase Firestore.
 * In production, replace with actual Firestore calls.
 * This provides comprehensive sample data so the app works out of the box.
 */
class MockFirebaseRepository {

    // ─── MELA DATA ──────────────────────────────────────────────

    fun getMelas(): List<Mela> = listOf(
        Mela("m1", "Dharmasthala Mela", "South Canara",
            "One of the most prestigious troupes under the Dharmasthala Temple patronage.",
            "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=400"),
        Mela("m2", "Saligrama Mela", "Udupi",
            "Historic troupe from Saligrama, known for traditional Badaguthittu style.",
            "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=400"),
        Mela("m3", "Mandarthi Mela", "Udupi",
            "Famous troupe based in Mandarthi, Kundapura with a loyal following.",
            "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=400"),
        Mela("m4", "Perdoor Mela", "Udupi",
            "Renowned troupe from Perdoor, Brahmavara known for spectacular productions.",
            "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400"),
        Mela("m5", "Kateel Mela", "Dakshina Kannada",
            "Highly popular troupe under the Kateel Durgaparameshwari Temple.",
            "https://images.unsplash.com/photo-1501612780327-45045538702b?w=400"),
        Mela("m6", "Hosanadka Mela", "Udupi",
            "Well-known troupe from Hosanagara with modern production values.",
            "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=400")
    )

    // ─── TONIGHT'S SHOWS ────────────────────────────────────────

    fun getTonightsShows(): List<Event> {
        val today = Calendar.getInstance().timeInMillis
        return listOf(
            Event("e1", "Dharmasthala Mela", "Panchavati",
                "Udupi Car Street", "Sri Krishna Matha Grounds",
                today, "8:30 PM", 13.3409, 74.7421, true,
                "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=400"),
            Event("e2", "Kateel Mela", "Bhasmasura Mohini",
                "Mangalore Town Hall", "Town Hall Auditorium",
                today, "9:00 PM", 12.8714, 74.8425, true,
                "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=400"),
            Event("e3", "Saligrama Mela", "Karna Parva",
                "Kundapura", "Anantha Padmanabha Temple",
                today, "8:00 PM", 13.6204, 74.6916, true,
                "https://images.unsplash.com/photo-1501612780327-45045538702b?w=400"),
            Event("e4", "Perdoor Mela", "Draupadi Vastrapaharana",
                "Brahmavara", "Sri Durgaparameshwari Temple",
                today, "8:15 PM", 13.4265, 74.7467, true,
                "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=400")
        )
    }

    // ─── UPCOMING EVENTS (30-DAY SCHEDULE) ──────────────────────

    fun getUpcomingEvents(selectedDateMs: Long? = null): List<Event> {
        val today = Calendar.getInstance()

        // Generate a 30-day schedule with realistic data
        val melaSchedules = listOf(
            Triple("Dharmasthala Mela", "Panchavati", "Udupi"),
            Triple("Kateel Mela", "Bhasmasura Mohini", "Mangalore"),
            Triple("Saligrama Mela", "Karna Parva", "Kundapura"),
            Triple("Perdoor Mela", "Draupadi Vastrapaharana", "Brahmavara"),
            Triple("Mandarthi Mela", "Devi Mahatme", "Mandarthi"),
            Triple("Hosanadka Mela", "Shurpanakhi", "Hosanagara"),
            Triple("Dharmasthala Mela", "Krishna Sandhana", "Dharmasthala"),
            Triple("Kateel Mela", "Abhimanyu Kalaga", "Kateel"),
            Triple("Saligrama Mela", "Raktabeeja", "Saligrama"),
            Triple("Perdoor Mela", "Gadayuddha", "Perdoor"),
            Triple("Mandarthi Mela", "Indrajithu Kalaga", "Kundapura"),
            Triple("Hosanadka Mela", "Mayasura Vadhe", "Thirthahalli"),
            Triple("Kateel Mela", "Shani Mahatme", "Bantwal"),
            Triple("Dharmasthala Mela", "Vali Vadhe", "Belthangady"),
            Triple("Saligrama Mela", "Chakravyuha", "Karkala"),
        )

        val events = mutableListOf<Event>()
        for (i in 0 until 30) {
            val scheduleIndex = i % melaSchedules.size
            val (mela, play, location) = melaSchedules[scheduleIndex]
            val cal = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, i) }

            events.add(
                Event(
                    id = "ev_$i",
                    melaName = mela,
                    playName = play,
                    locationName = location,
                    venue = "$location Temple Grounds",
                    dateMs = cal.timeInMillis,
                    timeString = if (i % 2 == 0) "8:00 PM" else "8:30 PM",
                    isTonight = i == 0
                )
            )
        }

        return if (selectedDateMs != null) {
            val selectedCal = Calendar.getInstance().apply { timeInMillis = selectedDateMs }
            events.filter {
                val eventCal = Calendar.getInstance().apply { timeInMillis = it.dateMs }
                eventCal.get(Calendar.YEAR) == selectedCal.get(Calendar.YEAR) &&
                eventCal.get(Calendar.DAY_OF_YEAR) == selectedCal.get(Calendar.DAY_OF_YEAR)
            }
        } else {
            events
        }
    }

    fun getEventsForMela(melaId: String): List<Event> {
        val mela = getMelas().find { it.id == melaId } ?: return emptyList()
        return getUpcomingEvents().filter { it.melaName == mela.name }
    }

    // ─── ARTIST DATA ────────────────────────────────────────────

    fun getArtists(): List<Artist> = listOf(
        Artist(
            id = "a1",
            name = "Chittani Ramachandra Hegde",
            nameKannada = "ಚಿಟ್ಟಾಣಿ ರಾಮಚಂದ್ರ ಹೆಗಡೆ",
            role = "Vesha (Actor)",
            mela = "Multiple Melas",
            yearsActive = "1960–2017",
            awards = listOf("Padma Shri", "Karnataka Rajyotsava Award", "Yakshagana Academy Award"),
            famousVeshas = listOf("Kaurava", "Bhasmasura", "Hiranyakashipu", "Ravana", "Kamsa"),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=300", "Kaurava", "Kaurava Sabhapravesham"),
                VeshaImage("https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=300", "Bhasmasura", "Bhasmasura Mohini"),
                VeshaImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=300", "Hiranyakashipu", "Prahlada Charithra"),
                VeshaImage("https://images.unsplash.com/photo-1501612780327-45045538702b?w=300", "Ravana", "Baali Vadhe"),
                VeshaImage("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=300", "Kamsa", "Krishna Sandhana"),
                VeshaImage("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=300", "Duryodhana", "Gadayuddha")
            ),
            description = "Padma Shri awardee Chittani Ramachandra Hegde is widely regarded as the greatest Yakshagana artist of the 20th century. Known for his thunderous voice, majestic stage presence, and unparalleled ability to portray villainous and royal characters, he transformed Yakshagana into a fine art. His iconic portrayal of Kaurava in 'Kaurava Sabhapravesham' is considered the gold standard of Yakshagana acting.",
            profileImageUrl = "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=400"
        ),
        Artist(
            id = "a2",
            name = "Kalinga Navada",
            nameKannada = "ಕಾಳಿಂಗ ನಾವಡ",
            role = "Bhagavata (Lead Singer)",
            mela = "Dharmasthala Mela",
            yearsActive = "1970–2006",
            awards = listOf("Karnataka Rajyotsava Award", "Yakshagana Kala Ratna"),
            famousVeshas = emptyList(),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=300", "Singing Performance", "Panchavati"),
                VeshaImage("https://images.unsplash.com/photo-1501612780327-45045538702b?w=300", "Stage Direction", "Devi Mahatme"),
                VeshaImage("https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=300", "Live Concert", "Talamaddale"),
                VeshaImage("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=300", "Award Ceremony", "Felicitation")
            ),
            description = "Kalinga Navada was one of the most celebrated Bhagavatas (lead singers) in Yakshagana history. His powerful, melodious voice and ability to set the perfect mood for any scene made him a household name across coastal Karnataka. He served as the principal Bhagavata of the Dharmasthala Mela for decades and is credited with modernizing Yakshagana music while preserving its traditional essence.",
            profileImageUrl = "https://images.unsplash.com/photo-1472099645785-5658abf4ff4e?w=400"
        ),
        Artist(
            id = "a3",
            name = "Sheni Gopalakrishna Bhat",
            nameKannada = "ಶೇಣಿ ಗೋಪಾಲಕೃಷ್ಣ ಭಟ್",
            role = "Arthadhari (Dialogue Expert)",
            mela = "Multiple Melas",
            yearsActive = "1950–2000",
            awards = listOf("Karnataka Nataka Academy Award", "Tulunada Ratna"),
            famousVeshas = listOf("Philosopher roles", "Talamaddale debates"),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=300", "Talamaddale Debate", "Philosophy Session"),
                VeshaImage("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=300", "Stage Performance", "Dialogue Scene"),
                VeshaImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=300", "Award Ceremony", "Felicitation")
            ),
            description = "Sheni Gopalakrishna Bhat was the undisputed king of Talamaddale and Arthadhari performances. His intellectual depth, mastery of Sanskrit and Kannada literature, and quick wit in improvisational dialogues made him a legend. His Talamaddale sessions drew thousands of listeners and are still treasured recordings in the Yakshagana community.",
            profileImageUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=400"
        ),
        Artist(
            id = "a4",
            name = "Gopalakrishna Kurup",
            nameKannada = "ಗೋಪಾಲಕೃಷ್ಣ ಕುರುಪ್",
            role = "Vesha (Actor)",
            mela = "Kateel Mela",
            yearsActive = "1985–Present",
            awards = listOf("Yakshagana Academy Award", "Karnataka Kalashri"),
            famousVeshas = listOf("Arjuna", "Abhimanyu", "Krishna", "Rama"),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=300", "Arjuna", "Subhadra Kalyana"),
                VeshaImage("https://images.unsplash.com/photo-1501612780327-45045538702b?w=300", "Abhimanyu", "Abhimanyu Kalaga"),
                VeshaImage("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=300", "Krishna", "Krishna Sandhana"),
                VeshaImage("https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=300", "Rama", "Baali Vadhe")
            ),
            description = "Gopalakrishna Kurup is one of the finest contemporary Yakshagana artists, known for his graceful and dignified portrayals of noble characters. His Arjuna and Abhimanyu are considered definitive interpretations. He has been a stalwart of the Kateel Mela and has contributed significantly to popularizing Yakshagana among younger audiences.",
            profileImageUrl = "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=400"
        ),
        Artist(
            id = "a5",
            name = "Patla Sathish Shetty",
            nameKannada = "ಪಾತ್ಲ ಸತೀಶ ಶೆಟ್ಟಿ",
            role = "Vesha (Actor)",
            mela = "Mandarthi Mela",
            yearsActive = "1990–Present",
            awards = listOf("Udupi District Rajyotsava Award"),
            famousVeshas = listOf("Duryodhana", "Kichaka", "Bheeshma"),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=300", "Duryodhana", "Gadayuddha"),
                VeshaImage("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=300", "Kichaka", "Kichaka Vadhe"),
                VeshaImage("https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=300", "Bheeshma", "Bheeshma Parva")
            ),
            description = "Patla Sathish Shetty is a powerhouse performer of the Mandarthi Mela, known for his intense and physically demanding portrayals. His Duryodhana is celebrated for its raw energy and emotional depth. He represents the new generation of Yakshagana artists who blend traditional techniques with contemporary stage craft.",
            profileImageUrl = "https://images.unsplash.com/photo-1519345182560-3f2917c472ef?w=400"
        ),
        Artist(
            id = "a6",
            name = "Padmanabha Upadhyaya",
            nameKannada = "ಪದ್ಮನಾಭ ಉಪಾಧ್ಯಾಯ",
            role = "Bhagavata (Lead Singer)",
            mela = "Saligrama Mela",
            yearsActive = "1995–Present",
            awards = listOf("Yakshagana Bhagavata Ratna"),
            famousVeshas = emptyList(),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1501612780327-45045538702b?w=300", "Concert", "Annual Festival"),
                VeshaImage("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=300", "Recording", "Studio Session")
            ),
            description = "Padmanabha Upadhyaya is one of the leading Bhagavatas of the current generation. His training in Carnatic classical music gives his singing a unique richness. As the lead singer of Saligrama Mela, he has been instrumental in maintaining the troupe's high musical standards.",
            profileImageUrl = "https://images.unsplash.com/photo-1463453091185-61582044d556?w=400"
        ),
        Artist(
            id = "a7",
            name = "Kota Shivananda",
            nameKannada = "ಕೋಟ ಶಿವಾನಂದ",
            role = "Maddalegara (Drummer)",
            mela = "Perdoor Mela",
            yearsActive = "1988–Present",
            awards = listOf("Karnataka Sangeetha Nritya Academy Award"),
            famousVeshas = emptyList(),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=300", "Maddala Performance", "Live Show"),
                VeshaImage("https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=300", "Rhythm Session", "Workshop")
            ),
            description = "Kota Shivananda is a master Maddalegara (Maddala drummer) whose rhythmic expertise forms the heartbeat of every Yakshagana performance. The Maddala, a barrel-shaped drum, requires extraordinary skill and stamina, and Shivananda's command over complex talas (rhythmic patterns) is unmatched in contemporary Yakshagana.",
            profileImageUrl = "https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?w=400"
        ),
        Artist(
            id = "a8",
            name = "Harinarayana Bhat Soorinje",
            nameKannada = "ಹರಿನಾರಾಯಣ ಭಟ್ ಸೂರಿಂಜೆ",
            role = "Vesha (Actor) & Director",
            mela = "Hosanadka Mela",
            yearsActive = "1982–Present",
            awards = listOf("Padma Shri Nominee", "Karnataka Rajyotsava Award"),
            famousVeshas = listOf("Keechaka", "Dushasana", "Banasura", "Narakasura"),
            veshaImages = listOf(
                VeshaImage("https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=300", "Keechaka", "Keechaka Vadhe"),
                VeshaImage("https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=300", "Dushasana", "Draupadi Vastrapaharana"),
                VeshaImage("https://images.unsplash.com/photo-1501612780327-45045538702b?w=300", "Banasura", "Banasura Kalaga"),
                VeshaImage("https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=300", "Narakasura", "Narakasura Vadhe"),
                VeshaImage("https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=300", "Award Function", "Felicitation")
            ),
            description = "Harinarayana Bhat Soorinje is a versatile artist who excels both as a performer and a director. His ability to choreograph elaborate fight sequences and dance numbers while delivering powerful dialogue has made him a complete Yakshagana artist. He has directed some of the most commercially successful productions in modern Yakshagana history.",
            profileImageUrl = "https://images.unsplash.com/photo-1504257432389-52343af06ae3?w=400"
        )
    )

    fun getArtistById(artistId: String): Artist? {
        return getArtists().find { it.id == artistId }
    }

    // ─── RADIO TRACKS ───────────────────────────────────────────

    fun getRadioTracks(): List<RadioTrack> = listOf(
        RadioTrack(
            "r1", "Kaurava Sabhapravesham – Entry Dialogue",
            "Chittani Ramachandra Hegde",
            "The legendary entry dialogue of Kaurava, where Duryodhana announces his arrival at the sabha with thunderous authority.",
            "4:32", "Dialogue",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
            "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=200"
        ),
        RadioTrack(
            "r2", "Bhasmasura Mohini – Singing",
            "Kalinga Navada",
            "Beautiful rendition of the story of Bhasmasura's deception by Mohini. The Bhagavata's voice guides the entire narrative.",
            "6:15", "Song",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3",
            "https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?w=200"
        ),
        RadioTrack(
            "r3", "Talamaddale – Sheni vs Samaga",
            "Sheni Gopalakrishna Bhat",
            "A legendary Talamaddale debate between two intellectual giants discussing the philosophy of dharma in the Mahabharata.",
            "12:48", "Talamaddale",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3",
            "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=200"
        ),
        RadioTrack(
            "r4", "Panchavati – Forest Scene",
            "Kalinga Navada",
            "The haunting rendition of Rama's arrival at Panchavati forest. The Bhagavata creates the atmosphere of the dense forest through melody alone.",
            "5:20", "Song",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-4.mp3",
            "https://images.unsplash.com/photo-1501612780327-45045538702b?w=200"
        ),
        RadioTrack(
            "r5", "Abhimanyu Kalaga – War Cry",
            "Gopalakrishna Kurup",
            "Abhimanyu's powerful war cry before entering the Chakravyuha. A moment of supreme courage and youthful valor.",
            "3:45", "Dialogue",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-5.mp3",
            "https://images.unsplash.com/photo-1459749411175-04bf5292ceea?w=200"
        ),
        RadioTrack(
            "r6", "Devi Mahatme – Invocation",
            "Padmanabha Upadhyaya",
            "The opening invocation of Devi Mahatme, calling upon the divine mother. A sublime musical experience.",
            "7:30", "Song",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-6.mp3",
            "https://images.unsplash.com/photo-1506905925346-21bda4d32df4?w=200"
        ),
        RadioTrack(
            "r7", "Gadayuddha – Final Battle",
            "Chittani Ramachandra Hegde",
            "The climactic mace fight between Bheema and Duryodhana. Chittani's Duryodhana is at his dramatic best.",
            "8:10", "Dialogue",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-7.mp3",
            "https://images.unsplash.com/photo-1533174072545-7a4b6ad7a6c3?w=200"
        ),
        RadioTrack(
            "r8", "Krishna Sandhana – Peace Mission",
            "Gopalakrishna Kurup",
            "Krishna's diplomatic mission to the Kaurava court. A masterclass in dialogue delivery and character portrayal.",
            "9:55", "Dialogue",
            "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-8.mp3",
            "https://images.unsplash.com/photo-1514320291840-2e0a9bf2a9ae?w=200"
        )
    )
}
