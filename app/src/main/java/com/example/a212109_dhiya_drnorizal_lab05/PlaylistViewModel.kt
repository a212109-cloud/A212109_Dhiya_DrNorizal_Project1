
// Package where the ViewModel belongs
package com.example.a212109_dhiya_drnorizal_lab05

// IMPORTS

// Allows Compose to observe changes in data
import androidx.compose.runtime.mutableStateOf

// Allows reading state using property delegation
import androidx.compose.runtime.getValue

// Allows updating state using property delegation
import androidx.compose.runtime.setValue

// Provides ViewModel functionality
import androidx.lifecycle.ViewModel

// VIEWMODEL CLASS

// Manages and shares playlist data between screens
class PlaylistViewModel : ViewModel() {

    // Stores the available music mood options
    val moods = listOf(
        "Happy",
        "Sad",
        "Relaxed",
        "Focused"
    )

    // PLAYLIST LIST

    // Stores all playlists created by the user
    // Starts with an empty list
    var playlists by mutableStateOf<List<Playlist>>(
        emptyList()
    )
        private set

    // SELECTED PLAYLIST

    // Stores the playlist currently being displayed
    var playlist by mutableStateOf(
        Playlist(
            playlistName = "",
            musicMood = ""
        )
    )
        private set

    // SAVE PLAYLIST FUNCTION

    // Creates and saves a new playlist
    fun savePlaylist(name: String, mood: String) {

        // Prevents empty playlist names or moods
        if (name.isBlank() || mood.isBlank()) {
            return
        }

        // Creates a new Playlist object
        val newPlaylist = Playlist(
            playlistName = name.trim(),
            musicMood = mood
        )

        // Adds the new playlist to the existing list
        playlists = playlists + newPlaylist

        // Selects the newly created playlist
        playlist = newPlaylist
    }

    // SELECT PLAYLIST FUNCTION

    // Selects a playlist from My Library
    fun selectPlaylist(selected: Playlist) {

        // Updates the currently selected playlist
        playlist = selected
    }

    // TOTAL PLAYLIST FUNCTION

    // Returns the total number of saved playlists
    fun getTotalPlaylists(): Int {

        return playlists.size
    }

    // MOOD COUNT FUNCTION

    // Counts playlists that match a specific mood
    fun getMoodCount(mood: String): Int {

        return playlists.count {
            it.musicMood.equals(
                mood,
                ignoreCase = true
            )
        }
    }
}
