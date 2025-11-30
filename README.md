# Hungry App

Welcome to the Hungry App repository! This project is a full-featured recipe application built for Android using Kotlin. The app includes various fragments and functionalities to provide a seamless user experience.

## Table of Contents

1. [Description](#description)
2. [Features](#features)
   - [Fragments](#fragments)
   - [Activities](#activities)
   - [Fragment Navigation](#fragment-navigation)
   - [Database](#database)
   - [Splash Screen](#splash-screen)
   - [Login and Register Screens](#login-and-register-screens)
   - [Home Fragment](#home-fragment)
   - [Recipe Detail Fragment](#recipe-detail-fragment)
   - [YouTube-Like Video Window](#youtube-like-video-window)
   - [Favorite Fragment](#favorite-fragment)
   - [Search Fragment](#search-fragment)
   - [Option Menu](#option-menu)
   - [About Fragment](#about-fragment)
3. [Desired Behavior](#desired-behavior)
4. [Bottom Navigation](#bottom-navigation)
5. [Setup](#setup)
6. [Usage](#usage)
7. [Contributing](#contributing)
8. [License](#license)

## Description

RecipeApp is an Android app built with Kotlin, offering a seamless recipe browsing experience. Features include user authentication, recipe search, detailed recipe views, local storage of favorites, video instructions, and intuitive navigation. Perfect for both novice and experienced cooks.

## Features

### Fragments
- SplashFragment
- LoginFragment
- RegisterFragment
- HomeFragment
- FavoriteFragment
- SearchFragment
- RecipeDetailFragment

### Activities
- AuthActivity (handles splash, login, and register fragments)
- RecipeActivity (handles the remaining fragments)

### Fragment Navigation
- Use Navigation Component or handle fragment transactions manually

### Database
- Local database (SQLite) to store favorite recipes
- Database schema and classes for database operations

### Splash Screen
- Show splash screen for a few seconds (use Lottie library)

### Login and Register Screens
- User authentication and registration logic
- Securely store user data (e.g., using Room)

### Home Fragment
- List of recipes fetched from an API (e.g., TheMealDB)
- Navigate to RecipeDetailFragment on recipe item click

### Recipe Detail Fragment
- Show recipe image, title, and details
- Button to expand and show full recipe details
- Save recipe as favorite

### YouTube-Like Video Window
- Custom view or library for small video player overlay

### Favorite Fragment
- List of user's favorite recipes
- Remove recipes from favorites list

### Search Fragment
- Search bar for recipes by name or keyword
- Navigate to RecipeDetailFragment on search result click

### Option Menu
- "Sign Out" and "About the Creator" menu items
- Handle menu item clicks

### About Fragment
- Information about the creator and app synopsis

## Desired Behavior
- Restrict navigation back to login/register screens after logging in
- Directly land on Home Fragment on first login without signing out
- Splash screen checks user login status using Shared Preferences
- Directly navigate to Home Fragment if previously logged in
- Store login status in Shared Preferences

## Bottom Navigation
- Use Bottom Navigation component in Recipe Activity
- Smooth and intuitive navigation between fragments

## Setup
1. Clone the repository.
2. Open the project in Android Studio.
3. Sync the project with Gradle files.
4. Run the app on an emulator or physical device.

## Usage
1. Launch the app.
2. Register or login.
3. Navigate through the app using the bottom navigation.
