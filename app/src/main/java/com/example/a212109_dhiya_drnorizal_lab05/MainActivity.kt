// PACKAGE
package com.example.a212109_dhiya_drnorizal_lab05

// ========================================
// SECTION 1: IMPORTS
// ========================================

// Android activity and application lifecycle
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

// UI layout, background and interactions
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.Canvas

// Material Design UI components
import androidx.compose.material3.*

// Compose state management
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable

// UI styling and positioning
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ViewModel and navigation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.currentBackStackEntryAsState

// Existing application theme
import com.example.a212109_dhiya_drnorizal_lab05.ui.theme.A212109_Dhiya_DrNorizal_Lab05Theme

// ========================================
// SECTION 2: COLOUR PALETTE
// ========================================

// Main application background
val MidnightBlue = Color(0xFF10192E)

// Background colour for cards
val CardBlue = Color(0xFF23344E)

// Secondary background colour
val SoftBlue = Color(0xFF304765)

// Main button and accent colour
val AccentBlue = Color(0xFFB2C7E9)

// Main text colour
val TextWhite = Color(0xFFFFFFFF)

// Secondary text colour
val TextMuted = Color(0xFFABBBD2)

// Colours representing different moods
val HappyColor = Color(0xFFE5C46E)
val SadColor = Color(0xFF9C9FD7)
val RelaxedColor = Color(0xFF91CBB0)
val FocusedColor = Color(0xFF7FA8E0)

// ========================================
// SECTION 3: MAIN ACTIVITY
// ========================================

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        // Initializes the activity
        super.onCreate(savedInstanceState)

        // Displays the Compose user interface
        setContent {

            // Applies the existing application theme
            A212109_Dhiya_DrNorizal_Lab05Theme {

                // Starts the LAOI application
                LaoiApp()

            }
        }
    }
}

// ========================================
// SECTION 4: NAVIGATION
// ========================================


