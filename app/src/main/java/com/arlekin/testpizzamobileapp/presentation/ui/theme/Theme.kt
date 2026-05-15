package com.arlekin.testpizzamobileapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Active
import com.arlekin.testpizzamobileapp.presentation.ui.theme.AppShapes
import com.arlekin.testpizzamobileapp.presentation.ui.theme.AppTypography
import com.arlekin.testpizzamobileapp.presentation.ui.theme.BackgroundDark
import com.arlekin.testpizzamobileapp.presentation.ui.theme.IconText
import com.arlekin.testpizzamobileapp.presentation.ui.theme.Primary
import com.arlekin.testpizzamobileapp.presentation.ui.theme.SurfaceHighlight

private val ColorScheme = lightColorScheme(
    primary = Primary,
    background = BackgroundDark,
    surface = SurfaceHighlight,
    onPrimary = Active,
    onBackground = Active,
    onSurface = IconText
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
