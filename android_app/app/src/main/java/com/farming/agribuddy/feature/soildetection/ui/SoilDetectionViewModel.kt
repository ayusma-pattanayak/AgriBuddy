package com.farming.agribuddy.feature.soildetection.ui

import android.content.Context
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.farming.agribuddy.core.utils.toMultipartBody
import com.farming.agribuddy.feature.soildetection.domain.SoilDetectionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SoilDetectionViewModel @Inject constructor(@ApplicationContext private val context: Context, var soilDetectionUseCase: SoilDetectionUseCase) : ViewModel() {

    var imageUri by mutableStateOf<Uri?>(null)
    var soildescription by mutableStateOf("")

    fun setData(uri: Uri, text: String) {
        imageUri = uri
        soildescription = text
    }
    fun analyzeSoil() {
         viewModelScope.launch {
             val multipart = imageUri?.toMultipartBody(context, "file")
                 ?: throw IllegalArgumentException("Image is required")
             soilDetectionUseCase.analyzeSoil(multipart, soildescription)
         }
    }

}