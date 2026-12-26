package app.tubehaus.ui

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ENHANCE: a premium, dark-only look. Pure AMOLED black backgrounds, layered charcoal
// surfaces, crisp white type and a single turquoise accent.
val Red = Color(0xFFFF3D57)
val Blue = Color(0xFF19E3C2)
/** ENHANCE turquoise: the brand accent, selection colour and progress colour */
val Teal = Color(0xFF19E3C2)
/** brighter turquoise for highlighted text and links on black */
val EnhanceTurquoiseBright = Color(0xFF6FF7E3)
/** deepest turquoise used for text on turquoise fills */
val OnEnhance = Color(0xFF00201B)

/** the accent of "you are here", switches that are on, and progress: always ENHANCE turquoise */
val accent: Color
    @Composable @ReadOnlyComposable get() = Teal

/** the colour of links in descriptions, comments and posts: a bright turquoise on black */
val linkBlue: Color
    @Composable @ReadOnlyComposable get() = EnhanceTurquoiseBright

/** the soft turquoise behind the open tab and the chosen section */
val accentSoft: Color
    @Composable @ReadOnlyComposable get() = Teal.copy(alpha = 0.16f)

/** kept for source compatibility with the old look selector; always the ENHANCE design */
val LocalLook = androidx.compose.runtime.compositionLocalOf { 0 }

// The ENHANCE palette. surfaceContainerLowest/background are true black so OLED pixels switch off;
// the charcoal steps are close enough to read as layers, far enough apart to separate cards.
private val enhance = darkColorScheme(
    primary = Teal, onPrimary = OnEnhance,
    primaryContainer = Color(0xFF0B3B35), onPrimaryContainer = Color(0xFFB9FFF2),
    secondary = EnhanceTurquoiseBright, onSecondary = OnEnhance,
    secondaryContainer = Color(0xFF103A34), onSecondaryContainer = Color(0xFFB9FFF2),
    tertiary = Color(0xFF8CEDE0), onTertiary = OnEnhance,
    background = Color(0xFF000000), onBackground = Color(0xFFF2F7F6),
    surface = Color(0xFF000000), onSurface = Color(0xFFF2F7F6),
    surfaceVariant = Color(0xFF121719), onSurfaceVariant = Color(0xFF93A5A1),
    surfaceContainerLowest = Color(0xFF000000), surfaceContainerLow = Color(0xFF0A0D0E),
    surfaceContainer = Color(0xFF101416), surfaceContainerHigh = Color(0xFF161C1E),
    surfaceContainerHighest = Color(0xFF1E2628),
    surfaceTint = Teal,
    outline = Color(0xFF232E30), outlineVariant = Color(0xFF1A2224),
    inverseSurface = Color(0xFFE6EEEC), inverseOnSurface = Color(0xFF0A0D0E),
    inversePrimary = Color(0xFF008C7A),
    error = Color(0xFFFF5A6A), onError = Color(0xFF2A0005),
    scrim = Color(0xFF000000),
)

/** the web's type: bold titles drawn a touch tighter, quiet details, clear section labels */
private fun type(f: FontFamily?): Typography {
    val d = Typography()
    fun TextStyle.f() = if (f != null) copy(fontFamily = f) else this
    return Typography(
        displayLarge = d.displayLarge.f(), displayMedium = d.displayMedium.f(), displaySmall = d.displaySmall.f(),
        headlineLarge = d.headlineLarge.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.7).sp).f(),
        headlineMedium = d.headlineMedium.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.6).sp).f(),
        headlineSmall = d.headlineSmall.copy(fontWeight = FontWeight.ExtraBold, letterSpacing = (-0.4).sp).f(),
        titleLarge = TextStyle(fontSize = 21.sp, fontWeight = FontWeight.ExtraBold, lineHeight = 28.sp, letterSpacing = (-0.45).sp).f(),
        titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp, letterSpacing = (-0.1).sp).f(),
        titleSmall = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold, lineHeight = 21.sp, letterSpacing = (-0.1).sp).f(),
        bodyLarge = TextStyle(fontSize = 16.sp, lineHeight = 23.sp).f(),
        bodyMedium = TextStyle(fontSize = 14.sp, lineHeight = 20.sp).f(),
        bodySmall = TextStyle(fontSize = 13.sp, lineHeight = 18.sp).f(),
        labelLarge = TextStyle(fontSize = 14.sp, fontWeight = FontWeight.SemiBold, letterSpacing = 0.1.sp).f(),
        labelMedium = TextStyle(fontSize = 12.sp, fontWeight = FontWeight.SemiBold, lineHeight = 16.sp, letterSpacing = 0.2.sp).f(),
        labelSmall = TextStyle(fontSize = 11.sp, fontWeight = FontWeight.Medium, lineHeight = 14.sp, letterSpacing = 0.3.sp).f(),
    )
}

/**
 * Settings → Display → Corners: every rounded corner in the app times [k], from square (0) to
 * twice as round (2); a pill (50%) stays a pill unless the corners are square.
 */
object Corners {
    var k by androidx.compose.runtime.mutableFloatStateOf(1f)
}

fun Round(size: Dp): RoundedCornerShape = RoundedCornerShape(size * Corners.k)
fun Round(percent: Int): RoundedCornerShape = RoundedCornerShape(if (Corners.k == 0f) 0 else percent)
fun Round(topStart: Dp = 0.dp, topEnd: Dp = 0.dp, bottomEnd: Dp = 0.dp, bottomStart: Dp = 0.dp): RoundedCornerShape {
    val k = Corners.k
    return RoundedCornerShape(topStart * k, topEnd * k, bottomEnd * k, bottomStart * k)
}

/** generous rounding: controls 14, cards 20, sheets and dialogs 28 */
private fun shapes() = Shapes(
    extraSmall = Round(14.dp),
    small = Round(16.dp),
    medium = Round(20.dp),
    large = Round(28.dp),
    extraLarge = Round(32.dp),
)

/**
 * How things move (the Material 3 motion tokens): short for presses and small things, medium for
 * pages, long for big surfaces. Pages arrive on the emphasized curve: quick out, a soft landing.
 */
object Motion {
    const val SHORT = 150
    const val MEDIUM = 250
    const val LONG = 350
    val standard = CubicBezierEasing(0.2f, 0f, 0f, 1f)
    val emphasizedIn = CubicBezierEasing(0.05f, 0.7f, 0.1f, 1f)
    val emphasizedOut = CubicBezierEasing(0.3f, 0f, 0.8f, 0.15f)
    /** the web's --e-out: things that arrive (pages, cards) */
    val out = CubicBezierEasing(0.2f, 0.8f, 0.2f, 1f)
}

@Composable
fun TubeTheme(mode: Int, wallpaper: ((Boolean) -> ColorScheme?)? = null, font: FontFamily? = null, look: Int = 0, night: Int = 2,
              corners: Int = 100, content: @Composable () -> Unit) {
    (corners.coerceIn(0, 200) / 100f).let { if (Corners.k != it) Corners.k = it }
    // ENHANCE is intentionally dark-only. Keep the existing function signature so platform
    // entry points remain source-compatible, but never allow system appearance, wallpaper
    // colours or stored preferences to switch to light.
    val scheme = enhance
    val typography = androidx.compose.runtime.remember(font) { type(font) }
    androidx.compose.runtime.CompositionLocalProvider(LocalLook provides 0) {
        val shapes = androidx.compose.runtime.remember(Corners.k) { shapes() }
        MaterialTheme(colorScheme = scheme, typography = typography, shapes = shapes, content = content)
    }
}
