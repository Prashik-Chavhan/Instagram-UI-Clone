package com.pc.instagramuiclone.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.pc.instagramuiclone.data.model.Post
import com.pc.instagramuiclone.data.model.Story
import com.pc.instagramuiclone.data.sample.SampleData
import com.pc.instagramuiclone.ui.components.BottomNavTab
import com.pc.instagramuiclone.ui.components.InstagramBottomBar
import com.pc.instagramuiclone.ui.components.InstagramScreenContainer
import com.pc.instagramuiclone.ui.components.InstagramTopBar
import com.pc.instagramuiclone.ui.components.PostCard
import com.pc.instagramuiclone.ui.components.StoriesSection
import com.pc.instagramuiclone.ui.theme.InstagramUICloneTheme

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    stories: List<Story> = SampleData.stories,
    posts: List<Post> = SampleData.feedPosts
) {
    InstagramScreenContainer(modifier = modifier) {
        InstagramTopBar(
            showRightBadge = true
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            item(key = "stories_section") {
                StoriesSection(stories = stories)
            }

            items(
                items = posts,
                key = { it.id }
            ) { post ->
                PostCard(post = post)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    InstagramUICloneTheme {
        Column(modifier = Modifier.fillMaxSize()) {
            HomeScreen(modifier = Modifier.weight(1f))
            InstagramBottomBar(
                selectedTab = BottomNavTab.HOME,
                profileAvatarRes = SampleData.currentUser.avatarRes,
                onHomeClick = {},
                onProfileClick = {}
            )
        }
    }
}
