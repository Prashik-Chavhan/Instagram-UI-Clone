package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.pc.instagramuiclone.data.model.Story
import com.pc.instagramuiclone.ui.theme.IgDividerLight

@Composable
fun StoriesSection(
    stories: List<Story>,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(start = 8.dp, end = 8.dp, top = 8.dp, bottom = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(stories, key = { it.id }) { story ->
                StoryItem(story = story)
            }
        }
        HorizontalDivider(
            thickness = 0.5.dp,
            color = IgDividerLight
        )
    }
}