@Composable
fun LaoiApp() {

    // Creates the navigation controller
    val navController = rememberNavController()

    // Creates one shared ViewModel for all screens
    val playlistViewModel: PlaylistViewModel = viewModel()

    // Retrieves the current navigation destination
    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute =
        backStackEntry?.destination?.route ?: "home"

    // Defines the main bottom navigation destinations
    val mainRoutes = listOf("home", "library", "summary")

    // Navigates between main screens without duplicate destinations
    fun openMainScreen(route: String) {
        navController.navigate(route) {
            popUpTo("home") {
                inclusive = false
            }
            launchSingleTop = true
        }
    }

    // Main application layout
    Scaffold(
        containerColor = MidnightBlue,

        contentWindowInsets = WindowInsets(0, 0, 0, 0),

        // Displays bottom navigation on main screens
        bottomBar = {
            if (currentRoute in mainRoutes) {
                LaoiBottomNavigation(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        openMainScreen(route)
                    }
                )
            }
        }
    ) { innerPadding ->

        // Defines all five application screens
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {

            // SCREEN 1: HOME
            composable("home") {
                HomeScreen(
                    viewModel = playlistViewModel,
                    onCreateClick = {
                        navController.navigate("create")
                    },
                    onLibraryClick = {
                        openMainScreen("library")
                    }
                )
            }

            // SCREEN 2: CREATE PLAYLIST
            composable("create") {
                CreatePlaylistScreen(
                    viewModel = playlistViewModel,
                    onSaveClick = {
                        navController.navigate("details") {
                            popUpTo("create") {
                                inclusive = true
                            }
                        }
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            // SCREEN 3: PLAYLIST DETAILS
            composable("details") {
                PlaylistDetailsScreen(
                    viewModel = playlistViewModel,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onLibraryClick = {
                        openMainScreen("library")
                    },
                    onCreateClick = {
                        navController.navigate("create") {
                            popUpTo("details") {
                                inclusive = true
                            }
                        }
                    }
                )
            }

            // SCREEN 4: MY LIBRARY
            composable("library") {
                LibraryScreen(
                    viewModel = playlistViewModel,
                    onBackClick = {
                        navController.popBackStack()
                    },
                    onCreateClick = {
                        navController.navigate("create")
                    },
                    onPlaylistClick = {
                        navController.navigate("details")
                    }
                )
            }

            // SCREEN 5: MOOD SUMMARY
            composable("summary") {
                MoodSummaryScreen(
                    viewModel = playlistViewModel,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}

// ========================================
// TEMPORARY SCREEN FOR NAVIGATION TEST
// ========================================

@Composable
fun TemporaryScreen(
    title: String,
    onNext: () -> Unit
) {

    // Arranges components vertically
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

        // Displays the current screen title
        Text(
            text = title,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        // Adds space between components
        Spacer(modifier = Modifier.height(24.dp))

        // Navigates to the next screen
        Button(
            onClick = onNext,
            colors = ButtonDefaults.buttonColors(
                containerColor = AccentBlue,
                contentColor = MidnightBlue
            )
        ) {
            Text("Next")
        }
    }
}

// ========================================
// SECTION 5: REUSABLE COMPONENTS
// ========================================


// COMPONENT 1: LAOI LOGO

@Composable
fun LaoiLogo() {

    // Arranges the logo and tagline vertically
    Column {

        // Displays the application logo
        Text(
            text = "laoi.",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            fontStyle = FontStyle.Italic,
            color = TextWhite
        )

        // Displays the application tagline
        Text(
            text = "your music, your mood.",
            fontSize = 16.sp,
            color = TextMuted
        )
    }
}


// COMPONENT 2: VINYL ARTWORK

@Composable
fun VinylArtwork(
    modifier: Modifier = Modifier,
    artworkColor: Color = AccentBlue
) {

    // Creates the artwork background
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp)
            .background(
                SoftBlue,
                RoundedCornerShape(24.dp)
            ),
        contentAlignment = Alignment.Center
    ) {

        // Draws the vinyl record
        Canvas(
            modifier = Modifier.size(210.dp)
        ) {

            // Draws the main record circle
            drawCircle(
                color = MidnightBlue
            )

            // Draws the vinyl record grooves
            for (i in 1..8) {

                drawCircle(
                    color = TextMuted.copy(alpha = 0.15f),
                    radius = size.minDimension / 2 *
                            (1f - i * 0.07f),
                    style = androidx.compose.ui.graphics
                        .drawscope.Stroke(width = 1.dp.toPx())
                )
            }

            // Draws the coloured centre label
            drawCircle(
                color = artworkColor,
                radius = size.minDimension * 0.16f
            )

            // Draws the small centre hole
            drawCircle(
                color = MidnightBlue,
                radius = size.minDimension * 0.025f
            )
        }
    }
}

// COMPONENT 3: STANDARD LAOI BUTTON

@Composable
fun LaoiButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true
) {

    // Creates a reusable full-width button
    Button(
        onClick = onClick,
        enabled = enabled,

        // Sets the button width and height
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),

        // Sets the rounded button shape
        shape = RoundedCornerShape(28.dp),

        // Sets the button colours
        colors = ButtonDefaults.buttonColors(
            containerColor = AccentBlue,
            contentColor = MidnightBlue
        )
    ) {

        // Displays the button label
        Text(
            text = text,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

// ========================================
// SECTION 6: HOME SCREEN
// ========================================

@Composable
fun HomeScreen(
    viewModel: PlaylistViewModel,
    onCreateClick: () -> Unit,
    onLibraryClick: () -> Unit
) {

    // Stores the selected mood on the home screen
    var selectedMood by rememberSaveable {
        mutableStateOf("")
    }

    // Main scrollable screen layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Displays the reusable LAOI logo
        LaoiLogo()


        // DAILY RESET CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // Displays the section label
                Text(
                    text = "YOUR DAILY RESET",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentBlue
                )

                // Displays the main heading
                Text(
                    text = "Find your rhythm.",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )

                // Displays the reusable vinyl artwork
                VinylArtwork(
                    artworkColor = moodColor(selectedMood)
                )

                // Explains the purpose of the application
                Text(
                    text = "Create a playlist that matches how you feel today.",
                    fontSize = 15.sp,
                    color = TextMuted
                )

                // Opens the Create Playlist screen
                LaoiButton(
                    text = "+ Create Playlist",
                    onClick = onCreateClick
                )
            }
        }


        // EXPLORE MOOD SECTION

        Text(
            text = "Explore your mood",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        // Divides the mood list into rows of two
        viewModel.moods.chunked(2).forEach { moodRow ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                // Creates a card for each mood
                moodRow.forEach { mood ->

                    MoodCard(
                        mood = mood,
                        selected = selectedMood == mood,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            selectedMood = mood
                        }
                    )
                }

                // Maintains equal card widths
                if (moodRow.size == 1) {
                    Spacer(
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Displays the selected mood
        if (selectedMood.isNotEmpty()) {

            Text(
                text = "Selected mood: $selectedMood",
                color = moodColor(selectedMood),
                fontSize = 15.sp
            )
        }


        // COLLECTION SECTION

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable {
                    onLibraryClick()
                },

            shape = RoundedCornerShape(18.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                // Displays the collection symbol
                Text(
                    text = "♫",
                    fontSize = 36.sp,
                    color = AccentBlue
                )

                Spacer(modifier = Modifier.width(16.dp))

                Column(
                    modifier = Modifier.weight(1f)
                ) {

                    Text(
                        text = "Your collection",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )

                    // Displays the total saved playlists
                    Text(
                        text = "${viewModel.getTotalPlaylists()} playlists created",
                        fontSize = 14.sp,
                        color = TextMuted
                    )
                }

                // Indicates that the card can be opened
                Text(
                    text = "›",
                    fontSize = 32.sp,
                    color = AccentBlue
                )
            }
        }
    }
}


// ========================================
// MOOD COLOUR FUNCTION
// ========================================

// Returns a colour based on the selected mood
fun moodColor(mood: String): Color {

    return when (mood) {

        "Happy" -> HappyColor
        "Sad" -> SadColor
        "Relaxed" -> RelaxedColor
        "Focused" -> FocusedColor

        // Default colour when no mood is selected
        else -> AccentBlue
    }
}


// ========================================
// MOOD ICON FUNCTION
// ========================================

// Returns a symbol based on the selected mood
fun moodIcon(mood: String): String {

    return when (mood) {

        "Happy" -> "☀️"
        "Sad" -> "🌧️"
        "Relaxed" -> "🌙"
        "Focused" -> "🎧"

        // Default symbol
        else -> "🎵"
    }
}

// ========================================
// REUSABLE MOOD CARD
// ========================================

@Composable
fun MoodCard(
    mood: String,
    selected: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    // Creates an interactive mood card
    Card(
        modifier = modifier
            .height(100.dp)
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(

            // Changes the card colour when selected
            containerColor = if (selected) {
                SoftBlue
            } else {
                CardBlue
            }
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {

            // Displays the mood symbol
            Text(
                text = moodIcon(mood),
                fontSize = 28.sp
            )

            // Displays the mood name
            Text(
                text = mood,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = moodColor(mood)
            )
        }
    }
}

// ========================================
// SECTION 7: CREATE PLAYLIST SCREEN
// ========================================

@Composable
fun CreatePlaylistScreen(
    viewModel: PlaylistViewModel,
    onSaveClick: () -> Unit,
    onBackClick: () -> Unit
) {

    // Stores the playlist name entered by the user
    var playlistName by rememberSaveable {
        mutableStateOf("")
    }

    // Stores the mood selected by the user
    var musicMood by rememberSaveable {
        mutableStateOf("")
    }

    // Checks whether both inputs are valid
    val isFormValid = playlistName.isNotBlank() &&
            musicMood.isNotBlank()


    // MAIN SCREEN LAYOUT

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .safeDrawingPadding()
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // SCREEN HEADER

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Returns to the previous screen
            TextButton(
                onClick = onBackClick
            ) {
                Text(
                    text = "‹ Back",
                    fontSize = 16.sp,
                    color = AccentBlue
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Create Playlist",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextWhite
            )
        }


        // VINYL ARTWORK

        // Changes the artwork colour based on the mood
        VinylArtwork(
            artworkColor = moodColor(musicMood)
        )


        // SCREEN DESCRIPTION

        Text(
            text = "Make it yours.",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Text(
            text = "Give your playlist a name and choose how you feel.",
            fontSize = 15.sp,
            color = TextMuted
        )


        // PLAYLIST NAME INPUT

        Text(
            text = "Playlist Name",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        OutlinedTextField(

            // Displays the current input value
            value = playlistName,

            // Updates the state when the user types
            onValueChange = {
                playlistName = it
            },

            // Displays an example when the input is empty
            placeholder = {
                Text("e.g. Midnight Thoughts")
            },

            modifier = Modifier.fillMaxWidth(),

            // Prevents multiple lines of input
            singleLine = true,

            shape = RoundedCornerShape(16.dp),

            // Customizes the text field colours
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = TextWhite,
                unfocusedTextColor = TextWhite,
                focusedBorderColor = AccentBlue,
                unfocusedBorderColor = SoftBlue,
                focusedPlaceholderColor = TextMuted,
                unfocusedPlaceholderColor = TextMuted,
                cursorColor = AccentBlue,
                focusedContainerColor = CardBlue,
                unfocusedContainerColor = CardBlue
            )
        )

        // MOOD SELECTION

        Text(
            text = "How are you feeling?",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        // Groups the available moods into rows
        viewModel.moods.chunked(2).forEach { moodRow ->

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                moodRow.forEach { mood ->

                    // Reuses the mood card component
                    MoodCard(
                        mood = mood,
                        selected = musicMood == mood,
                        modifier = Modifier.weight(1f),

                        // Updates the selected mood
                        onClick = {
                            musicMood = mood
                        }
                    )
                }

                // Maintains equal card widths
                if (moodRow.size == 1) {
                    Spacer(
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // SELECTED MOOD INFORMATION

        if (musicMood.isNotEmpty()) {

            Text(
                text = "Selected mood: $musicMood",
                fontSize = 15.sp,
                color = moodColor(musicMood)
            )
        }

        // SAVE PLAYLIST BUTTON

        LaoiButton(
            text = "Save Playlist",

            // Enables the button only when inputs are valid
            enabled = isFormValid,

            onClick = {

                // Saves the playlist in the shared ViewModel
                viewModel.savePlaylist(
                    name = playlistName,
                    mood = musicMood
                )

                // Opens the Playlist Details screen
                onSaveClick()
            }
        )

        // VALIDATION MESSAGE

        if (!isFormValid) {

            Text(
                text = "Enter a name and select a mood to continue.",
                fontSize = 13.sp,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// ========================================
// SECTION 8: PLAYLIST DETAILS SCREEN
// ========================================

@Composable
fun PlaylistDetailsScreen(
    viewModel: PlaylistViewModel,
    onBackClick: () -> Unit,
    onLibraryClick: () -> Unit,
    onCreateClick: () -> Unit
) {

    // Retrieves the selected playlist from the shared ViewModel
    val playlist = viewModel.playlist


    // MAIN SCREEN LAYOUT

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // SCREEN HEADER

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Returns to the previous screen
            TextButton(
                onClick = onBackClick
            ) {
                Text(
                    text = "‹ Back",
                    fontSize = 16.sp,
                    color = AccentBlue
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = "Playlist Details",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = TextWhite
            )
        }


        // PLAYLIST ARTWORK

        // Displays the artwork using the saved mood colour
        VinylArtwork(
            artworkColor = moodColor(playlist.musicMood)
        )


        // PLAYLIST INFORMATION

        Text(
            text = "PERSONAL PLAYLIST",
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = AccentBlue
        )

        // Displays the saved playlist name
        Text(
            text = playlist.playlistName,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Text(
            text = "A little space for your feelings.",
            fontSize = 15.sp,
            color = TextMuted
        )


        // SELECTED MOOD CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(22.dp),

                verticalAlignment = Alignment.CenterVertically
            ) {

                // Displays the saved mood symbol
                Text(
                    text = moodIcon(playlist.musicMood),
                    fontSize = 42.sp
                )

                Spacer(modifier = Modifier.width(18.dp))

                Column {

                    Text(
                        text = "Selected music mood",
                        fontSize = 14.sp,
                        color = TextMuted
                    )

                    // Displays the saved music mood
                    Text(
                        text = playlist.musicMood,
                        fontSize = 26.sp,
                        fontWeight = FontWeight.Bold,
                        color = moodColor(playlist.musicMood)
                    )
                }
            }
        }


        // SUCCESS MESSAGE

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Row(
                modifier = Modifier.padding(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Displays the success symbol
                Text(
                    text = "✓",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = RelaxedColor
                )

                Spacer(modifier = Modifier.width(14.dp))

                Column {

                    Text(
                        text = "Your playlist is ready!",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )

                    Text(
                        text = "Successfully added to your library.",
                        fontSize = 13.sp,
                        color = TextMuted
                    )
                }
            }
        }

        // VIEW LIBRARY BUTTON

        LaoiButton(
            text = "View My Library",
            onClick = onLibraryClick
        )


        // CREATE ANOTHER PLAYLIST BUTTON

        OutlinedButton(
            onClick = onCreateClick,

            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),

            shape = RoundedCornerShape(28.dp),

            border = androidx.compose.foundation.BorderStroke(
                width = 1.dp,
                color = AccentBlue
            )
        ) {

            Text(
                text = "Create Another Playlist",
                fontSize = 16.sp,
                color = AccentBlue
            )
        }
    }
}

// ========================================
// SECTION 9: MY LIBRARY SCREEN
// ========================================

@Composable
fun LibraryScreen(
    viewModel: PlaylistViewModel,
    onBackClick: () -> Unit,
    onCreateClick: () -> Unit,
    onPlaylistClick: () -> Unit
) {

    // Retrieves all saved playlists
    val playlists = viewModel.playlists

    // Main scrollable screen layout
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Returns to the previous screen
        TextButton(onClick = onBackClick) {
            Text(
                text = "‹ Back",
                fontSize = 16.sp,
                color = AccentBlue
            )
        }

        // Displays the reusable application logo
        LaoiLogo()

        // SCREEN TITLE

        Text(
            text = "My Library",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Text(
            text = "A collection of your feelings.",
            fontSize = 15.sp,
            color = TextMuted
        )


        // COLLECTION SUMMARY CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = SoftBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = "YOUR COLLECTION",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentBlue
                )

                // Displays the total number of playlists
                Text(
                    text = "${playlists.size} playlists",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )

                Text(
                    text = "Every mood has its own rhythm.",
                    fontSize = 14.sp,
                    color = TextMuted
                )
            }
        }


        // SAVED PLAYLIST SECTION

        Text(
            text = "Saved Playlists",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )


        // Checks whether the playlist list is empty
        if (playlists.isEmpty()) {

            // Displays the empty state
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),

                colors = CardDefaults.cardColors(
                    containerColor = CardBlue
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),

                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "♫",
                        fontSize = 64.sp,
                        color = AccentBlue
                    )

                    Text(
                        text = "No playlists yet",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextWhite
                    )

                    Text(
                        text = "Create your first playlist to start your collection.",
                        fontSize = 14.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }

        } else {

            // Displays every saved playlist
            playlists.forEach { playlist ->

                LibraryPlaylistCard(
                    playlist = playlist,

                    onClick = {

                        // Updates the selected playlist
                        viewModel.selectPlaylist(playlist)

                        // Opens the Playlist Details screen
                        onPlaylistClick()
                    }
                )
            }
        }


        // CREATE NEW PLAYLIST BUTTON

        LaoiButton(
            text = "+ Create New Playlist",
            onClick = onCreateClick
        )
    }
}


// ========================================
// REUSABLE LIBRARY PLAYLIST CARD
// ========================================

@Composable
fun LibraryPlaylistCard(
    playlist: Playlist,
    onClick: () -> Unit
) {

    // Creates a clickable playlist card
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBlue
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),

            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            // Creates a small vinyl artwork
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .background(
                        SoftBlue,
                        RoundedCornerShape(12.dp)
                    ),

                contentAlignment = Alignment.Center
            ) {

                Canvas(
                    modifier = Modifier.size(64.dp)
                ) {

                    // Draws the main vinyl record
                    drawCircle(
                        color = MidnightBlue
                    )

                    // Draws the vinyl grooves
                    for (i in 1..5) {

                        drawCircle(
                            color = TextMuted.copy(alpha = 0.15f),

                            radius = size.minDimension / 2 *
                                    (1f - i * 0.10f),

                            style = androidx.compose.ui.graphics
                                .drawscope.Stroke(width = 1.dp.toPx())
                        )
                    }

                    // Draws the mood-based centre label
                    drawCircle(
                        color = moodColor(playlist.musicMood),
                        radius = size.minDimension * 0.16f
                    )

                    // Draws the centre hole
                    drawCircle(
                        color = MidnightBlue,
                        radius = size.minDimension * 0.025f
                    )
                }
            }

            // PLAYLIST INFORMATION

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {

                // Displays the playlist name
                Text(
                    text = playlist.playlistName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )

                // Displays the playlist mood
                Text(
                    text = "${moodIcon(playlist.musicMood)} ${playlist.musicMood}",
                    fontSize = 14.sp,
                    color = moodColor(playlist.musicMood)
                )

                Text(
                    text = "Personal playlist",
                    fontSize = 12.sp,
                    color = TextMuted
                )
            }

            // Indicates that the card can be opened
            Text(
                text = "›",
                fontSize = 30.sp,
                color = AccentBlue
            )
        }
    }
}

// ========================================
// SECTION 10: MOOD SUMMARY SCREEN
// ========================================

@Composable
fun MoodSummaryScreen(
    viewModel: PlaylistViewModel,
    onBackClick: () -> Unit
) {

    // Retrieves the total number of saved playlists
    val total = viewModel.getTotalPlaylists()

    // Retrieves the number of playlists for each mood
    val moodCounts = viewModel.moods.map { mood ->
        viewModel.getMoodCount(mood)
    }


    // MAIN SCREEN LAYOUT

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MidnightBlue)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        // Returns to the previous screen
        TextButton(onClick = onBackClick) {
            Text(
                text = "‹ Back",
                fontSize = 16.sp,
                color = AccentBlue
            )
        }

        // Displays the reusable application logo
        LaoiLogo()

        // SCREEN TITLE

        Text(
            text = "Mood Summary",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        Text(
            text = "Understand your feelings through music.",
            fontSize = 15.sp,
            color = TextMuted
        )


        // MOOD OVERVIEW CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                Text(
                    text = "YOUR MOOD OVERVIEW",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentBlue
                )

                // Displays the dynamic mood chart
                MoodDonutChart(
                    moods = viewModel.moods,
                    counts = moodCounts,
                    total = total
                )

                // Displays a message when no playlists exist
                if (total == 0) {

                    Text(
                        text = "Create a playlist to see your mood summary.",
                        fontSize = 14.sp,
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }


        // MOOD BREAKDOWN SECTION

        Text(
            text = "Mood Breakdown",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = TextWhite
        )

        // Displays a breakdown card for every mood
        viewModel.moods.forEach { mood ->

            MoodBreakdownCard(
                mood = mood,
                count = viewModel.getMoodCount(mood),
                total = total
            )
        }


        // SDG 3 INFORMATION CARD

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),

            colors = CardDefaults.cardColors(
                containerColor = CardBlue
            )
        ) {

            Column(
                modifier = Modifier.padding(22.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                Text(
                    text = "YOUR WELL-BEING MATTERS",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = AccentBlue
                )

                Text(
                    text = "SDG 3",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = RelaxedColor
                )

                Text(
                    text = "Good Health and Well-being",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextWhite
                )

                Text(
                    text = "Take a moment to reflect on your emotions and make time for yourself.",
                    fontSize = 15.sp,
                    color = TextMuted
                )
            }
        }
    }
}


