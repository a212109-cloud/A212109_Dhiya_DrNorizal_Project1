# LAOI — Your Music, Your Mood

## TM2213 Mobile Programming — Project 1

| Student Information | Details |
|---|---|
| Name | Dhiya |
| Matric Number | A212109 |
| Instructor | Dr. Norizal |
| University | Universiti Kebangsaan Malaysia (UKM) |
| Course | TM2213 Mobile Programming |
| SDG | SDG 3 — Good Health and Well-being |

## 1. Project Overview

LAOI is a mood-based playlist management mobile application developed using Kotlin and Jetpack Compose. The application allows users to create and organise playlists according to their emotional preferences through a simple and user-friendly interface.

## 2. Problem Statement

Individuals may experience stress, emotional changes and difficulty finding music that matches their current mood. LAOI provides a personalised playlist management experience that encourages emotional awareness, relaxation and positive well-being through music.

## 3. Sustainable Development Goal

**SDG 3: Good Health and Well-being**

LAOI supports SDG 3 by encouraging users to recognise their emotional states and organise music according to their moods as part of everyday self-care.

## 4. Application Screens

| Screen | Navigation Route | Description |
|---|---|---|
| Home | home | Main application interface and navigation |
| Create Playlist | create | Enter playlist information and music mood |
| Playlist Details | details | Display the selected playlist information |
| My Library | library | View the playlist collection |
| Mood Summary | summary | Display mood-related playlist information |

## 5. Main Features

- Five-screen application navigation
- Mood-based playlist creation
- Playlist information display
- Playlist library management
- Mood summary
- Shared application state using ViewModel
- Consistent Material Design interface
- Bottom navigation

## 6. Technologies Used

- Kotlin
- Jetpack Compose
- Material Design 3
- Navigation Compose
- Android ViewModel
- Gradle
- Android Studio
- Git and GitHub

## 7. Application Architecture

```mermaid
flowchart TD
    A[Home Screen] --> B[Create Playlist]
    B --> C[Playlist Details]
    A --> D[My Library]
    A --> E[Mood Summary]
    B --> F[PlaylistViewModel]
    F --> C
    F --> D
    F --> E
```

The application uses a shared ViewModel to manage playlist data and provide shared UI state across multiple screens.

## 8. Main Source Files

| File | Responsibility |
|---|---|
| MainActivity.kt | Application UI, screens and navigation |
| Playlist.kt | Playlist data model |
| PlaylistViewModel.kt | Shared application data and state management |
| Color.kt | Application colour palette |
| Theme.kt | Application theme |
| Type.kt | Typography configuration |

## 9. Installation and Setup

1. Clone this repository:

   ```bash
   git clone https://github.com/a212109-cloud/A212109_Dhiya_DrNorizal_Project1.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle Sync to complete.
4. Install the required Android SDK if prompted.
5. Select an Android emulator or physical Android device.
6. Click Run to launch the application.

## 10. Project Scope and Limitations

Project 1 focuses on user interface development, navigation and shared state management using ViewModel.

Persistent database storage, cloud integration, external REST APIs and hardware sensor integration are outside the scope of this version.

## 11. Learning Outcomes

Through this project, I learned how to:

- Develop multi-screen mobile applications using Jetpack Compose.
- Implement navigation between application screens.
- Manage shared application state using ViewModel.
- Handle user input and display information dynamically.
- Apply consistent visual design principles.
- Develop a mobile application aligned with an SDG theme.

## 12. References

- Android Developers: https://developer.android.com/
- Jetpack Compose: https://developer.android.com/compose
- Navigation Compose: https://developer.android.com/develop/ui/compose/navigation
- ViewModel: https://developer.android.com/topic/libraries/architecture/viewmodel
- United Nations SDG 3: https://sdgs.un.org/goals/goal3

## 13. AI Assistance Acknowledgement

ChatGPT was used to assist with development guidance, troubleshooting, documentation and learning support.

---

Developed by Dhiya (A212109) — TM2213 Mobile Programming, UKM, 2026.
