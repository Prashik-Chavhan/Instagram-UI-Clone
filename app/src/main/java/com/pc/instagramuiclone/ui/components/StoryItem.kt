package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.Story
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgPrimaryText
import com.pc.instagramuiclone.ui.theme.IgSecondaryText
import com.pc.instagramuiclone.ui.theme.IgSeenRing
import com.pc.instagramuiclone.ui.theme.IgStoryMagenta
import com.pc.instagramuiclone.ui.theme.IgStoryOrange
import com.pc.instagramuiclone.ui.theme.IgStoryPink
import com.pc.instagramuiclone.ui.theme.IgStoryPurple
import com.pc.instagramuiclone.ui.theme.IgStoryRed
import com.pc.instagramuiclone.ui.theme.IgStoryYellow

val InstagramStoryGradient: Brush = Brush.linearGradient(
    colors = listOf(
        IgStoryYellow,
        IgStoryOrange,
        IgStoryRed,
        IgStoryPink,
        IgStoryMagenta,
        IgStoryPurple
    ),
    start = Offset(0f, 180f),
    end = Offset(180f, 0f)
)

private val CloseFriendsGreen = Color(0xFF1CD14F)

@Composable
fun StoryItem(
    story: Story,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(90.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(84.dp),
            contentAlignment = Alignment.Center
        ) {
            val borderWidth: Dp
            val borderColor: Color
            val borderBrush: Brush?
            val innerPadding: Dp

            when {
                story.isCloseFriend && story.hasUnseenStory -> {
                    borderWidth = 2.6.dp
                    borderColor = CloseFriendsGreen
                    borderBrush = null
                    innerPadding = 4.dp
                }

                story.hasUnseenStory -> {
                    borderWidth = 2.6.dp
                    borderColor = Color.Transparent
                    borderBrush = InstagramStoryGradient
                    innerPadding = 4.dp
                }

                story.isYourStory -> {
                    borderWidth = 0.dp
                    borderColor = Color.Transparent
                    borderBrush = null
                    innerPadding = 3.dp
                }

                else -> {
                    borderWidth = 1.2.dp
                    borderColor = IgSeenRing
                    borderBrush = null
                    innerPadding = 4.dp
                }
            }

            InstagramAvatar(
                imageRes = story.avatarRes,
                contentDescription = story.username,
                size = 84.dp,
                borderWidth = borderWidth,
                borderColor = borderColor,
                borderBrush = borderBrush,
                padding = innerPadding
            )

            if (story.isYourStory) {
                AddStoryItem(
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
            }
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = story.username,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = 11.5.sp,
                color = if (story.isYourStory || !story.hasUnseenStory) IgSecondaryText else IgPrimaryText
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(74.dp)
        )
    }
}

@Composable
fun AddStoryItem(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .offset(x = (-2).dp, y = (-2).dp)
            .size(24.dp)
            .clip(CircleShape)
            .background(IgBackground)
            .padding(2.dp)
            .clip(CircleShape)
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_plus),
            contentDescription = "Add story",
            tint = Color.White,
            modifier = Modifier.size(13.dp)
        )
    }
}