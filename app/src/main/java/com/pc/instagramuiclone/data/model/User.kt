package com.pc.instagramuiclone.data.model

import androidx.annotation.DrawableRes

data class User(
    val id: String,
    val username: String,
    val displayName: String,
    @param:DrawableRes val avatarRes: Int,
    val bio: String = "",
    val website: String = "",
    val category: String = "",
    val postsCount: Int = 0,
    val followersCount: String = "0",
    val followingCount: Int = 0,
    val isVerified: Boolean = false
)
