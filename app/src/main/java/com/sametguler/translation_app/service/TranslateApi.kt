package com.sametguler.translation_app.service

import com.sametguler.translation_app.model.LanguageResponse
import com.sametguler.translation_app.model.TranslateRequest
import com.sametguler.translation_app.model.TranslateResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface TranslateApi {
    //BASE_URL = https://translation.googleapis.com/

    @GET("language/translate/v2/languages")
    suspend fun getLanguages(
        @Query("key") apiKey: String,
        @Query("target") target: String = "en"
    ): LanguageResponse

    @POST("language/translate/v2")
    suspend fun translateRequest(
        @Query("key") apiKey: String,
        @Body body: TranslateRequest
    ): TranslateResponse

}