package com.pc.instagramuiclone.data.model

import androidx.annotation.DrawableRes

data class Post(
    val id: String,
    val username: String,
    @param:DrawableRes val authorAvatarRes: Int,
    val isVerified: Boolean = false,
    val location: String? = null,
    @param:DrawableRes val imageRes: Int,
    val likesCount: Int,
    val caption: String,
    val hashtags: List<String> = emptyList(),
    val commentsCount: Int,
    val timestamp: String,
    val isCarousel: Boolean = false,
    val carouselCount: Int = 1,
    val isReel: Boolean = false,
    val isLiked: Boolean = false,
    val isBookmarked: Boolean = false
)

data class ProfileGridItem(
    val id: String,
    @param:DrawableRes val imageRes: Int,
    val isCarousel: Boolean = false,
    val isReel: Boolean = false
)
