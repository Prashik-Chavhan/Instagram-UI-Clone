package com.pc.instagramuiclone.data.model

import androidx.annotation.DrawableRes

data class Story(
    val id: String,
    val username: String,
    @param:DrawableRes val avatarRes: Int,
    val isYourStory: Boolean = false,
    val hasUnseenStory: Boolean = true,
    val isCloseFriend: Boolean = false
)
