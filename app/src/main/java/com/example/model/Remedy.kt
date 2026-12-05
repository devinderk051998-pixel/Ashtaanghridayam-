package com.example.model

enum class AppLanguage(val code: String, val displayName: String) {
    HINGLISH("hinglish", "Hinglish"),
    HINDI("hi", "हिन्दी");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: HINGLISH
    }
}

enum class RemedyCategory(
    val displayLabel: String,
    val shortLabel: String,
    val hinglishTagline: String,
    val displayLabelHi: String,
    val shortLabelHi: String,
    val taglineHi: String
) {
    ALL(
        displayLabel = "All",
        shortLabel = "Sabhi",
        hinglishTagline = "Sabhi Nuskhe aur Dinacharya",
        displayLabelHi = "सभी",
        shortLabelHi = "सभी",
        taglineHi = "सभी नुस्खे और दिनचर्या"
    ),
    DINACHARYA(
        displayLabel = "Dinacharya (Daily Routine)",
        shortLabel = "Dinacharya",
        hinglishTagline = "Rozana ki Swasth Aadatein",
        displayLabelHi = "दिनचर्या (दैनिक नियम)",
        shortLabelHi = "दिनचर्या",
        taglineHi = "रोज़ाना की स्वस्थ आदतें"
    ),
    DIGESTION(
        displayLabel = "Digestion (Agni & Pet)",
        shortLabel = "Digestion",
        hinglishTagline = "Jatharagni aur Pet ki Sehat",
        displayLabelHi = "पाचन (अग्नि व पेट)",
        shortLabelHi = "पाचन",
        taglineHi = "जठराग्नि और पेट की सेहत"
    ),
    SARDI_KHANSI(
        displayLabel = "Sardi-Khansi (Respiratory)",
        shortLabel = "Sardi-Khansi",
        hinglishTagline = "Gala, Naak aur Saans ki Care",
        displayLabelHi = "सर्दी-खांसी (श्वसन)",
        shortLabelHi = "सर्दी-खांसी",
        taglineHi = "गला, नाक और सांस की देखभाल"
    ),
    SKIN_HAIR(
        displayLabel = "Skin & Hair",
        shortLabel = "Skin & Hair",
        hinglishTagline = "Twacha aur Baalon ka Posshan",
        displayLabelHi = "त्वचा व बाल",
        shortLabelHi = "त्वचा व बाल",
        taglineHi = "त्वचा और बालों का पोषण"
    ),
    IMMUNITY_RASAYANA(
        displayLabel = "Immunity & Rasayana",
        shortLabel = "Immunity",
        hinglishTagline = "Ojas, Bal aur Rog-Pratirodh",
        displayLabelHi = "इम्युनिटी व रसायन",
        shortLabelHi = "इम्युनिटी",
        taglineHi = "ओजस, बल और रोग-प्रतिरोधक क्षमता"
    );

    fun label(language: AppLanguage): String =
        if (language == AppLanguage.HINDI) displayLabelHi else displayLabel

    fun short(language: AppLanguage): String =
        if (language == AppLanguage.HINDI) shortLabelHi else shortLabel

    fun tagline(language: AppLanguage): String =
        if (language == AppLanguage.HINDI) taglineHi else hinglishTagline
}

data class RemedyTranslationHi(
    val title: String,
    val subtitle: String,
    val sanskritReference: String,
    val sanskritConcept: String,
    val bestTime: String,
    val doshaBalance: String,
    val keywords: List<String>,
    val ingredients: List<String>,
    val preparationAndUsage: List<String>,
    val precautions: String
)

data class Remedy(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: RemedyCategory,
    val sanskritReference: String,
    val sanskritConcept: String,
    val bestTime: String,
    val doshaBalance: String,
    val keywords: List<String>,
    val ingredients: List<String>,
    val preparationAndUsage: List<String>,
    val precautions: String
)

data class LocalizedRemedy(
    val id: String,
    val title: String,
    val subtitle: String,
    val category: RemedyCategory,
    val sanskritReference: String,
    val sanskritConcept: String,
    val bestTime: String,
    val doshaBalance: String,
    val ingredients: List<String>,
    val preparationAndUsage: List<String>,
    val precautions: String
)
