package com.sametguler.translation_app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.sametguler.translation_app.model.LanguageItem
import com.sametguler.translation_app.model.TranslateRequest
import com.sametguler.translation_app.model.TranslateResponse
import com.sametguler.translation_app.model.TranslatedText
import com.sametguler.translation_app.model.TranslationData
import com.sametguler.translation_app.service.TranslateApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class TranslateViewModel(application: Application) : AndroidViewModel(application) {
    private val _languageList = MutableStateFlow<List<LanguageItem>>(emptyList())
    val languageList: StateFlow<List<LanguageItem>> = _languageList

    private val _result =
        MutableStateFlow("")

    val result: StateFlow<String> = _result
    val BASE_URL = "https://translation.googleapis.com/"
    val API_KEY = "AIzaSyAsHZCEkW-92_s5LzUKSSkf6uuWKdqvTmQ"

    val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build().create(TranslateApi::class.java)

    fun clearResult() {
        viewModelScope.launch {
            _result.value = ""
        }
    }

    fun translate(text: String, source: String, target: String) {
        viewModelScope.launch {
            val request = TranslateRequest(q = text, source = source, target = target)
            val response = retrofit.translateRequest(apiKey = API_KEY, body = request)
            _result.value = response.data.translations.firstOrNull()?.translatedText ?: ""
        }
    }

    fun getLanguage() {
        viewModelScope.launch {
            _languageList.value = retrofit.getLanguages(apiKey = API_KEY).data.languages
        }
    }

}