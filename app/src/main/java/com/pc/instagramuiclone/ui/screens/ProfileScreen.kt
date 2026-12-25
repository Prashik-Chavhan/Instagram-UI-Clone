package com.pc.instagramuiclone.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.ProfileGridItem
import com.pc.instagramuiclone.data.model.StoryHighlight
import com.pc.instagramuiclone.data.model.User
import com.pc.instagramuiclone.data.sample.SampleData
import com.pc.instagramuiclone.ui.components.BottomNavTab
import com.pc.instagramuiclone.ui.components.InstagramBottomBar
import com.pc.instagramuiclone.ui.components.InstagramScreenContainer
import com.pc.instagramuiclone.ui.components.InstagramTopBar
import com.pc.instagramuiclone.ui.components.ProfileHeader
import com.pc.instagramuiclone.ui.components.ProfilePostsGrid
import com.pc.instagramuiclone.ui.components.StoryHighlights
import com.pc.instagramuiclone.ui.theme.InstagramUICloneTheme

@Composable
fun ProfileScreen(
    modifier: Modifier = Modifier,
    user: User = SampleData.currentUser,
    highlights: List<StoryHighlight> = SampleData.storyHighlights,
    gridItems: List<ProfileGridItem> = SampleData.profileGridItems,
) {
    InstagramScreenContainer(modifier = modifier) {
        InstagramTopBar(
            title = user.username,
            isWordmark = false,
            showDropdownChevron = true,
            rightIconRes = R.drawable.ic_menu,
            rightContentDescription = "Menu",
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
        ) {
            item(key = "profile_header") {
                ProfileHeader(user = user)
            }
            item(key = "story_highlights") {
                StoryHighlights(highlights = highlights)
            }
            item(key = "profile_grid") {
                ProfilePostsGrid(items = gridItems)
            }
            item(key = "bottom_spacer") {
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun ProfileScreenPreview() {
    InstagramUICloneTheme {
        Column(
            modifier = Modifier.fillMaxSize(),
        ) {
            ProfileScreen(
                modifier = Modifier.weight(1f),
            )
            InstagramBottomBar(
                selectedTab = BottomNavTab.PROFILE,
                profileAvatarRes = SampleData.currentUser.avatarRes,
                onHomeClick = {},
                onProfileClick = {},
            )
        }
    }
}
