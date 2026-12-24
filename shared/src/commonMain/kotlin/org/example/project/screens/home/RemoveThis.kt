package org.example.project.screens.home

import androidx.compose.ui.graphics.painter.Painter

data class OfferData(
    val image: Painter,
    val title: String,
    val description: String,
    val value: Double,
    val discount: Int
)
