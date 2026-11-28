package com.paceo.app.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// Not: Nunito yazı tipi sonradan eklenecek. Şimdilik sistem yazı tipi kalın ağırlıkla kullanılıyor.
val PaceoTypography = Typography(
    headlineLarge = TextStyle(fontWeight = FontWeight.Black, fontSize = 28.sp),
    titleMedium = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 18.sp),
    bodyMedium = TextStyle(fontWeight = FontWeight.Bold, fontSize = 15.sp),
    labelLarge = TextStyle(fontWeight = FontWeight.Black, fontSize = 19.sp, letterSpacing = 1.sp),
)
