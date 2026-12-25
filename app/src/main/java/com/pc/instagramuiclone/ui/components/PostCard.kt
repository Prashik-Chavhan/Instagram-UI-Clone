package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.Post
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgBlue
import com.pc.instagramuiclone.ui.theme.IgImagePlaceholder
import com.pc.instagramuiclone.ui.theme.IgLinkBlue
import com.pc.instagramuiclone.ui.theme.IgPrimaryText
import com.pc.instagramuiclone.ui.theme.IgSeenRing
import com.pc.instagramuiclone.ui.theme.IgTertiaryText

@Composable
fun PostCard(
    post: Post,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(IgBackground)
    ) {
        // Post author header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 12.dp, end = 8.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            InstagramAvatar(
                imageRes = post.authorAvatarRes,
                contentDescription = post.username,
                size = 40.dp,
                borderWidth = 1.6.dp,
                borderBrush = InstagramStoryGradient,
                padding = 2.6.dp,
                backgroundColor = IgImagePlaceholder
            )

            Spacer(modifier = Modifier.width(6.dp))

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(1.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = post.username,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = IgPrimaryText
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (post.isVerified) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.ic_verified),
                            contentDescription = "Verified",
                            tint = Color.Unspecified,
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
                if (!post.location.isNullOrBlank()) {
                    Text(
                        text = post.location,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontSize = 11.5.sp,
                            lineHeight = 14.sp,
                            color = IgPrimaryText
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            Icon(
                painter = painterResource(id = R.drawable.ic_more_vert),
                contentDescription = "More options",
                tint = IgPrimaryText,
                modifier = Modifier
                    .padding(4.dp)
                    .size(20.dp)
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(4f / 5f)
                .background(IgImagePlaceholder)
        ) {
            Image(
                painter = painterResource(id = post.imageRes),
                contentDescription = post.caption,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            if (post.isCarousel && post.carouselCount > 1) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color(0xB31A1A1A))
                        .padding(horizontal = 9.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "1/${post.carouselCount}",
                        color = Color.White,
                        fontSize = 11.5.sp,
                        lineHeight = 13.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
        if (post.isCarousel && post.carouselCount > 1) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally)
            ) {
                repeat(post.carouselCount.coerceAtMost(5)) { index ->
                    val isActive = index == 0
                    Box(
                        modifier = Modifier
                            .size(if (isActive) 6.dp else 5.dp)
                            .clip(CircleShape)
                            .background(if (isActive) IgBlue else IgSeenRing)
                    )
                }
            }
        }

        // Action icons row
        PostActions(
            isLiked = post.isLiked,
            likesCount = post.likesCount,
            commentsCount = post.commentsCount,
            isBookmarked = post.isBookmarked
        )

        // Caption, hashtags, comments link & timestamp
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
        ) {

            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(fontWeight = FontWeight.SemiBold, color = IgPrimaryText)) {
                        append(post.username)
                        append(" ")
                    }
                    withStyle(SpanStyle(color = IgPrimaryText)) {
                        append(post.caption)
                    }
                    if (post.hashtags.isNotEmpty()) {
                        append(" ")
                        withStyle(SpanStyle(color = IgLinkBlue)) {
                            append(post.hashtags.joinToString(" "))
                        }
                    }
                },
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = 13.5.sp,
                    lineHeight = 18.sp
                )
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = post.timestamp,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = 11.sp,
                    color = IgTertiaryText
                )
            )

            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}
