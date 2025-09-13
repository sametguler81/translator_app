package com.sametguler.translation_app.model

import com.google.gson.annotations.SerializedName

data class TranslateRequest(
    val q: String,
    val source: String,
    val target: String,
    val format: String = "text"
)

data class TranslateResponse(
    @SerializedName("data")
    val data: TranslationData
)

data class TranslationData(
    @SerializedName("translations")
    val translations: List<TranslatedText>
)

data class TranslatedText(
    @SerializedName("translatedText")
    val translatedText: String
)

data class LanguageResponse(
    @SerializedName("data")
    val data: LanguageData
)

data class LanguageData(
    @SerializedName("languages")
    val languages: List<LanguageItem>
)

data class LanguageItem(
    @SerializedName("language")
    val language: String,
    @SerializedName("name")
    val name: String,
)