package com.pc.instagramuiclone.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.pc.instagramuiclone.ui.theme.IgBackground

@Composable
fun InstagramAvatar(
    @DrawableRes imageRes: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Dp = 40.dp,
    borderWidth: Dp = 0.dp,
    borderColor: Color = Color.Transparent,
    borderBrush: Brush? = null,
    padding: Dp = 0.dp,
    backgroundColor: Color = IgBackground,
    innerBackgroundColor: Color = IgBackground
) {
    var boxModifier = modifier.size(size)

    if (borderBrush != null) {
        boxModifier = boxModifier.border(width = borderWidth, brush = borderBrush, shape = CircleShape)
    } else if (borderWidth > 0.dp) {
        boxModifier = boxModifier.border(width = borderWidth, color = borderColor, shape = CircleShape)
    }

    if (padding > 0.dp) {
        boxModifier = boxModifier.padding(padding)
    }

    Box(
        modifier = boxModifier,
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(CircleShape)
                .background(innerBackgroundColor)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = contentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .clip(CircleShape)
                    .background(backgroundColor)
            )
        }
    }
}
