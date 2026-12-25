package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgNotificationRed
import com.pc.instagramuiclone.ui.theme.IgPrimaryText

private val InstagramWordmarkFont = FontFamily(Font(R.font.grand_hotel))

@Composable
fun InstagramTopBar(
    modifier: Modifier = Modifier,
    title: String = "Instagram",
    isWordmark: Boolean = true,
    showDropdownChevron: Boolean = false,
    onTitleClick: () -> Unit = {},
    leftIconRes: Int = R.drawable.ic_plus,
    leftContentDescription: String = "Create",
    onLeftClick: () -> Unit = {},
    rightIconRes: Int = R.drawable.ic_heart,
    rightContentDescription: String = "Notifications",
    showRightBadge: Boolean = false,
    onRightClick: () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        modifier = modifier,
        expandedHeight = 56.dp,
        windowInsets = WindowInsets(0, 0, 0, 0),
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = IgBackground,
            navigationIconContentColor = IgPrimaryText,
            titleContentColor = IgPrimaryText,
            actionIconContentColor = IgPrimaryText
        ),
        navigationIcon = {
            IconButton(onClick = onLeftClick) {
                Icon(
                    painter = painterResource(id = leftIconRes),
                    contentDescription = leftContentDescription,
                    modifier = Modifier.size(26.dp)
                )
            }
        },
        title = {
            if (isWordmark) {
                Text(
                    text = title,
                    fontFamily = InstagramWordmarkFont,
                    fontSize = 33.sp,
                    lineHeight = 36.sp
                )
            } else {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable(onClick = onTitleClick)
                ) {
                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = IgPrimaryText
                    )
                    if (showDropdownChevron) {
                        Spacer(modifier = Modifier.width(4.dp))
                        Icon(
                            painter = painterResource(id = R.drawable.ic_chevron_down),
                            contentDescription = "Switch account",
                            modifier = Modifier.size(16.dp),
                            tint = IgPrimaryText
                        )
                    }
                }
            }
        },
        actions = {
            IconButton(onClick = onRightClick) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        painter = painterResource(id = rightIconRes),
                        contentDescription = rightContentDescription,
                        modifier = Modifier.size(24.dp)
                    )
                    if (showRightBadge) {
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .offset(x = 2.dp, y = (-1).dp)
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(IgBackground)
                                .padding(1.5.dp)
                                .clip(CircleShape)
                                .background(IgNotificationRed)
                        )
                    }
                }
            }
        }
    )
}
