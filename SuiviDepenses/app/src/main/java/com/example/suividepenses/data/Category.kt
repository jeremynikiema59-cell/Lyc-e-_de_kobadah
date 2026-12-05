package com.example.suividepenses.data

enum class Category(val label: String, val emoji: String) {
    ALIMENTATION("Alimentation", "🍽️"),
    TRANSPORT("Transport", "🚌"),
    LOGEMENT("Logement", "🏠"),
    LOISIRS("Loisirs", "🎬"),
    SANTE("Santé", "💊"),
    AUTRE("Autre", "📦");

    companion object {
        fun fromName(value: String): Category =
            entries.firstOrNull { it.name == value } ?: AUTRE
    }
}
