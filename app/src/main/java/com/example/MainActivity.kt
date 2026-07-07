package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.with
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.model.Anime
import com.example.data.model.Episode
import com.example.ui.detail.DetailScreen
import com.example.ui.home.HomeScreen
import com.example.ui.login.LoginScreen
import com.example.ui.player.PlayerScreen
import com.example.ui.theme.MyApplicationTheme

// Lightweight compile-safe screen state definition
sealed class Screen {
    object Login : Screen()
    object Home : Screen()
    data class Detail(val animeId: String) : Screen()
    data class Player(val anime: Anime, val episode: Episode) : Screen()
}

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalAnimationApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentScreen by remember { mutableStateOf<Screen>(Screen.Login) }

                // Manage Android OS back-press mechanics
                BackHandler(enabled = currentScreen != Screen.Login) {
                    currentScreen = when (currentScreen) {
                        is Screen.Detail -> Screen.Home
                        is Screen.Player -> {
                            val playerState = currentScreen as Screen.Player
                            Screen.Detail(playerState.anime.id)
                        }
                        else -> Screen.Login
                    }
                }

                Surface(modifier = Modifier.fillMaxSize()) {
                    // Modern fade transitions between screen swaps
                    AnimatedContent(
                        targetState = currentScreen,
                        transitionSpec = {
                            fadeIn() with fadeOut()
                        },
                        label = "screen_transitions"
                    ) { targetScreen ->
                        when (targetScreen) {
                            is Screen.Login -> {
                                LoginScreen(
                                    onLoginSuccess = {
                                        currentScreen = Screen.Home
                                    }
                                )
                            }
                            is Screen.Home -> {
                                HomeScreen(
                                    onAnimeClick = { anime ->
                                        currentScreen = Screen.Detail(anime.id)
                                    },
                                    onLogout = {
                                        currentScreen = Screen.Login
                                    }
                                )
                            }
                            is Screen.Detail -> {
                                DetailScreen(
                                    animeId = targetScreen.animeId,
                                    onBackClick = {
                                        currentScreen = Screen.Home
                                    },
                                    onPlayEpisode = { anime, episode ->
                                        currentScreen = Screen.Player(anime, episode)
                                    }
                                )
                            }
                            is Screen.Player -> {
                                PlayerScreen(
                                    anime = targetScreen.anime,
                                    episode = targetScreen.episode,
                                    onBackClick = {
                                        currentScreen = Screen.Detail(targetScreen.anime.id)
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
