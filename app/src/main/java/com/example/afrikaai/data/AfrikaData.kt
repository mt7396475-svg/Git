package com.example.afrikaai.data

data class LanguageOption(
    val code: String,
    val name: String,
    val nativeName: String,
    val region: String,
    val speechLocale: String
)

data class EssentialPhrase(
    val id: String,
    val category: String,
    val language: String,
    val region: String,
    val english: String,
    val nativeText: String,
    val phonetic: String
)

data class ExploreStory(
    val id: String,
    val title: String,
    val region: String,
    val theme: String,
    val readTime: String,
    val summary: String,
    val keyTerm: String,
    val keyTermMeaning: String,
    val highlights: List<String>
)

data class StarterPrompt(
    val title: String,
    val subtitle: String,
    val prompt: String,
    val focus: String
)

object AfrikaData {
    val SUPPORTED_LANGUAGES = listOf(
        LanguageOption("fr", "French", "Français", "Afrique francophone", "fr-FR"),
        LanguageOption("en", "English", "English", "Pan-African", "en-US"),
        LanguageOption("bm", "Bambara", "Bamanankan", "Mali & Afrique de l’Ouest", "fr-ML"),
        LanguageOption("sw", "Swahili", "Kiswahili", "East Africa", "sw-KE"),
        LanguageOption("yo", "Yoruba", "Èdè Yorùbá", "West Africa", "yo-NG"),
        LanguageOption("zu", "Zulu", "isiZulu", "Southern Africa", "zu-ZA"),
        LanguageOption("am", "Amharic", "አማርኛ", "Horn of Africa", "am-ET"),
        LanguageOption("ha", "Hausa", "Harshen Hausa", "West & Central Africa", "ha-NG"),
        LanguageOption("ig", "Igbo", "Asụsụ Igbo", "West Africa", "ig-NG"),
        LanguageOption("tw", "Twi", "Akan Twi", "Ghana", "ak-GH"),
        LanguageOption("wo", "Wolof", "Wolof", "Senegal & Gambia", "wo-SN"),
        LanguageOption("xh", "Xhosa", "isiXhosa", "South Africa", "xh-ZA")
    )

    val ASK_FOCUS_AREAS = listOf(
        "General",
        "Étudiant",
        "Entrepreneur",
        "Languages",
        "Cities & Travel",
        "Cuisine",
        "Tech & Business"
    )

    val STARTER_PROMPTS = listOf(
        StarterPrompt(
            "Exercice de maths étape par étape",
            "Étudiant · Mathématiques",
            "Explique-moi pas à pas comment résoudre : Un commerçant achète un sac de riz à 18 000 FCFA et veut faire un bénéfice de 20 %. À quel prix doit-il le revendre ?",
            "Étudiant"
        ),
        StarterPrompt(
            "Problème de physique (énergie solaire)",
            "Étudiant · Physique",
            "Explique étape par étape comment calculer l’énergie produite en 5 heures par un panneau solaire de 200 W installé sur une maison à Bamako.",
            "Étudiant"
        ),
        StarterPrompt(
            "Plan & budget de micro-entreprise",
            "Entrepreneur · Budget & Projet",
            "Aide-moi à préparer un budget de démarrage en FCFA et un plan sur 6 mois pour lancer un atelier de jus naturels locaux.",
            "Entrepreneur"
        ),
        StarterPrompt(
            "Three-day Kigali itinerary",
            "Cities & Travel · East Africa",
            "Plan a practical 3-day itinerary in Kigali covering design spaces, coffee culture, and local food.",
            "Cities & Travel"
        ),
        StarterPrompt(
            "Swahili market phrases",
            "Languages · Kenya & Tanzania",
            "Teach me 6 essential Swahili phrases for greeting elders and negotiating respectfully at an open market.",
            "Languages"
        ),
        StarterPrompt(
            "West African rice dishes",
            "Cuisine · Regional Heritage",
            "Compare Nigerian, Ghanaian, and Senegalese Jollof (Thieboudienne) in ingredients and cooking style.",
            "Cuisine"
        )
    )

    val EXPLORE_STORIES = listOf(
        ExploreStory(
            "kigali-design",
            "Civic Design & Green Cities",
            "East Africa · Kigali & Nairobi",
            "Architecture",
            "3 min brief",
            "Contemporary studios across East Africa are pairing compressed earth brick, passive timber louvers, and rain-harvesting courtyards to cool urban civic spaces.",
            "Umuganda",
            "Rwandan community practice of shared civic care and neighborhood stewardship.",
            listOf(
                "Passive cross-ventilation reduces mechanical cooling loads in highland cities.",
                "Local quarry stone and volcanic brick anchor buildings in regional craft.",
                "Shaded public courtyards double as open community gathering rooms."
            )
        ),
        ExploreStory(
            "indigo-craft",
            "Living Indigo & Woven Craft",
            "West Africa · Abeokuta & Kumasi",
            "Textiles",
            "4 min brief",
            "From cassava-paste resist Adire dyeing in Ogun State to narrow-strip Kente weaving, textile workshops preserve visual proverbs in thread and natural dye.",
            "Adire Eleko",
            "Yoruba indigo cloth hand-painted with cassava starch resist motifs before dyeing.",
            listOf(
                "Each geometric pattern carries a spoken proverb, family history, or seasonal blessing.",
                "Natural indigo vats rely on fermented longevity and careful alkaline balance.",
                "Independent cooperatives are connecting heritage weavers directly with contemporary designers."
            )
        ),
        ExploreStory(
            "coffee-ceremony",
            "Buna & Highland Hospitality",
            "Horn of Africa · Addis Ababa & Yirgacheffe",
            "Culinary Heritage",
            "3 min brief",
            "More than a morning drink, the Ethiopian coffee ceremony slows conversation down across three unhurried pours—Abol, Tona, and Baraka.",
            "Jebena",
            "Hand-shaped black clay pot used to brew and pour spiced highland coffee.",
            listOf(
                "Green beans are washed and pan-roasted over embers right before brewing.",
                "Frankincense smoke and fresh rue sprigs frame the gathering with warmth.",
                "The third pour, Baraka, symbolizes blessing and unhurried community."
            )
        )
    )
}
