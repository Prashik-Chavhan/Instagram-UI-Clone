# 📸 Instagram UI Clone (Kotlin & Jetpack Compose)

A feature-rich, native Android recreation of the **Instagram** user interface built entirely with **Kotlin** and **Jetpack Compose**, developed as part of the GDGOC induction assignment. 

---

## 🌟 Key Features

### 🏠 Home Screen Feed
- **Classic Instagram Header:** Custom script wordmark font (`Grand Hotel`), notification heart icon with red indicator dot and create action icons.
- **Stories Bar:** Horizontally scrollable stories with gradient rings, green rings for close friends, seen gray rings and a dedicated `"Your story"` button with a `+` badge.
- **Rich Posts Feed:** Author avatar rings, verified badges, location tags, action menus, photography carousels with indicator pills (`1/4`), interactive engagement buttons (Like, Comment, Share, Bookmark), like counts, bold usernames, inline captions with blue hashtags, and relative timestamps.

### 👤 Profile Screen
- **Profile Header:** Account switcher chevron, notification dot, creation/menu buttons, circular profile photo with gradient story ring, and live statistics (**Posts**, **Followers**, **Following**).
- **Bio & Links:** Display name, category, multi-line bio, and styled website link.
- **Action Buttons:** Edit Profile, Share Profile, and Discover People.
- **Story Highlights:** Horizontally scrollable highlight circles with custom icons and titles.
- **Content Tabs & Grid:** Posts, Reels, and Tagged tabs with active indicator underlines and a responsive 3-column square photo grid with subtle spacing and media type corner badges.

### 🧭 Navigation & Architecture
- **Navigation Compose:** Seamless switching between `Home` and `Profile` destinations via bottom navigation bar with active state indicators.
- **100% Offline-First:** Fully bundled local sample photography (`res/drawable-nodpi/`), custom vector icons (`res/drawable/`), and custom fonts (`res/font/`). **No internet permission or network image library required.**

---

## 🛠️ Tech Stack & Libraries

- **Language:** Kotlin 2.2.10
- **UI Toolkit:** Jetpack Compose (BOM `2026.12.00`)
- **Design System:** Material 3 (Customized Light Theme)

---

## 🚀 Getting Started & Building

### Prerequisites
- Android Studio
- JDK 11 or higher
- Android SDK (API 29+)

### Build & Run
1. Clone or open the project in Android Studio.
2. Allow Gradle sync to complete.
3. Select an emulator or connected device (Android 10 / API 29+).
4. Click **Run**.