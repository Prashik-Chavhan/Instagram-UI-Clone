package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.User
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgButtonSurface
import com.pc.instagramuiclone.ui.theme.IgLinkBlue
import com.pc.instagramuiclone.ui.theme.IgPrimaryText
import com.pc.instagramuiclone.ui.theme.IgSecondaryText

@Composable
fun ProfileHeader(
    user: User,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(IgBackground)
    ) {
        // Avatar & stats row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(86.dp),
                contentAlignment = Alignment.Center
            ) {
                InstagramAvatar(
                    imageRes = user.avatarRes,
                    contentDescription = user.displayName,
                    size = 86.dp,
                    borderWidth = 2.5.dp,
                    borderBrush = InstagramStoryGradient,
                    padding = 4.dp
                )
                AddStoryItem(
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
            }

            Spacer(modifier = Modifier.width(20.dp))

            ProfileStats(
                postsCount = user.postsCount,
                followersCount = user.followersCount,
                followingCount = user.followingCount,
                modifier = Modifier.weight(1f)
            )
        }

        // Display name, category, bio & website link
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
        ) {
            Text(
                text = user.displayName,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontSize = 14.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = IgPrimaryText
                )
            )
            if (user.category.isNotBlank()) {
                Spacer(modifier = Modifier.height(1.dp))
                Text(
                    text = user.category,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.5.sp,
                        lineHeight = 17.sp,
                        color = IgSecondaryText
                    )
                )
            }
            if (user.bio.isNotBlank()) {
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = user.bio,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.5.sp,
                        lineHeight = 18.sp,
                        color = IgPrimaryText
                    )
                )
            }
            if (user.website.isNotBlank()) {
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        painter = painterResource(id = R.drawable.ic_link),
                        contentDescription = "Website",
                        tint = IgLinkBlue,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = user.website,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = IgLinkBlue
                        )
                    )
                }
            }
        }

        // Action buttons: Edit profile, Share profile, Discover people
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            InstagramButton(
                label = "Edit profile",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            InstagramButton(
                label = "Share profile",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(IgButtonSurface)
                    .clickable(onClick = {}),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_add_person),
                    contentDescription = "Discover people",
                    tint = IgPrimaryText,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}
