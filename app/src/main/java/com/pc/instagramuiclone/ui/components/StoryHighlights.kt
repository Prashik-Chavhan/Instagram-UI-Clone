package com.pc.instagramuiclone.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.pc.instagramuiclone.data.model.StoryHighlight
import com.pc.instagramuiclone.ui.theme.IgHighlightBorder
import com.pc.instagramuiclone.ui.theme.IgImagePlaceholder
import com.pc.instagramuiclone.ui.theme.IgPrimaryText

@Composable
fun StoryHighlights(
    highlights: List<StoryHighlight>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(highlights, key = { it.id }) { highlight ->
            HighlightItem(highlight = highlight)
        }
    }
}

@Composable
private fun HighlightItem(
    highlight: StoryHighlight,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(66.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (highlight.coverRes != null) {
            InstagramAvatar(
                imageRes = highlight.coverRes,
                contentDescription = highlight.title,
                size = 64.dp,
                borderWidth = 1.dp,
                borderColor = IgHighlightBorder,
                padding = 3.5.dp,
                backgroundColor = IgImagePlaceholder
            )
        }

        Spacer(modifier = Modifier.height(5.dp))

        Text(
            text = highlight.title,
            style = MaterialTheme.typography.labelMedium.copy(
                fontSize = 11.5.sp,
                color = IgPrimaryText
            ),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            textAlign = TextAlign.Center,
            modifier = Modifier.width(66.dp)
        )
    }
}
