package com.pc.instagramuiclone.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val InstagramLightColorScheme = lightColorScheme(
    primary = IgPrimaryText,
    onPrimary = IgBackground,
    secondary = IgBlue,
    onSecondary = IgBackground,
    background = IgBackground,
    onBackground = IgPrimaryText,
    surface = IgSurface,
    onSurface = IgPrimaryText,
    surfaceVariant = IgButtonSurface,
    onSurfaceVariant = IgSecondaryText,
    outline = IgDivider,
    outlineVariant = IgDividerLight
)

@Composable
fun InstagramUICloneTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = InstagramLightColorScheme,
        typography = InstagramTypography,
        content = content
    )
}
