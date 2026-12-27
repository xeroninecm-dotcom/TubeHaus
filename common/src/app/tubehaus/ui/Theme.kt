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

// EnhanceYT: a precise, dark-only Material 3 look. Near-black backgrounds, neutral gray
// surfaces, crisp white type and one red accent. No tinted grays, no heavy gradients.
val Red = Color(0xFFFF0033)
/** kept for source compatibility: the accent is now EnhanceYT red */
val Blue = Red
/** EnhanceYT red: the brand accent, selection colour and progress colour */
val Teal = Red
/** lighter red for links and highlighted text on black */
val EnhanceTurquoiseBright = Color(0xFFFF8A80)
/** text and icons placed on a red fill */
val OnEnhance = Color(0xFFFFFFFF)

/** the accent of "you are here", switches that are on, and progress: always EnhanceYT red */
val accent: Color
    @Composable @ReadOnlyComposable get() = Teal

/** the colour of links in descriptions, comments and posts: a light red on black */
val linkBlue: Color
    @Composable @ReadOnlyComposable get() = EnhanceTurquoiseBright

/** the soft red behind the open tab and the chosen section */
val accentSoft: Color
    @Composable @ReadOnlyComposable get() = Teal.copy(alpha = 0.16f)

/** kept for source compatibility with the old look selector; always the EnhanceYT design */
val LocalLook = androidx.compose.runtime.compositionLocalOf { 0 }

// The EnhanceYT palette: background #0B0B0B, surface #141414, elevated surface #1C1C1C,
// accent #FF0033, primary text #FFFFFF, secondary text #AAAAAA.
private val enhance = darkColorScheme(
    primary = Teal, onPrimary = OnEnhance,
    primaryContainer = Color(0xFF3D0A14), onPrimaryContainer = Color(0xFFFFDADF),
    secondary = EnhanceTurquoiseBright, onSecondary = Color(0xFF3A0910),
    secondaryContainer = Color(0xFF2E1418), onSecondaryContainer = Color(0xFFFFDADF),
    tertiary = Color(0xFFE7BDBB), onTertiary = Color(0xFF442A27),
    background = Color(0xFF0B0B0B), onBackground = Color(0xFFFFFFFF),
    surface = Color(0xFF141414), onSurface = Color(0xFFFFFFFF),
    surfaceVariant = Color(0xFF1C1C1C), onSurfaceVariant = Color(0xFFAAAAAA),
    surfaceContainerLowest = Color(0xFF0B0B0B), surfaceContainerLow = Color(0xFF101010),
    surfaceContainer = Color(0xFF141414), surfaceContainerHigh = Color(0xFF1C1C1C),
    surfaceContainerHighest = Color(0xFF242424),
    surfaceTint = Teal,
    outline = Color(0xFF2E2E2E), outlineVariant = Color(0xFF232323),
    inverseSurface = Color(0xFFEDEDED), inverseOnSurface = Color(0xFF121212),
    inversePrimary = Color(0xFF9E1C2A),
    error = Color(0xFFFF6B6B), onError = Color(0xFF330000),
    scrim = Color(0xFF000000),
)

/** the web's type: bold titles drawn a touch tighter, quiet details, clear section labels */
private fun type(f: FontFamily?): Typography {
    val d = Typography()
    fun TextStyle.f() = if (f != null) copy(fontFamily = f) else this
    return Typography(
        displayLarge = d.displayLarge.f(), displayMedium = d.displayMedium.f(), displaySmall = d.displaySmall.f(),
        headlineLarge = d.headlineLarge.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.4).sp).f(),
        headlineMedium = d.headlineMedium.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.3).sp).f(),
        headlineSmall = d.headlineSmall.copy(fontWeight = FontWeight.Bold, letterSpacing = (-0.2).sp).f(),
        titleLarge = TextStyle(fontSize = 21.sp, fontWeight = FontWeight.Bold, lineHeight = 28.sp, letterSpacing = (-0.2).sp).f(),
        titleMedium = TextStyle(fontSize = 16.sp, fontWeight = FontWeight.SemiBold, lineHeight = 22.sp).f(),
        titleSmall = TextStyle(fontSize = 15.sp, fontWeight = FontWeight.SemiBold, lineHeight = 21.sp).f(),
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

/** restrained Material 3 rounding: controls 10, cards 16, sheets and dialogs 24 */
private fun shapes() = Shapes(
    extraSmall = Round(10.dp),
    small = Round(12.dp),
    medium = Round(16.dp),
    large = Round(22.dp),
    extraLarge = Round(28.dp),
)

/**
 * How things move (the Material 3 motion tokens): short for presses and small things, medium for
 * pages, long for big surfaces. Pages arrive on the emphasized curve: quick out, a soft landing.
 */
object Motion {
    const val SHORT = 120
    const val MEDIUM = 200
    const val LONG = 300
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
    // EnhanceYT is intentionally dark-only. Keep the existing function signature so platform
    // entry points remain source-compatible, but never allow system appearance, wallpaper
    // colours or stored preferences to switch to light.
    val scheme = enhance
    val typography = androidx.compose.runtime.remember(font) { type(font) }
    androidx.compose.runtime.CompositionLocalProvider(LocalLook provides 0) {
        val shapes = androidx.compose.runtime.remember(Corners.k) { shapes() }
        MaterialTheme(colorScheme = scheme, typography = typography, shapes = shapes, content = content)
    }
}
