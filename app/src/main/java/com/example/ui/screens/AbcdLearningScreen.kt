package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoMode
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CurriculumData
import com.example.ui.BoloBeeViewModel
import com.example.ui.components.AudioControlsBar
import com.example.ui.components.KidTopBar
import com.example.ui.components.ObjectIllustration
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.CoralBerry
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.HoneySoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MintTeal
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay

@Composable
fun AbcdLearningScreen(
    viewModel: BoloBeeViewModel,
    onBack: () -> Unit
) {
    val letters = CurriculumData.englishAlphabet
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val isPaused by viewModel.isPaused.collectAsStateWithLifecycle()

    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var autoPlayEnabled by rememberSaveable { mutableStateOf(false) }

    val letter = letters[currentIndex]
    val accent = Color(letter.accentHex)
    val rowState = rememberLazyListState()

    LaunchedEffect(currentIndex) {
        rowState.animateScrollToItem(currentIndex)
        viewModel.playEnglishLetterFull(letter)
    }

    LaunchedEffect(autoPlayEnabled, currentIndex) {
        if (autoPlayEnabled) {
            delay(3600L)
            if (autoPlayEnabled) {
                currentIndex = (currentIndex + 1) % letters.size
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            autoPlayEnabled = false
            viewModel.audioManager.stopLessonAudio()
        }
    }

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
                title = "ABCD Learning",
                stars = progress.totalStars,
                onBack = {
                    autoPlayEnabled = false
                    viewModel.audioManager.stopLessonAudio()
                    onBack()
                }
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

            // A-Z quick selector strip
            LazyRow(
                state = rowState,
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(letters) { idx, item ->
                    val selected = idx == currentIndex
                    val learned = item.id in progress.learnedEnglishIds
                    Surface(
                        onClick = {
                            autoPlayEnabled = false
                            currentIndex = idx
                        },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("abcd_chip_${item.uppercase}"),
                        shape = CircleShape,
                        color = if (selected) accent else Color.White,
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.5.dp,
                            color = if (selected) accent else if (learned) MeadowGreen else WarmBorder
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = item.uppercase.toString(),
                                style = MaterialTheme.typography.titleMedium,
                                color = if (selected) Color.White else CocoaInk
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main Interactive Letter Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .clickable {
                        autoPlayEnabled = false
                        viewModel.playEnglishLetterFull(letter)
                    }
                    .testTag("abcd_main_card"),
                shape = RoundedCornerShape(32.dp),
                color = Color.White,
                border = BorderStroke(3.dp, accent.copy(alpha = 0.55f)),
                shadowElevation = 6.dp
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = accent.copy(alpha = 0.14f)
                        ) {
                            Text(
                                text = "Letter ${currentIndex + 1} of 26",
                                style = MaterialTheme.typography.labelMedium,
                                color = CocoaInk,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        if (letter.id in progress.learnedEnglishIds) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Letter learned",
                                tint = MeadowGreen,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Big Uppercase & Lowercase Letters
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        Text(
                            text = letter.uppercase.toString(),
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 86.sp,
                                lineHeight = 90.sp
                            ),
                            color = accent
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = letter.lowercase.toString(),
                            style = MaterialTheme.typography.displayLarge.copy(
                                fontSize = 72.sp,
                                lineHeight = 82.sp
                            ),
                            color = CocoaInk
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Illustration
                    Box(
                        modifier = Modifier
                            .size(165.dp)
                            .background(accent.copy(alpha = 0.1f), RoundedCornerShape(28.dp))
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        ObjectIllustration(
                            illustrationKey = letter.illustrationKey,
                            accentColor = accent,
                            contentDescriptionText = letter.word,
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = letter.word,
                        style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.Bold),
                        color = CocoaInk,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "\"${letter.fullSentence}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = CocoaMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Separate Buttons: Letter Name, Phonic Sound, Full Word
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        autoPlayEnabled = false
                        viewModel.playEnglishLetterName(letter)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("abcd_letter_sound_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CoralBerry, contentColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Rounded.RecordVoiceOver, contentDescription = "Letter name", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Letter", style = MaterialTheme.typography.labelLarge)
                }

                Button(
                    onClick = {
                        autoPlayEnabled = false
                        viewModel.playEnglishPhonics(letter)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("abcd_phonics_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MintTeal, contentColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.Rounded.GraphicEq, contentDescription = "Phonic sound", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Phonics", style = MaterialTheme.typography.labelLarge)
                }

                Button(
                    onClick = {
                        autoPlayEnabled = false
                        viewModel.playEnglishWord(letter)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("abcd_word_button"),
                    shape = RoundedCornerShape(18.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = SkyBlue, contentColor = Color.White),
                    contentPadding = PaddingValues(horizontal = 8.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Word", modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text("Word", style = MaterialTheme.typography.labelLarge)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            AudioControlsBar(
                isSpeaking = isSpeaking,
                isPaused = isPaused,
                onSpeak = { viewModel.playEnglishLetterFull(letter) },
                onPauseResume = { viewModel.audioManager.togglePauseResume() },
                onReplay = { viewModel.audioManager.replayLast() }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Previous, Auto-Play, Next
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = {
                        autoPlayEnabled = false
                        currentIndex = if (currentIndex > 0) currentIndex - 1 else letters.lastIndex
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("abcd_prev_button"),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(2.dp, WarmBorder)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous letter")
                    Spacer(Modifier.width(6.dp))
                    Text("Prev", style = MaterialTheme.typography.labelLarge, color = CocoaInk)
                }

                Button(
                    onClick = { autoPlayEnabled = !autoPlayEnabled },
                    modifier = Modifier
                        .weight(1.1f)
                        .height(56.dp)
                        .testTag("abcd_autoplay_button"),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (autoPlayEnabled) HoneyAmber else HoneySoft,
                        contentColor = CocoaInk
                    )
                ) {
                    Icon(Icons.Rounded.AutoMode, contentDescription = "Auto learn mode")
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (autoPlayEnabled) "Auto ON" else "Auto Play",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Button(
                    onClick = {
                        autoPlayEnabled = false
                        currentIndex = (currentIndex + 1) % letters.size
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("abcd_next_button"),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Color.White)
                ) {
                    Text("Next", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next letter")
                }
            }
            }
        }
    }
}
