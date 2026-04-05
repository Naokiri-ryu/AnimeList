# AnimeList 🎌

AnimeList is a simple Android application built with Kotlin that allows users to manage and explore a list of their favorite anime. The app features a clean UI with modern Material Design components.

## ✨ Features

*   **Anime Catalog**: Browse a list of anime with posters, titles, genres, and ratings.
*   **Search & Filter**: 
    *   Search by title or genre in real-time.
    *   Filter by status (All, Ongoing, Completed).
    *   Quickly access your "Favorit" list.
*   **Detailed View**: Click on any anime to see its full synopsis and additional details.
*   **Add New Anime**: Add custom anime entries to your list through an interactive dialog.
*   **Favorites System**: Mark anime as favorites with a simple heart icon toggle.
*   **Dynamic Visuals**: 
    *   Automatic poster loading via URL.
    *   Dynamic initial-based avatars with random background colors for missing images.
    *   Status badges with color-coded indicators.

## 🛠️ Tech Stack

*   **Language**: [Kotlin](https://kotlinlang.org/)
*   **UI Framework**: Android XML with [Material Components](https://material.io/develop/android)
*   **Image Loading**: [Glide](https://github.com/bumptech/glide) for efficient image fetching and caching.
*   **Components**: 
    *   `RecyclerView` for efficient list rendering.
    *   `CardView` for modern item layouts.
    *   `FloatingActionButton` (FAB) for adding new entries.
    *   `ChipGroup` for category filtering.
    *   `AlertDialog` & `Custom Dialog` for details and input.

## 📁 Project Structure

*   `MainActivity.kt`: The main entry point handling list logic, search, and filtering.
*   `AnimeAdapter.kt`: Custom adapter for the RecyclerView, including Glide integration and dynamic UI updates.
*   `Anime.kt`: Data class representing the Anime model.
*   `res/layout/`: Contains XML layouts for the main screen, list items, and add-anime dialog.

## 🚀 Getting Started

1.  Clone this repository.
2.  Open the project in **Android Studio**.
3.  Sync Gradle to download dependencies (Glide, Material, etc.).
4.  Run the app on an emulator or physical device.

## 📝 License

This project is for educational purposes.
