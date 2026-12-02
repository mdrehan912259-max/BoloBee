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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.BoloBeeViewModel
import com.example.ui.components.KidTopBar
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.CoralBerry
import com.example.ui.theme.CoralSoft
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowSoft
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream

@Composable
fun ParentSettingsScreen(
    viewModel: BoloBeeViewModel,
    onBack: () -> Unit
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val voiceSummary by viewModel.offlineVoiceSummary.collectAsStateWithLifecycle()
    var showResetDialog by remember { mutableStateOf(false) }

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
                title = "Parent Settings",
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

            // Offline Assurance Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                shape = RoundedCornerShape(24.dp),
                color = MeadowSoft,
                border = BorderStroke(1.5.dp, MeadowGreen.copy(alpha = 0.5f))
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CloudOff,
                        contentDescription = "Offline ready",
                        tint = MeadowGreen
                    )
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(
                            text = "Offline Mode Active • No Internet Required",
                            style = MaterialTheme.typography.titleMedium,
                            color = CocoaInk
                        )
                        Text(
                            text = "Audio Engine: $voiceSummary",
                            style = MaterialTheme.typography.bodyMedium,
                            color = CocoaMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Audio & Learning Preferences
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, WarmBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.MusicNote, contentDescription = null, tint = CocoaInk)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("Background Music", style = MaterialTheme.typography.titleMedium, color = CocoaInk)
                                Text("Muted by default for focused listening", style = MaterialTheme.typography.bodyMedium, color = CocoaMuted)
                            }
                        }
                        Switch(
                            checked = progress.backgroundMusicEnabled,
                            onCheckedChange = { viewModel.toggleBackgroundMusic(it) },
                            modifier = Modifier.testTag("settings_bgm_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.weight(1f)
                        ) {
                            Icon(Icons.Rounded.Speed, contentDescription = null, tint = CocoaInk)
                            Spacer(Modifier.width(12.dp))
                            Column {
                                Text("Slow Clear Voice", style = MaterialTheme.typography.titleMedium, color = CocoaInk)
                                Text("Gentle pace for ages 3–7", style = MaterialTheme.typography.bodyMedium, color = CocoaMuted)
                            }
                        }
                        Switch(
                            checked = progress.slowSpeechEnabled,
                            onCheckedChange = { viewModel.toggleSlowSpeech(it) },
                            modifier = Modifier.testTag("settings_slow_speech_switch")
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Parent Summary & Reset Progress
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, WarmBorder)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "Parent Progress Summary",
                        style = MaterialTheme.typography.titleLarge,
                        color = CocoaInk
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• English Letters Learned: ${progress.learnedEnglishIds.size} / 26", style = MaterialTheme.typography.bodyLarge, color = CocoaInk)
                    Text("• Hindi Letters Learned: ${progress.learnedHindiIds.size} / 49", style = MaterialTheme.typography.bodyLarge.copy(fontFamily = DevanagariFontFamily), color = CocoaInk)
                    Text("• Numbers Learned: ${progress.learnedNumberIds.size} / 20", style = MaterialTheme.typography.bodyLarge, color = CocoaInk)
                    Text("• Games Completed: ${progress.gamesCompleted}", style = MaterialTheme.typography.bodyLarge, color = CocoaInk)
                    Text("• Correct Answers: ${progress.correctAnswers}", style = MaterialTheme.typography.bodyLarge, color = CocoaInk)
                    Text("• Total Stars: ${progress.totalStars}", style = MaterialTheme.typography.bodyLarge, color = CocoaInk)
                    Text("• Last Lesson: ${progress.lastLessonCompleted}", style = MaterialTheme.typography.bodyMedium.copy(fontFamily = DevanagariFontFamily), color = CocoaMuted)

                    Spacer(modifier = Modifier.height(16.dp))

                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("settings_reset_button"),
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.5.dp, CoralBerry),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = CoralSoft,
                            contentColor = CoralBerry
                        )
                    ) {
                        Icon(Icons.Rounded.DeleteOutline, contentDescription = "Reset progress")
                        Spacer(Modifier.width(8.dp))
                        Text("Reset All Progress", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset Progress?") },
            text = { Text("This will clear all learned letters, stars, and game scores on this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.resetProgress()
                        showResetDialog = false
                    },
                    modifier = Modifier.testTag("confirm_reset_button"),
                    colors = ButtonDefaults.buttonColors(containerColor = CoralBerry, contentColor = Color.White)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
