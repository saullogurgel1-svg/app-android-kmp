package org.example.project.models

import kotlinx.serialization.Serializable

@Serializable
data class CensorWords(
    val result: String
)
