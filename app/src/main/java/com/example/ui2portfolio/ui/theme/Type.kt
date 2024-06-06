package com.example.ui2portfolio.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.ui2portfolio.R


val IbmPlexSans = FontFamily(
    Font(R.font.ibm_plex_sans_regular),
    Font(R.font.ibm_plex_sans_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = IbmPlexSans,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp
    ),
    labelSmall = TextStyle(
        fontFamily = IbmPlexSans,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp
    ),
    displayMedium = TextStyle(
        fontFamily = IbmPlexSans,
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp
    )
)