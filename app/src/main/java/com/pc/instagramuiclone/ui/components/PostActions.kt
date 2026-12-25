package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.ui.theme.IgPrimaryText

@Composable
fun PostActions(
    isLiked: Boolean,
    likesCount: Int,
    commentsCount: Int,
    isBookmarked: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 10.dp)
    ) {
        Row(
            modifier = Modifier.align(Alignment.CenterStart),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PostActionItem(
                painter = painterResource(
                    id = if (isLiked) R.drawable.ic_heart_filled else R.drawable.ic_heart
                ),
                contentDescription = "Like",
                countText = likesCount.toString(),
                tint = Color.Unspecified
            )

            PostActionItem(
                painter = painterResource(id = R.drawable.ic_comment),
                contentDescription = "Comment",
                countText = commentsCount.toString()
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_share),
                contentDescription = "Share",
                tint = IgPrimaryText,
                modifier = Modifier.size(23.dp)
            )
        }

        Icon(
            painter = painterResource(
                id = if (isBookmarked) R.drawable.ic_bookmark_filled else R.drawable.ic_bookmark
            ),
            contentDescription = "Bookmark",
            tint = IgPrimaryText,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .size(24.dp)
        )
    }
}

@Composable
private fun PostActionItem(
    painter: Painter,
    contentDescription: String,
    countText: String,
    tint: Color = IgPrimaryText,
    iconSize: Dp = 24.dp
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painter,
            contentDescription = contentDescription,
            tint = tint,
            modifier = Modifier.size(iconSize)
        )
        Text(
            text = countText,
            style = MaterialTheme.typography.titleSmall.copy(
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = IgPrimaryText
            )
        )
    }
}
