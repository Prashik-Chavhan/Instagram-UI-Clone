package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.ui.theme.IgPrimaryText

@Composable
fun InstagramStatItem(
    value: String,
    label: String,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                fontSize = 17.5.sp,
                lineHeight = 20.sp,
                fontWeight = FontWeight.Bold,
                color = IgPrimaryText
            )
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(
                fontSize = 13.sp,
                lineHeight = 16.sp,
                fontWeight = FontWeight.Normal,
                color = IgPrimaryText
            )
        )
    }
}

@Composable
fun ProfileStats(
    postsCount: Int,
    followersCount: String,
    followingCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        InstagramStatItem(
            value = postsCount.toString(),
            label = "posts",
            modifier = Modifier.weight(1f)
        )
        InstagramStatItem(
            value = followersCount,
            label = "followers",
            modifier = Modifier.weight(1f)
        )
        InstagramStatItem(
            value = followingCount.toString(),
            label = "following",
            modifier = Modifier.weight(1f)
        )
    }
}
