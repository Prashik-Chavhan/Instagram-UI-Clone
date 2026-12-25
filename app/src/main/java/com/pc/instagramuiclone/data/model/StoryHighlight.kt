package com.pc.instagramuiclone.data.model

import androidx.annotation.DrawableRes

data class StoryHighlight(
    val id: String,
    val title: String,
    @param:DrawableRes val coverRes: Int? = null,
    val isNew: Boolean = false
)
