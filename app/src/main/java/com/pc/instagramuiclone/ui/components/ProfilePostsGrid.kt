package com.pc.instagramuiclone.ui.components

import androidx.annotation.DrawableRes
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
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.ProfileGridItem
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgDividerLight
import com.pc.instagramuiclone.ui.theme.IgImagePlaceholder
import com.pc.instagramuiclone.ui.theme.IgPrimaryText
import com.pc.instagramuiclone.ui.theme.IgTertiaryText

@Composable
fun ProfilePostsGrid(
    items: List<ProfileGridItem>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(IgBackground)
    ) {
        ProfileTabsRow()

        val rows = items.chunked(3)
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(1.5.dp)
        ) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(1.5.dp)
                ) {
                    rowItems.forEach { item ->
                        ProfileGridTile(
                            item = item,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    repeat(3 - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileTabsRow() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ProfileTabIcon(
                iconRes = R.drawable.ic_grid,
                contentDescription = "Posts",
                selected = true,
                modifier = Modifier.weight(1f)
            )
            ProfileTabIcon(
                iconRes = R.drawable.ic_reels,
                contentDescription = "Reels",
                selected = false,
                modifier = Modifier.weight(1f)
            )
            ProfileTabIcon(
                iconRes = R.drawable.ic_tagged,
                contentDescription = "Tagged",
                selected = false,
                modifier = Modifier.weight(1f)
            )
        }
        HorizontalDivider(
            thickness = 0.5.dp,
            color = IgDividerLight
        )
    }
}

@Composable
private fun ProfileTabIcon(
    @DrawableRes iconRes: Int,
    contentDescription: String,
    selected: Boolean,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.height(44.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = contentDescription,
                tint = if (selected) IgPrimaryText else IgTertiaryText,
                modifier = Modifier.size(23.dp)
            )
        }
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.5.dp)
                .background(if (selected) IgPrimaryText else Color.Transparent)
        )
    }
}

@Composable
private fun ProfileGridTile(
    item: ProfileGridItem,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .aspectRatio(1f)
            .background(IgImagePlaceholder)
    ) {
        Image(
            painter = painterResource(id = item.imageRes),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        if (item.isCarousel || item.isReel) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(36.dp)
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color(0x4D000000), Color.Transparent)
                        )
                    )
            )
            Icon(
                painter = painterResource(
                    id = if (item.isReel) R.drawable.ic_reels_filled else R.drawable.ic_carousel
                ),
                contentDescription = if (item.isReel) "Reel" else "Multiple photos",
                tint = Color.Unspecified,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(7.dp)
                    .size(if (item.isReel) 18.dp else 16.dp)
            )
        }
    }
}
