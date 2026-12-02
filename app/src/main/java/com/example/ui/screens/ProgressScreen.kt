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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.BoloBeeViewModel
import com.example.ui.components.BoloBeeMascotBanner
import com.example.ui.components.KidTopBar
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.CoralBerry
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MintTeal
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream

@Composable
fun ProgressScreen(
    viewModel: BoloBeeViewModel,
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
                title = "My Progress",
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
                message = if (progress.totalStars > 0) {
                    "You have ${progress.totalStars} stars! Keep learning with BoloBee!"
                } else {
                    "Start any lesson or game to earn your first golden star!"
                },
                celebrating = progress.totalStars > 0,
                modifier = Modifier.padding(horizontal = 18.dp)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    label = "Total Stars",
                    value = "${progress.totalStars} ★",
                    accent = HoneyAmber,
                    tag = "progress_total_stars",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = "Letters Learned",
                    value = "${progress.totalLettersLearned} / 75",
                    accent = CoralBerry,
                    tag = "progress_letters_learned",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    label = "Games Completed",
                    value = "${progress.gamesCompleted}",
                    accent = SkyBlue,
                    tag = "progress_games_completed",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = "Correct Answers",
                    value = "${progress.correctAnswers}",
                    accent = MeadowGreen,
                    tag = "progress_correct_answers",
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Subject Mastery Bars
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                shape = RoundedCornerShape(26.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, WarmBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "Learning Journey",
                        style = MaterialTheme.typography.titleLarge,
                        color = CocoaInk
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    MasteryProgressRow(
                        title = "English ABCD (A–Z)",
                        current = progress.learnedEnglishIds.size,
                        total = 26,
                        color = CoralBerry
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    MasteryProgressRow(
                        title = "Hindi Varnamala (अ–ज्ञ)",
                        current = progress.learnedHindiIds.size,
                        total = 49,
                        color = SkyBlue
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    MasteryProgressRow(
                        title = "Numbers (1–20)",
                        current = progress.learnedNumberIds.size,
                        total = 20,
                        color = MintTeal
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .testTag("progress_last_lesson"),
                shape = RoundedCornerShape(22.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, WarmBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Last Lesson Completed",
                        style = MaterialTheme.typography.labelMedium,
                        color = CocoaMuted
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = progress.lastLessonCompleted,
                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = DevanagariFontFamily),
                        color = CocoaInk
                    )
                }
            }
            }
        }
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    accent: Color,
    tag: String,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.testTag(tag),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        border = BorderStroke(2.dp, accent.copy(alpha = 0.55f))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = label, style = MaterialTheme.typography.labelMedium, color = CocoaMuted)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = value, style = MaterialTheme.typography.headlineLarge, color = CocoaInk)
        }
    }
}

@Composable
private fun MasteryProgressRow(
    title: String,
    current: Int,
    total: Int,
    color: Color
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.bodyLarge.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk
            )
            Text(
                text = "$current / $total",
                style = MaterialTheme.typography.labelLarge,
                color = color
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        LinearProgressIndicator(
            progress = { if (total > 0) current.toFloat() / total.toFloat() else 0f },
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(RoundedCornerShape(50)),
            color = color,
            trackColor = WarmBorder
        )
    }
}
