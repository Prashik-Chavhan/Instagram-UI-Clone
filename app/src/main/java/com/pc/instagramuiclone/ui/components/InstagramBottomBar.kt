package com.pc.instagramuiclone.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.ui.theme.IgBackground
import com.pc.instagramuiclone.ui.theme.IgDividerLight
import com.pc.instagramuiclone.ui.theme.IgPrimaryText

enum class BottomNavTab {
    HOME,
    PROFILE
}

private data class BottomNavItem(
    val contentDescription: String,
    val tab: BottomNavTab? = null,
    @param:DrawableRes val iconRes: Int? = null,
    @param:DrawableRes val selectedIconRes: Int? = iconRes
)

private val bottomNavItems = listOf(
    BottomNavItem(
        contentDescription = "Home",
        tab = BottomNavTab.HOME,
        iconRes = R.drawable.ic_home_outline,
        selectedIconRes = R.drawable.ic_home_filled
    ),
    BottomNavItem(
        contentDescription = "Reels",
        iconRes = R.drawable.ic_reels
    ),
    BottomNavItem(
        contentDescription = "Messages",
        iconRes = R.drawable.ic_messenger
    ),
    BottomNavItem(
        contentDescription = "Search",
        iconRes = R.drawable.ic_search
    ),
    BottomNavItem(
        contentDescription = "Profile",
        tab = BottomNavTab.PROFILE
    )
)

@Composable
fun InstagramBottomBar(
    selectedTab: BottomNavTab,
    @DrawableRes profileAvatarRes: Int,
    onHomeClick: () -> Unit,
    onProfileClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(IgBackground)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(
            thickness = 0.5.dp,
            color = IgDividerLight
        )
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            containerColor = IgBackground,
            contentColor = IgPrimaryText,
            tonalElevation = 0.dp,
            windowInsets = WindowInsets(0, 0, 0, 0)
        ) {
            bottomNavItems.forEach { item ->
                val isSelected = item.tab != null && item.tab == selectedTab
                NavigationBarItem(
                    selected = isSelected,
                    enabled = item.tab != null,
                    onClick = {
                        when (item.tab) {
                            BottomNavTab.HOME -> onHomeClick()
                            BottomNavTab.PROFILE -> onProfileClick()
                            null -> Unit
                        }
                    },
                    alwaysShowLabel = false,
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = IgPrimaryText,
                        unselectedIconColor = IgPrimaryText,
                        disabledIconColor = IgPrimaryText,
                        indicatorColor = Color.Transparent
                    ),
                    icon = {
                        if (item.tab == BottomNavTab.PROFILE) {
                            InstagramAvatar(
                                imageRes = profileAvatarRes,
                                contentDescription = item.contentDescription,
                                size = 28.dp,
                                borderWidth = if (isSelected) 1.6.dp else 0.dp,
                                borderColor = IgPrimaryText,
                                padding = if (isSelected) 2.dp else 1.5.dp
                            )
                        } else {
                            val iconRes = if (isSelected) item.selectedIconRes else item.iconRes
                            if (iconRes != null) {
                                Icon(
                                    painter = painterResource(id = iconRes),
                                    contentDescription = item.contentDescription,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}