// ========================================
// REUSABLE MOOD DONUT CHART
// ========================================

@Composable
fun MoodDonutChart(
    moods: List<String>,
    counts: List<Int>,
    total: Int
) {

    // Places the chart and total number together
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp),

        contentAlignment = Alignment.Center
    ) {

        Canvas(
            modifier = Modifier.size(220.dp)
        ) {

            // Sets the thickness of the chart ring
            val ringWidth = 24.dp.toPx()

            // Draws the empty background ring
            drawCircle(
                color = SoftBlue,

                radius = (size.minDimension - ringWidth) / 2,

                style = androidx.compose.ui.graphics
                    .drawscope.Stroke(width = ringWidth)
            )

            // Prevents division by zero
            if (total > 0) {

                // Starts the chart from the top
                var startAngle = -90f

                // Draws one segment for every mood
                moods.forEachIndexed { index, mood ->

                    // Calculates the angle of the mood segment
                    val sweepAngle =
                        counts[index].toFloat() / total * 360f

                    // Draws the coloured mood segment
                    drawArc(
                        color = moodColor(mood),
                        startAngle = startAngle,
                        sweepAngle = sweepAngle,
                        useCenter = false,

                        topLeft = androidx.compose.ui.geometry.Offset(
                            ringWidth / 2,
                            ringWidth / 2
                        ),

                        size = androidx.compose.ui.geometry.Size(
                            size.width - ringWidth,
                            size.height - ringWidth
                        ),

                        style = androidx.compose.ui.graphics
                            .drawscope.Stroke(width = ringWidth)
                    )

                    // Updates the starting point for the next segment
                    startAngle += sweepAngle
                }
            }
        }

        // Displays the total in the centre of the chart
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = total.toString(),
                fontSize = 46.sp,
                fontWeight = FontWeight.Bold,
                color = TextWhite
            )

            Text(
                text = "Total playlists",
                fontSize = 14.sp,
                color = TextMuted
            )
        }
    }
}


