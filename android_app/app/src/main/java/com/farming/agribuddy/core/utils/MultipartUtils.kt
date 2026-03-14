package com.farming.agribuddy.core.utils

import android.content.Context
import android.net.Uri
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import java.io.File

fun Context.uriToFile(uri: Uri): File {
    val inputStream = contentResolver.openInputStream(uri)
        ?: throw IllegalArgumentException("Cannot open URI: $uri")

    val tempFile = File(cacheDir, "image_${System.currentTimeMillis()}.jpg")

    tempFile.outputStream().use { output ->
        inputStream.use { input ->
            input.copyTo(output)
        }
    }

    return tempFile
}

fun Uri.toMultipartBody(
    context: Context,
    partName: String = "file"
): MultipartBody.Part {
    val file = context.uriToFile(this)  // uses function #1
    val reqBody = file.asRequestBody("image/*".toMediaTypeOrNull())
    return MultipartBody.Part.createFormData(partName, file.name, reqBody)
}