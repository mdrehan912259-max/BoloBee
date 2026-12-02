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
import androidx.compose.material.icons.rounded.AutoMode
import androidx.compose.material.icons.rounded.CheckCircle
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
import com.example.data.CurriculumDataHindi
import com.example.model.HindiCategory
import com.example.ui.BoloBeeViewModel
import com.example.ui.components.AudioControlsBar
import com.example.ui.components.KidTopBar
import com.example.ui.components.ObjectIllustration
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.HoneySoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkySoft
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay

@Composable
fun HindiLearningScreen(
    viewModel: BoloBeeViewModel,
    onBack: () -> Unit
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val isPaused by viewModel.isPaused.collectAsStateWithLifecycle()

    var selectedCategory by rememberSaveable { mutableStateOf(HindiCategory.SWAR) }
    var currentIndex by rememberSaveable { mutableIntStateOf(0) }
    var autoPlayEnabled by rememberSaveable { mutableStateOf(false) }

    val activeList = if (selectedCategory == HindiCategory.SWAR) {
        CurriculumDataHindi.swarList
    } else {
        CurriculumDataHindi.vyanjanList
    }
    val safeIdx = currentIndex.coerceIn(0, activeList.lastIndex)
    val letter = activeList[safeIdx]
    val accent = Color(letter.accentHex)
    val rowState = rememberLazyListState()

    LaunchedEffect(selectedCategory, safeIdx) {
        rowState.animateScrollToItem(safeIdx)
        viewModel.playHindiLetter(letter)
    }

    LaunchedEffect(autoPlayEnabled, selectedCategory, safeIdx) {
        if (autoPlayEnabled) {
            delay(3800L)
            if (autoPlayEnabled) {
                if (safeIdx < activeList.lastIndex) {
                    currentIndex = safeIdx + 1
                } else {
                    selectedCategory = if (selectedCategory == HindiCategory.SWAR) {
                        HindiCategory.VYANJAN
                    } else {
                        HindiCategory.SWAR
                    }
                    currentIndex = 0
                }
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
                title = "हिंदी वर्णमाला",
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

            // Swar / Vyanjan category toggle
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                HindiCategory.entries.forEach { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        onClick = {
                            autoPlayEnabled = false
                            selectedCategory = category
                            currentIndex = 0
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(54.dp)
                            .testTag("hindi_tab_${category.name.lowercase()}"),
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) SkyBlue else Color.White,
                        border = BorderStroke(1.5.dp, if (isSelected) SkyBlue else WarmBorder)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "${category.titleHindi} (${if (category == HindiCategory.SWAR) "अ–अः" else "क–ज्ञ"})",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = DevanagariFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = if (isSelected) Color.White else CocoaInk
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Quick-select Hindi letters strip
            LazyRow(
                state = rowState,
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                itemsIndexed(activeList) { idx, item ->
                    val selected = idx == safeIdx
                    val learned = item.id in progress.learnedHindiIds
                    Surface(
                        onClick = {
                            autoPlayEnabled = false
                            currentIndex = idx
                        },
                        modifier = Modifier
                            .size(50.dp)
                            .testTag("hindi_chip_${item.index}"),
                        shape = CircleShape,
                        color = if (selected) accent else Color.White,
                        border = BorderStroke(
                            width = if (selected) 2.dp else 1.5.dp,
                            color = if (selected) accent else if (learned) MeadowGreen else WarmBorder
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = item.symbol,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = DevanagariFontFamily,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = if (selected) Color.White else CocoaInk
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Main Hindi Letter Card
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp)
                    .clickable {
                        autoPlayEnabled = false
                        viewModel.playHindiLetter(letter)
                    }
                    .testTag("hindi_main_card"),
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
                            color = SkySoft
                        ) {
                            Text(
                                text = "${letter.category.titleHindi} • ${safeIdx + 1}/${activeList.size}",
                                style = MaterialTheme.typography.labelMedium.copy(
                                    fontFamily = DevanagariFontFamily
                                ),
                                color = CocoaInk,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        if (letter.id in progress.learnedHindiIds) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = "Letter learned",
                                tint = MeadowGreen,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = letter.symbol,
                        style = MaterialTheme.typography.displayLarge.copy(
                            fontFamily = DevanagariFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 94.sp,
                            lineHeight = 104.sp
                        ),
                        color = accent
                    )

                    Spacer(modifier = Modifier.height(8.dp))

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
                            contentDescriptionText = "${letter.word} (${letter.englishMeaning})",
                            modifier = Modifier.fillMaxSize()
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "${letter.symbol} — ${letter.word}",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontFamily = DevanagariFontFamily,
                            fontWeight = FontWeight.Bold
                        ),
                        color = CocoaInk,
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = letter.englishMeaning,
                        style = MaterialTheme.typography.labelLarge,
                        color = accent
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = letter.sentence,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = DevanagariFontFamily
                        ),
                        color = CocoaMuted,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            AudioControlsBar(
                isSpeaking = isSpeaking,
                isPaused = isPaused,
                onSpeak = { viewModel.playHindiLetter(letter) },
                onPauseResume = { viewModel.audioManager.togglePauseResume() },
                onReplay = { viewModel.audioManager.replayLast() }
            )

            Spacer(modifier = Modifier.height(14.dp))

            // Prev / Auto / Next
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = {
                        autoPlayEnabled = false
                        currentIndex = if (safeIdx > 0) safeIdx - 1 else activeList.lastIndex
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("hindi_prev_button"),
                    shape = RoundedCornerShape(22.dp),
                    border = BorderStroke(2.dp, WarmBorder)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous Hindi letter")
                    Spacer(Modifier.width(6.dp))
                    Text("Prev", style = MaterialTheme.typography.labelLarge, color = CocoaInk)
                }

                Button(
                    onClick = { autoPlayEnabled = !autoPlayEnabled },
                    modifier = Modifier
                        .weight(1.1f)
                        .height(56.dp)
                        .testTag("hindi_autoplay_button"),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (autoPlayEnabled) HoneyAmber else HoneySoft,
                        contentColor = CocoaInk
                    )
                ) {
                    Icon(Icons.Rounded.AutoMode, contentDescription = "Auto learn Hindi")
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = if (autoPlayEnabled) "Auto ON" else "Auto Play",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Button(
                    onClick = {
                        autoPlayEnabled = false
                        currentIndex = (safeIdx + 1) % activeList.size
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("hindi_next_button"),
                    shape = RoundedCornerShape(22.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Color.White)
                ) {
                    Text("Next", style = MaterialTheme.typography.labelLarge)
                    Spacer(Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next Hindi letter")
                }
            }
            }
        }
    }
}
