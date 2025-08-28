# FlickTrack - Movie Tracking Android App

[![Java](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com)
[![Android Studio](https://img.shields.io/badge/IDE-Android%20Studio-3DDC84.svg)](https://developer.android.com/studio)
<!-- Add other relevant badges if you have them, e.g., API level, license -->

FlickTrack is an Android application designed to help users keep track of movies they want to watch, have watched, and their favorites. Users can add their own movies, manage notes for each movie, and browse a preloaded list of popular films.

## Table of Contents

*   [About The Project](#about-the-project)
    *   [Core Functionality](#core-functionality)
    *   [Built With](#built-with)
*   [Getting Started](#getting-started)
    *   [Prerequisites](#prerequisites)
    *   [Installation](#installation)
*   [App Features](#app-features)
*   [Database Structure](#database-structure)
*   [Future Enhancements (Roadmap)](#future-enhancements-roadmap)
*   [Contributing](#contributing)
*   [License](#license)
*   [Contact](#contact)
*   [Acknowledgements](#acknowledgements)

## About The Project

FlickTrack aims to provide a simple and intuitive interface for movie enthusiasts to organize their movie watching experience. It allows for easy addition of new movies, marking movies as watched or favorite, and includes a sample list of movies to get users started. The app uses a local SQLite database to store movie information.

### Core Functionality

The `MovieDBHelper.java` class is central to managing movie data. It handles:
*   Creating and upgrading the SQLite database schema.
*   Adding new movies, including user-added and preloaded movies.
*   Updating details for existing movies.
*   Deleting movies from the database.
*   Retrieving lists of all movies or only user-added movies.
*   Populating the database with sample movies from different categories (Hollywood, Bollywood, Bangla).

### Built With

This project utilizes the following key technologies and libraries:

*   **Java:** Primary programming language for Android development.
*   **Android SDK:** For building the application.
*   **SQLite:** For local data storage of movie information.
*   **Android Studio:** The official Integrated Development Environment (IDE) for Android app development.
*   **Jetpack Libraries (Implicit):** While not explicitly listed in `MovieDBHelper`, typical Android projects use components like:
    *   `AppCompat` (as seen in your dependencies) for backward compatibility.
    *   `Material Components` (as seen in your dependencies) for UI elements.

## Getting Started

To get a local copy up and running, follow these steps.

### Prerequisites

*   **Android Studio:** Ensure you have the latest stable version of Android Studio installed. (Download from [developer.android.com/studio](https://developer.android.com/studio))
*   **Java Development Kit (JDK):** Usually bundled with Android Studio.
*   **Android SDK:** Make sure you have the necessary SDK Platforms and Build Tools installed through the Android Studio SDK Manager.

### Installation

1.  **Clone the repository (if it's on a platform like GitHub):**
    
