package com.example.ui.screens

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.material.icons.rounded.Abc
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.FormatListNumbered
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.model.ProgressSnapshot
import com.example.ui.components.OfflineModeBadge
import com.example.ui.components.StarCounterBadge
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.CoralBerry
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GrapePurple
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.HoneySoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MintTeal
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.WarmCream

private data class HomeTileItem(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val color: Color,
    val tag: String,
    val onClick: () -> Unit
)

@Composable
fun HomeScreen(
    progress: ProgressSnapshot,
    onPlayQuickStart: () -> Unit,
    onOpenAbcd: () -> Unit,
    onOpenHindi: () -> Unit,
    onOpenNumbers: () -> Unit,
    onOpenColorsShapes: () -> Unit,
    onOpenGames: () -> Unit,
    onOpenProgress: () -> Unit,
    onOpenSettings: () -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "home_mascot")
    val floatY by infinite.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(tween(1300), RepeatMode.Reverse),
        label = "floatY"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        // Subtle sunlit meadow backdrop
        Image(
            painter = painterResource(id = R.drawable.img_home_meadow),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .alpha(0.45f)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .background(
                    Brush.verticalGradient(
                        listOf(Color.Transparent, WarmCream.copy(alpha = 0.7f), WarmCream)
                    )
                )
        )

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .windowInsetsPadding(WindowInsets.safeDrawing),
            contentAlignment = Alignment.TopCenter
        ) {
            val isWide = maxWidth >= 600.dp
            val columns = if (isWide) 3 else 2

            Column(
                modifier = Modifier
                    .widthIn(max = 760.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 18.dp, vertical = 12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Status Row: Offline Mode + Stars
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OfflineModeBadge()
                    StarCounterBadge(stars = progress.totalStars)
                }

                Spacer(modifier = Modifier.height(14.dp))

                // BoloBee Hero Card
                Surface(
                    shape = RoundedCornerShape(32.dp),
                    color = Color.White.copy(alpha = 0.96f),
                    border = BorderStroke(2.dp, HoneyAmber.copy(alpha = 0.55f)),
                    shadowElevation = 6.dp,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Image(
                                painter = painterResource(id = R.drawable.img_bolobee_mascot),
                                contentDescription = "BoloBee Cartoon Bee Mascot",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(98.dp)
                                    .graphicsLayer { translationY = floatY }
                                    .clip(CircleShape)
                                    .background(HoneySoft)
                            )
                            Spacer(modifier = Modifier.width(16.dp))
                            Column {
                                Text(
                                    text = "BoloBee",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = CocoaInk
                                )
                                Text(
                                    text = "बोलो बी",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = DevanagariFontFamily,
                                        fontWeight = FontWeight.Bold
                                    ),
                                    color = HoneyAmber
                                )
                                Text(
                                    text = "बोलो, सुनो और सीखो!",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontFamily = DevanagariFontFamily
                                    ),
                                    color = CocoaMuted
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Big One-Tap PLAY Button
                        Button(
                            onClick = onPlayQuickStart,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(62.dp)
                                .testTag("home_play_button"),
                            shape = RoundedCornerShape(30.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HoneyAmber,
                                contentColor = CocoaInk
                            ),
                            contentPadding = PaddingValues(horizontal = 24.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PlayArrow,
                                contentDescription = "Play now",
                                modifier = Modifier.size(34.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "PLAY • खेलो!",
                                style = MaterialTheme.typography.headlineMedium
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                val tiles = listOf(
                    HomeTileItem(
                        title = "ABCD",
                        subtitle = "English A–Z",
                        icon = Icons.Rounded.Abc,
                        color = CoralBerry,
                        tag = "home_abcd_button",
                        onClick = onOpenAbcd
                    ),
                    HomeTileItem(
                        title = "हिंदी",
                        subtitle = "अ–अः • क–ज्ञ",
                        icon = Icons.Rounded.Translate,
                        color = SkyBlue,
                        tag = "home_hindi_button",
                        onClick = onOpenHindi
                    ),
                    HomeTileItem(
                        title = "Numbers",
                        subtitle = "Count 1–20",
                        icon = Icons.Rounded.FormatListNumbered,
                        color = MintTeal,
                        tag = "home_numbers_button",
                        onClick = onOpenNumbers
                    ),
                    HomeTileItem(
                        title = "Colors & Shapes",
                        subtitle = "रंग और आकार",
                        icon = Icons.Rounded.Palette,
                        color = GrapePurple,
                        tag = "home_colors_shapes_button",
                        onClick = onOpenColorsShapes
                    ),
                    HomeTileItem(
                        title = "Games",
                        subtitle = "5 Fun Games",
                        icon = Icons.Rounded.Extension,
                        color = HoneyAmber,
                        tag = "home_games_button",
                        onClick = onOpenGames
                    ),
                    HomeTileItem(
                        title = "My Progress",
                        subtitle = "${progress.totalLettersLearned} Letters • ${progress.totalStars} ★",
                        icon = Icons.Rounded.EmojiEvents,
                        color = MeadowGreen,
                        tag = "home_progress_button",
                        onClick = onOpenProgress
                    )
                )

                val rows = tiles.chunked(columns)
                rows.forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowItems.forEach { tile ->
                            HomeModuleCard(
                                tile = tile,
                                modifier = Modifier.weight(1f)
                            )
                        }
                        repeat(columns - rowItems.size) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                }

                // Parent Settings Button
                Surface(
                    onClick = onOpenSettings,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(60.dp)
                        .testTag("home_settings_button"),
                    shape = RoundedCornerShape(22.dp),
                    color = Color.White,
                    border = BorderStroke(1.5.dp, CocoaMuted.copy(alpha = 0.25f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Settings,
                            contentDescription = "Parent Settings",
                            tint = CocoaMuted,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = "Parent Settings • अभिभावक सेटिंग्स",
                            style = MaterialTheme.typography.titleMedium,
                            color = CocoaInk
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun HomeModuleCard(
    tile: HomeTileItem,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = tile.onClick,
        modifier = modifier
            .height(130.dp)
            .testTag(tile.tag),
        shape = RoundedCornerShape(26.dp),
        color = tile.color,
        shadowElevation = 4.dp
    ) {
        val textColor = if (tile.color == HoneyAmber) CocoaInk else Color.White
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.25f),
                modifier = Modifier.size(44.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = tile.icon,
                        contentDescription = tile.title,
                        tint = textColor,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }
            Column {
                Text(
                    text = tile.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = textColor,
                    maxLines = 1
                )
                Text(
                    text = tile.subtitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = textColor.copy(alpha = 0.92f),
                    maxLines = 1
                )
            }
        }
    }
}
