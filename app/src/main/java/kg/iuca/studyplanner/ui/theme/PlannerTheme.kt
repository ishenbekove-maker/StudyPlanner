
package kg.iuca.studyplanner.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Собственная цветовая палитра приложения
private val PlannerColors = darkColorScheme(
    primary = Color(0xFF818CF8),
    onPrimary = Color(0xFF101426),
    primaryContainer = Color(0xFF3730A3),
    onPrimaryContainer = Color(0xFFE0E7FF),

    secondary = Color(0xFF38BDF8),
    onSecondary = Color(0xFF082F49),

    background = Color(0xFF0F172A),
    onBackground = Color(0xFFF8FAFC),

    surface = Color(0xFF0F172A),
    onSurface = Color(0xFFF8FAFC),

    surfaceVariant = Color(0xFF1E293B),
    onSurfaceVariant = Color(0xFF94A3B8),

    outline = Color(0xFF475569),
    error = Color(0xFFFB7185),
    onError = Color(0xFF4C0519)
)

// Применение собственной темы ко всему интерфейсу
@Composable
fun StudyPlannerDarkTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PlannerColors,
        content = content
    )
}
