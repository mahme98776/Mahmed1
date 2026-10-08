package com.example.audio

enum class VoiceEffect(
    val id: String,
    val titleArabic: String,
    val subtitleArabic: String,
    val iconName: String,
    val pitchMultiplier: Float,
    val speedMultiplier: Float,
    val isRobot: Boolean = false,
    val isEcho: Boolean = false
) {
    NORMAL(
        id = "NORMAL",
        titleArabic = "صوت طبيعي",
        subtitleArabic = "صوتك الحقيقي بدون تعديل",
        iconName = "mic",
        pitchMultiplier = 1.0f,
        speedMultiplier = 1.0f
    ),
    DEEP(
        id = "DEEP",
        titleArabic = "سينمائي ضخم",
        subtitleArabic = "طبقة عميقة وفخمة للوثائقيات",
        iconName = "record_voice_over",
        pitchMultiplier = 0.72f,
        speedMultiplier = 0.9f
    ),
    CHIPMUNK(
        id = "CHIPMUNK",
        titleArabic = "كرتون / سنجاب",
        subtitleArabic = "صوت رفيع ومرح للشخصيات الكرتونية",
        iconName = "face",
        pitchMultiplier = 1.65f,
        speedMultiplier = 1.15f
    ),
    ROBOT(
        id = "ROBOT",
        titleArabic = "روبوت آلي",
        subtitleArabic = "نبرة سايبر إلكترونية لأفلام الخيال",
        iconName = "smart_toy",
        pitchMultiplier = 0.85f,
        speedMultiplier = 0.95f,
        isRobot = true
    ),
    ECHO(
        id = "ECHO",
        titleArabic = "استوديو وصدى",
        subtitleArabic = "تردد صوتي سينمائي فسيح",
        iconName = "surround_sound",
        pitchMultiplier = 1.05f,
        speedMultiplier = 1.0f,
        isEcho = true
    ),
    FEMALE_VOICE(
        id = "FEMALE_VOICE",
        titleArabic = "تحويل لصوت أنثوي",
        subtitleArabic = "طبقة ناعمة ورقيقة تحول صوت الذكر لأنثى",
        iconName = "female",
        pitchMultiplier = 1.50f,
        speedMultiplier = 1.05f
    ),
    MALE_VOICE(
        id = "MALE_VOICE",
        titleArabic = "تحويل لصوت رجالي",
        subtitleArabic = "طبقة عميقة وجهورية تحول صوت الأنثى لذكر",
        iconName = "male",
        pitchMultiplier = 0.70f,
        speedMultiplier = 0.95f
    ),
    AUTO_GENDER(
        id = "AUTO_GENDER",
        titleArabic = "تحويل تلقائي ذكي",
        subtitleArabic = "يكتشف نبرتك ويحولها تلقائياً للجنس المعاكس",
        iconName = "auto_awesome",
        pitchMultiplier = 1.0f,
        speedMultiplier = 1.0f
    ),
    RADIO(
        id = "RADIO",
        titleArabic = "مذياع كلاسيكي",
        subtitleArabic = "مؤثر راديو قديم مع فلتر الترددات",
        iconName = "radio",
        pitchMultiplier = 1.15f,
        speedMultiplier = 1.05f
    ),
    ANIME_WORLD(
        id = "ANIME_WORLD",
        titleArabic = "صوت عالم الأنمي",
        subtitleArabic = "نبرة معلق حماسية سريعة للملخصات والأكشن",
        iconName = "bolt",
        pitchMultiplier = 1.05f,
        speedMultiplier = 1.08f
    ),
    MOKHTAR_KOKLY(
        id = "MOKHTAR_KOKLY",
        titleArabic = "صوت مختار كوكلي",
        subtitleArabic = "قرار مصري عميق وساخر لملخصات الأفلام",
        iconName = "sentiment_very_satisfied",
        pitchMultiplier = 0.90f,
        speedMultiplier = 0.98f
    ),
    BULMA_ANIME(
        id = "BULMA_ANIME",
        titleArabic = "صوت بولما (دراغون بول)",
        subtitleArabic = "سوبرانو أنمي حاد ورنان للشخصيات الكرتونية",
        iconName = "auto_awesome",
        pitchMultiplier = 1.48f,
        speedMultiplier = 1.05f
    ),
    MR_PRESTIGE(
        id = "MR_PRESTIGE",
        titleArabic = "صوت مستر برستيج (يوتيوب)",
        subtitleArabic = "استنساخ حقيقي: أداء سردي مصري فخم وكاريزمي لقصص الأنمي",
        iconName = "military_tech",
        pitchMultiplier = 0.94f,
        speedMultiplier = 1.02f
    ),
    ANIME_ROOM_PLUS(
        id = "ANIME_ROOM_PLUS",
        titleArabic = "صوت أنمي روم بلس (يوتيوب)",
        subtitleArabic = "استنساخ حقيقي: تلخيص درامي سينمائي دافئ بتفاصيل عميقة",
        iconName = "smart_display",
        pitchMultiplier = 0.98f,
        speedMultiplier = 1.00f
    ),
    GOKU_ANIME(
        id = "GOKU_ANIME",
        titleArabic = "صوت غوكو (دراغون بول)",
        subtitleArabic = "استنساخ حقيقي: حماسي ملحمي شجاع مع طاقة سوبر سايان",
        iconName = "local_fire_department",
        pitchMultiplier = 1.12f,
        speedMultiplier = 1.06f
    ),
    CHICHI_ANIME(
        id = "CHICHI_ANIME",
        titleArabic = "صوت تشيتشي (دراغون بول)",
        subtitleArabic = "استنساخ حقيقي: نبرة أنثوية شرسة وقوية وسريعة الانفعال",
        iconName = "flash_on",
        pitchMultiplier = 1.36f,
        speedMultiplier = 1.08f
    )
}

enum class BgmStyle(
    val id: String,
    val titleArabic: String,
    val iconEmoji: String
) {
    NONE(
        id = "NONE",
        titleArabic = "بدون موسيقى",
        iconEmoji = "🔇"
    ),
    CINEMATIC(
        id = "CINEMATIC",
        titleArabic = "سينمائي هادئ",
        iconEmoji = "🎬"
    ),
    FUNNY(
        id = "FUNNY",
        titleArabic = "كوميدي مرح",
        iconEmoji = "🎪"
    ),
    DRAMATIC(
        id = "DRAMATIC",
        titleArabic = "دراما وتشويق",
        iconEmoji = "🎻"
    ),
    LOFI(
        id = "LOFI",
        titleArabic = "إيقاع ناعم",
        iconEmoji = "🎧"
    ),
    ORCHESTRAL(
        id = "ORCHESTRAL",
        titleArabic = "أوركسترا حماسية",
        iconEmoji = "🎺"
    )
}
