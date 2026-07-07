package com.example.helloworld.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.helloworld.R

/**
 * MINGGU 1 — Typography Material3
 * Konfigurasi tipe teks sesuai Material Design 3 type scale
 */

val Sniglet = FontFamily(
    Font(R.font.sniglet_reg, FontWeight.Normal),
    Font(R.font.sniglet_bold, FontWeight.Bold)
)

val Titilium = FontFamily(
    Font(R.font.titilium_reg, FontWeight.Normal),
    Font(R.font.titilium_bold, FontWeight.Bold),
    Font(R.font.titilium_italic, FontWeight.Normal, style = FontStyle.Italic)
)


val Typography = Typography(
    // Headline besar (judul halaman)
    headlineLarge = TextStyle(
        fontFamily = Sniglet,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    ),
    // Headline sedang (subjudul)
    headlineMedium = TextStyle(
        fontFamily = Titilium,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 32.sp,
        letterSpacing = 0.sp
    ),
    // Body text standar
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.25.sp
    ),
    // Label untuk button
    labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        letterSpacing = 0.1.sp
    )
)
