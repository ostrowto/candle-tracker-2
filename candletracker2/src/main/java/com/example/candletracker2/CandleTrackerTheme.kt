package com.example.candletracker2

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

/**
 * High-contrast Federal Standard Safety / Highway / Coast Guard Blue palette
 * aligned identically with Stock Clock One for consistent ergonomics across devices.
 */
object CtColors {
    // High-contrast crisp foreground whites / pale blues on deep blue cards
    val Cream = Color(0xFFF6FBFF)        // Primary crisp white-blue text / prices / titles
    val CreamSoft = Color(0xFFD6E9FA)    // Secondary bright ice-blue text
    val CreamMuted = Color(0xFF8EB1D6)   // FS 15450 pale sky blue — readable muted labels

    // Vivid cyan / teal highlights
    val Teal = Color(0xFF0090C7)         // FS 15187 vivid cyan-blue (dialog borders, progress)
    val TealDark = Color(0xFF006088)     // FS 15125 deep teal-blue (badge & bar end)
    val TealLight = Color(0xFF47ADD5)    // FS 15200 crisp sky cyan (section headers, anchors)
    val LightBlue = Color(0xFF4A808F)    // FS 15193 Light Blue

    // Primary structural blues
    val Navy = Color(0xFF00477E)         // Primary deep blue
    val NavyDeep = Color(0xFF004472)     // FS 15090 DoT Highway Blue (main backdrop)
    val NavyDarkest = Color(0xFF0F4267)  // FS 15080 Handicap Blue (inner wells / gradient bottom)
    val NavyCard = Color(0xFF09568D)     // FS 15102 OSHA Safety Blue ANA 501 (card & dialog surface)
    val NavyBorder = Color(0xFF3B6BA5)   // FS 15095 Post Office Light Blue (card borders)
    val ClearBlue = Color(0xFF547495)    // FS 15177 Clear Blue
    val SteelBlue = Color(0xFF557792)    // FS 15107 Steel Blue

    // Punchy action / accent blues
    val Indigo = Color(0xFF0067A7)       // FS 15092 OSHA Safety Blue (buttons / chips)
    val IndigoBright = Color(0xFF0065B1) // FS 15180 Blue 85285 (active TF / primary badges)
    val IndigoSoft = Color(0xFF2C5DA3)   // FS 15123 Bright Blue
    val CoastGuard = Color(0xFF0073AD)   // FS 15182 Coast Guard Blue

    // Translucent glass overlays for camera HUD ergonomics
    val HudBackdrop = Color(0xD9004472)  // Deep DoT Highway Blue semi-opaque bar over camera
    val HudCard = Color(0xCC09568D)      // Semi-opaque OSHA Safety Blue card over camera
    val HudWell = Color(0xCC0F4267)      // Semi-opaque inner well over camera
    val DialogScrim = Color(0xB800243F)  // Deep blue scrim behind modal cards

    // Crisp semantic gain / loss / alert colors that pop cleanly on blue
    val Gain = Color(0xFF2CF59B)
    val GainBg = Color(0xFF074D43)
    val SelectedGreen = Color(0xFF34A853)
    val Loss = Color(0xFFFF6B78)
    val LossBg = Color(0xFF591F38)
    val Extended = Color(0xFFFFD452)
    val ExtendedBg = Color(0xFF474122)
    val AlertPurple = Color(0xFFD0A8FF)
    val AlertPurpleBg = Color(0xFF3A245E)

    // Candle bar colors matching Stock Clock One: yellow #FFCC00 -> red #E32934 in final 10%
    val CandleYellow = Color(0xFFFFCC00)
    val CandleRed = Color(0xFFE32934)
    val CandleDarkText = Color(0xFF00243F)
}

private val CandleTracker2ColorScheme = darkColorScheme(
    primary = CtColors.IndigoBright,
    onPrimary = CtColors.Cream,
    secondary = CtColors.Teal,
    onSecondary = CtColors.Cream,
    tertiary = CtColors.TealLight,
    background = CtColors.NavyDeep,
    onBackground = CtColors.Cream,
    surface = CtColors.NavyCard,
    onSurface = CtColors.Cream,
    surfaceVariant = CtColors.Navy,
    onSurfaceVariant = CtColors.CreamMuted,
    outline = CtColors.NavyBorder
)

@Composable
fun CandleTracker2Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = CandleTracker2ColorScheme,
        content = content
    )
}
