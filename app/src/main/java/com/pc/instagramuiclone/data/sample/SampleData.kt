package com.pc.instagramuiclone.data.sample

import com.pc.instagramuiclone.R
import com.pc.instagramuiclone.data.model.Post
import com.pc.instagramuiclone.data.model.ProfileGridItem
import com.pc.instagramuiclone.data.model.Story
import com.pc.instagramuiclone.data.model.StoryHighlight
import com.pc.instagramuiclone.data.model.User

object SampleData {

    val currentUser = User(
        id = "user_me",
        username = "hey.prashik",
        displayName = "Prashik Chavhan",
        avatarRes = R.drawable.avatar_main,
        category = "Android Developer",
        bio = "Android & Jetpack Compose 📱\nBuilding clean UIs • Kotlin enthusiast\nGDGOC Induction '26 🚀",
        website = "github.com/Prashik-Chavhan",
        postsCount = 12,
        followersCount = "1,248",
        followingCount = 386,
        isVerified = false
    )

    val stories: List<Story> = listOf(
        Story(
            id = "story_self",
            username = "Your story",
            avatarRes = R.drawable.avatar_main,
            isYourStory = true,
            hasUnseenStory = false
        ),
        Story(
            id = "story_gdgoc",
            username = "gdgoc.campus",
            avatarRes = R.drawable.avatar_gdgoc,
            hasUnseenStory = true
        ),
        Story(
            id = "story_priya",
            username = "priya.designs",
            avatarRes = R.drawable.avatar_priya,
            hasUnseenStory = true
        ),
        Story(
            id = "story_arjun",
            username = "arjun_k",
            avatarRes = R.drawable.avatar_arjun,
            hasUnseenStory = true,
            isCloseFriend = true
        ),
        Story(
            id = "story_meera",
            username = "meera.ux",
            avatarRes = R.drawable.avatar_meera,
            hasUnseenStory = true
        ),
        Story(
            id = "story_rohan",
            username = "rohan.lens",
            avatarRes = R.drawable.avatar_rohan,
            hasUnseenStory = false
        ),
        Story(
            id = "story_campus",
            username = "campus.diaries",
            avatarRes = R.drawable.post_campus,
            hasUnseenStory = false
        )
    )

    val feedPosts: List<Post> = listOf(
        Post(
            id = "post_1",
            username = "gdgoc.campus",
            authorAvatarRes = R.drawable.avatar_gdgoc,
            isVerified = true,
            location = "Main Auditorium, Campus",
            imageRes = R.drawable.post_campus,
            likesCount = 482,
            caption = "Golden hour outside the block right before our Compose & Material 3 study jam! Huge thanks to everyone who showed up and shipped their first screen.",
            hashtags = listOf("#GDGOC", "#JetpackCompose", "#AndroidDev", "#Kotlin"),
            commentsCount = 64,
            timestamp = "2 hours ago",
            isCarousel = true,
            carouselCount = 4
        ),
        Post(
            id = "post_2",
            username = "rohan.lens",
            authorAvatarRes = R.drawable.avatar_rohan,
            isVerified = false,
            location = "Triund Ridge, Himachal",
            imageRes = R.drawable.post_mountain,
            likesCount = 892,
            caption = "Chasing first light above the clouds. Nothing beats cold mountain air and an empty trail.",
            hashtags = listOf("#Himachal", "#TravelPhotography", "#Sunrise", "#Wanderlust"),
            commentsCount = 31,
            timestamp = "5 hours ago",
            isLiked = true
        ),
        Post(
            id = "post_3",
            username = "priya.designs",
            authorAvatarRes = R.drawable.avatar_priya,
            isVerified = true,
            location = "Roastery Coffee House",
            imageRes = R.drawable.post_coffee,
            likesCount = 104,
            caption = "Slow Sunday mornings, fresh espresso, and wireframing the next redesign from scratch.",
            hashtags = listOf("#UIUX", "#CoffeeFirst", "#DesignLife", "#Minimal"),
            commentsCount = 48,
            timestamp = "9 hours ago",
            isBookmarked = true
        ),
        Post(
            id = "post_4",
            username = "hey.prashik",
            authorAvatarRes = R.drawable.avatar_main,
            isVerified = false,
            location = "Home Desk Setup",
            imageRes = R.drawable.post_workspace,
            likesCount = 436,
            caption = "Late night coding session cleaning up reusable Compose components and spacing tokens. Pixel perfection takes patience.",
            hashtags = listOf("#AndroidStudio", "#Kotlin", "#DeskSetup", "#DevLife"),
            commentsCount = 19,
            timestamp = "1 day ago",
            isCarousel = true,
            carouselCount = 3
        ),
        Post(
            id = "post_5",
            username = "meera.ux",
            authorAvatarRes = R.drawable.avatar_meera,
            isVerified = false,
            location = "Bengaluru, India",
            imageRes = R.drawable.post_architecture,
            likesCount = 121,
            caption = "Lines, shadows, and symmetry. Good architecture teaches you so much about grid systems in UI.",
            hashtags = listOf("#Architecture", "#Minimalism", "#GridSystem", "#Design"),
            commentsCount = 27,
            timestamp = "2 days ago"
        ),
        Post(
            id = "post_6",
            username = "arjun_k",
            authorAvatarRes = R.drawable.avatar_arjun,
            isVerified = false,
            location = "Old Town Bistro",
            imageRes = R.drawable.post_streetfood,
            likesCount = 673,
            caption = "Weekend food walk done right. Drop your favorite cafe spot below!",
            hashtags = listOf("#Foodstagram", "#WeekendVibes", "#CafeHopping"),
            commentsCount = 42,
            timestamp = "3 days ago"
        )
    )

    val storyHighlights: List<StoryHighlight> = listOf(
        StoryHighlight(
            id = "hl_compose",
            title = "Compose",
            coverRes = R.drawable.post_workspace
        ),
        StoryHighlight(
            id = "hl_gdgoc",
            title = "GDGOC",
            coverRes = R.drawable.avatar_gdgoc
        ),
        StoryHighlight(
            id = "hl_travel",
            title = "Trips",
            coverRes = R.drawable.post_mountain
        ),
        StoryHighlight(
            id = "hl_coffee",
            title = "Coffee",
            coverRes = R.drawable.post_coffee
        ),
        StoryHighlight(
            id = "hl_gear",
            title = "Gear",
            coverRes = R.drawable.post_camera
        ),
        StoryHighlight(
            id = "hl_campus",
            title = "Campus",
            coverRes = R.drawable.post_campus
        )
    )

    val profileGridItems: List<ProfileGridItem> = listOf(
        ProfileGridItem("g1", R.drawable.post_workspace, isCarousel = true),
        ProfileGridItem("g2", R.drawable.post_campus),
        ProfileGridItem("g3", R.drawable.post_mountain, isReel = true),
        ProfileGridItem("g4", R.drawable.post_coffee),
        ProfileGridItem("g5", R.drawable.post_architecture, isCarousel = true),
        ProfileGridItem("g6", R.drawable.post_camera),
        ProfileGridItem("g7", R.drawable.post_beach, isReel = true),
        ProfileGridItem("g8", R.drawable.post_city),
        ProfileGridItem("g9", R.drawable.post_books, isCarousel = true),
        ProfileGridItem("g10", R.drawable.post_streetfood),
        ProfileGridItem("g11", R.drawable.post_campus, isReel = true),
        ProfileGridItem("g12", R.drawable.post_mountain)
    )
}
