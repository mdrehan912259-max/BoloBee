package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.BubbleChart
import androidx.compose.material.icons.rounded.CompareArrows
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.GameType
import com.example.ui.BoloBeeViewModel
import com.example.ui.components.BoloBeeMascotBanner
import com.example.ui.components.KidTopBar
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.WarmCream

@Composable
fun GamesHubScreen(
    viewModel: BoloBeeViewModel,
    onSelectGame: (GameType) -> Unit,
    onBack: () -> Unit
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .windowInsetsPadding(WindowInsets.safeDrawing),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .widthIn(max = 700.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            KidTopBar(
                title = "Fun Games • खेल",
                stars = progress.totalStars,
                onBack = onBack
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

            BoloBeeMascotBanner(
                message = "Pick any game! Each game has 10 fun questions and zero timers.",
                modifier = Modifier.padding(horizontal = 18.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            GameType.entries.forEachIndexed { idx, game ->
                val accent = Color(game.accentHex)
                val icon = when (game) {
                    GameType.FIND_LETTER -> Icons.Rounded.Search
                    GameType.MATCH_LETTER -> Icons.Rounded.CompareArrows
                    GameType.LISTEN_CHOOSE -> Icons.AutoMirrored.Rounded.VolumeUp
                    GameType.ALPHABET_PUZZLE -> Icons.Rounded.Extension
                    GameType.POP_LETTER -> Icons.Rounded.BubbleChart
                }

                Surface(
                    onClick = {
                        viewModel.playTapSfx()
                        onSelectGame(game)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp)
                        .testTag("game_card_${game.routeArg}"),
                    shape = RoundedCornerShape(26.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, accent.copy(alpha = 0.55f)),
                    shadowElevation = 4.dp
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = accent,
                            modifier = Modifier.size(62.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = game.title,
                                    tint = if (game.accentHex == 0xFFFFB300L) CocoaInk else Color.White,
                                    modifier = Modifier.size(34.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(14.dp))

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${idx + 1}. ${game.title}",
                                style = MaterialTheme.typography.titleLarge,
                                color = CocoaInk
                            )
                            Text(
                                text = game.hindiTitle,
                                style = MaterialTheme.typography.labelLarge.copy(
                                    fontFamily = DevanagariFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = accent
                            )
                            Text(
                                text = game.subtitle,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CocoaMuted
                            )
                        }

                        Surface(
                            shape = CircleShape,
                            color = accent.copy(alpha = 0.16f),
                            modifier = Modifier.size(46.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.PlayArrow,
                                    contentDescription = "Play ${game.title}",
                                    tint = CocoaInk,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
            }
        }
    }
}