// ========================================
// REUSABLE MOOD BREAKDOWN CARD
// ========================================

@Composable
fun MoodBreakdownCard(
    mood: String,
    count: Int,
    total: Int
) {

    // Calculates the mood proportion safely
    val progress = if (total > 0) {
        count.toFloat() / total
    } else {
        0f
    }

    // Converts the proportion into a percentage
    val percentage = (progress * 100).toInt()

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),

        colors = CardDefaults.cardColors(
            containerColor = CardBlue
        )
    ) {

        Column(
            modifier = Modifier.padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Displays the mood symbol
                Text(
                    text = moodIcon(mood),
                    fontSize = 24.sp
                )

                Spacer(modifier = Modifier.width(10.dp))

                // Displays the mood name
                Text(
                    text = mood,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = moodColor(mood),
                    modifier = Modifier.weight(1f)
                )

                // Displays the number of matching playlists
                Text(
                    text = "$count playlists",
                    fontSize = 14.sp,
                    color = TextMuted
                )
            }

            // Displays the mood proportion visually
            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp),

                color = moodColor(mood),
                trackColor = SoftBlue
            )

            // Displays the calculated percentage
            Text(
                text = "$percentage% of your collection",
                fontSize = 13.sp,
                color = TextMuted
            )
        }
    }
}


// ========================================
// SECTION 11: BOTTOM NAVIGATION
// ========================================

@Composable
fun LaoiBottomNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit
) {

    // Defines the navigation routes
    val routes = listOf("home", "library", "summary")

    // Defines the navigation labels
    val labels = listOf("Home", "Library", "Summary")

    // Defines the navigation symbols
    val symbols = listOf("⌂", "♫", "▥")

    // Creates the bottom navigation bar
    NavigationBar(
        containerColor = CardBlue
    ) {

        // Creates one navigation item for each route
        routes.forEachIndexed { index, route ->

            NavigationBarItem(

                // Highlights the current screen
                selected = currentRoute == route,

                // Opens the selected destination
                onClick = {
                    onNavigate(route)
                },

                // Displays the navigation symbol
                icon = {
                    Text(
                        text = symbols[index],
                        fontSize = 28.sp
                    )
                },

                // Displays the navigation label
                label = {
                    Text(
                        text = labels[index],
                        fontSize = 12.sp
                    )
                },

                // Customizes navigation colours
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = MidnightBlue,
                    selectedTextColor = AccentBlue,
                    unselectedIconColor = TextMuted,
                    unselectedTextColor = TextMuted,
                    indicatorColor = AccentBlue
                )
            )
        }
    }
}

