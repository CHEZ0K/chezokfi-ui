package com.quackify.compose.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 */
object EncoreColors {
    val Green = Color(0xFFFFB454)
    val GreenLight = Color(0xFFFFD08A)
    val GreenDark = Color(0xFFE6932E)

    val PureBlack = Color(0xFF000000)

    // The static obsidian defaults: what the dynamic properties below fall
    // back to while Pure Black Mode is off.
    private val DarkBackground = Color(0xFF07070A)
    private val DarkSurface = Color(0xFF0E0E13)

    /**
     * The app background. Reads Pure Black Mode as live state, so flipping
     * the toggle re-renders every surface that paints with it: #000000 with
     * the mode on (AMOLED pixels fully off), the standard gray otherwise.
     */
    val Background: Color
        @Composable
        @ReadOnlyComposable
        get() = if (ThemeOptions.pureBlack) PureBlack else DarkBackground

    /** Section surface on top of the background; black too under Pure Black Mode. */
    val Surface: Color
        @Composable
        @ReadOnlyComposable
        get() = if (ThemeOptions.pureBlack) PureBlack else DarkSurface

    // The static card tones: what non-composable readers (state defaults,
    // color math) keep using when the dynamic properties cannot be read.
    val CardGray = Color(0xFF14141B)            // obsidian card: Floating mini-player, elevated cards
    val CardElevatedGray = Color(0xFF1C1C25)    // obsidian elevated: Dialogs, sheets, bottom navigation

    /** Card surface; black under Pure Black Mode so cards, sheets and menus follow the background. */
    val Card: Color
        @Composable
        @ReadOnlyComposable
        get() = if (ThemeOptions.pureBlack) PureBlack else CardGray

    /** Elevated card surface; black under Pure Black Mode like [Card]. */
    val CardElevated: Color
        @Composable
        @ReadOnlyComposable
        get() = if (ThemeOptions.pureBlack) PureBlack else CardElevatedGray

    val Divider = Color(0xFF2B2B36)         // obsidian hairline: Subtle separators, outlines
    val Outline = Color(0x24FFFFFF)         // warm 14% white outline

    val TextPrimary = Color(0xFFF5F2EB)     // warm off-white high-emphasis
    val TextSecondary = Color(0xFFA7A299)   // warm gray: Subdued artist/metadata text
    val TextDisabled = Color(0xFF6B6761)    // warm muted: Disabled/placeholder text

    val Error = Color(0xFFFF4D5A)
    val Beta = Color(0xFFFFB454)
    val HeartActive = Color(0xFFFF5E5B)
    val ProgressBarBackground = Color(0x33FFFFFF)
    val ScrubberThumb = Color(0xFFFFFFFF)
}

@Immutable
data class EncoreColorScheme(
    val background: Color = Color(0xFF121212),
    val surface: Color = Color(0xFF181818),
    val card: Color = EncoreColors.CardGray,
    val cardElevated: Color = EncoreColors.CardElevatedGray,
    val primary: Color = EncoreColors.Green,
    val onPrimary: Color = EncoreColors.PureBlack,
    val textPrimary: Color = EncoreColors.TextPrimary,
    val textSecondary: Color = EncoreColors.TextSecondary,
    val divider: Color = EncoreColors.Divider,
    val error: Color = EncoreColors.Error
)
