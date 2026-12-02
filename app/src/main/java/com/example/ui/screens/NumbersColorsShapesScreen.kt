package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Star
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
import com.example.ui.components.GentleHintBanner
import com.example.ui.components.KidTopBar
import com.example.ui.components.ObjectIllustration
import com.example.ui.components.RewardBanner
import com.example.ui.components.ShapeIllustration
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.DevanagariFontFamily
import com.example.ui.theme.GrapePurple
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.HoneySoft
import com.example.ui.theme.MintTeal
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay

enum class ExploreTab(val label: String) {
    NUMBERS("1–20"),
    COLORS("Colors"),
    SHAPES("Shapes"),
    MATCH_OBJECTS("Match")
}

@Composable
fun NumbersColorsShapesScreen(
    viewModel: BoloBeeViewModel,
    initialTab: ExploreTab,
    onBack: () -> Unit
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val isPaused by viewModel.isPaused.collectAsStateWithLifecycle()
    var activeTab by rememberSaveable { mutableStateOf(initialTab) }

    DisposableEffect(Unit) {
        onDispose { viewModel.audioManager.stopLessonAudio() }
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
                .widthIn(max = 720.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            KidTopBar(
                title = when (activeTab) {
                    ExploreTab.NUMBERS -> "Numbers 1–20"
                    ExploreTab.COLORS -> "Colors • रंग"
                    ExploreTab.SHAPES -> "Shapes • आकार"
                    ExploreTab.MATCH_OBJECTS -> "Match Objects"
                },
                stars = progress.totalStars,
                onBack = {
                    viewModel.audioManager.stopLessonAudio()
                    onBack()
                }
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

            // Tab Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ExploreTab.entries.forEach { tab ->
                    val selected = tab == activeTab
                    Surface(
                        onClick = {
                            viewModel.playTapSfx()
                            activeTab = tab
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("explore_tab_${tab.name.lowercase()}"),
                        shape = RoundedCornerShape(18.dp),
                        color = if (selected) MintTeal else Color.White,
                        border = BorderStroke(1.5.dp, if (selected) MintTeal else WarmBorder)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) Color.White else CocoaInk,
                                maxLines = 1
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            when (activeTab) {
                ExploreTab.NUMBERS -> NumbersModuleContent(viewModel, isSpeaking, isPaused)
                ExploreTab.COLORS -> ColorsModuleContent(viewModel)
                ExploreTab.SHAPES -> ShapesModuleContent(viewModel)
                ExploreTab.MATCH_OBJECTS -> ObjectMatchingActivity(viewModel)
            }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NumbersModuleContent(
    viewModel: BoloBeeViewModel,
    isSpeaking: Boolean,
    isPaused: Boolean
) {
    val numbers = CurriculumData.numbers
    var index by rememberSaveable { mutableIntStateOf(0) }
    var tappedCount by remember(index) { mutableIntStateOf(0) }
    val item = numbers[index]
    val accent = Color(item.accentHex)

    LaunchedEffect(index) {
        viewModel.playNumber(item)
    }

    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        itemsIndexed(numbers) { idx, num ->
            val selected = idx == index
            Surface(
                onClick = { index = idx },
                modifier = Modifier
                    .size(48.dp)
                    .testTag("number_chip_${num.value}"),
                shape = CircleShape,
                color = if (selected) accent else Color.White,
                border = BorderStroke(1.5.dp, if (selected) accent else WarmBorder)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = num.value.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        color = if (selected) Color.White else CocoaInk
                    )
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp)
            .clickable { viewModel.playNumber(item) }
            .testTag("number_main_card"),
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(3.dp, accent.copy(alpha = 0.55f)),
        shadowElevation = 5.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = item.value.toString(),
                style = MaterialTheme.typography.displayLarge.copy(fontSize = 84.sp, lineHeight = 88.sp),
                color = accent
            )
            Text(
                text = "${item.englishWord} • ${item.hindiWord}",
                style = MaterialTheme.typography.headlineMedium.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Tap stars to count (${tappedCount}/${item.value}):",
                style = MaterialTheme.typography.bodyMedium,
                color = CocoaMuted
            )
            Spacer(modifier = Modifier.height(10.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                repeat(item.value) { starIdx ->
                    val counted = starIdx < tappedCount
                    Surface(
                        onClick = {
                            if (starIdx == tappedCount || starIdx < tappedCount) {
                                tappedCount = (starIdx + 1).coerceAtMost(item.value)
                                viewModel.playPopSfx()
                                if (tappedCount == item.value) {
                                    viewModel.onCorrectAnswer()
                                }
                            } else {
                                viewModel.playTapSfx()
                            }
                        },
                        modifier = Modifier.size(48.dp),
                        shape = CircleShape,
                        color = if (counted) accent else accent.copy(alpha = 0.14f)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = "Count item ${starIdx + 1}",
                                tint = if (counted) Color.White else accent,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    AudioControlsBar(
        isSpeaking = isSpeaking,
        isPaused = isPaused,
        onSpeak = { viewModel.playNumber(item) },
        onPauseResume = { viewModel.audioManager.togglePauseResume() },
        onReplay = { viewModel.audioManager.replayLast() }
    )

    Spacer(modifier = Modifier.height(14.dp))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = { index = if (index > 0) index - 1 else numbers.lastIndex },
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(22.dp)
        ) {
            Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Previous number")
            Spacer(Modifier.width(6.dp))
            Text("Prev", color = CocoaInk)
        }
        Button(
            onClick = { index = (index + 1) % numbers.size },
            modifier = Modifier
                .weight(1f)
                .height(56.dp),
            shape = RoundedCornerShape(22.dp),
            colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Color.White)
        ) {
            Text("Next")
            Spacer(Modifier.width(6.dp))
            Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = "Next number")
        }
    }
}

@Composable
private fun ColorsModuleContent(viewModel: BoloBeeViewModel) {
    val colors = CurriculumData.colors
    var quizTarget by remember { mutableStateOf(colors.random()) }
    var feedback by remember { mutableStateOf<String?>(null) }
    var hint by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(feedback) {
        if (feedback != null) {
            delay(1300L)
            feedback = null
            quizTarget = colors.random()
        }
    }

    // Mini Find-the-Color Activity Card
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(26.dp),
        color = Color.White,
        border = BorderStroke(2.dp, HoneyAmber)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tap the color: ${quizTarget.name} (${quizTarget.hindiName})",
                style = MaterialTheme.typography.titleLarge.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            RewardBanner(message = feedback)
            GentleHintBanner(hintText = hint)
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    colors.chunked(2).forEach { pair ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            pair.forEach { colorItem ->
                val bg = Color(colorItem.colorHex)
                val fg = Color(colorItem.onColorHex)
                Surface(
                    onClick = {
                        viewModel.playColor(colorItem)
                        if (colorItem.id == quizTarget.id) {
                            hint = null
                            feedback = "Great job!"
                            viewModel.onCorrectAnswer()
                        } else {
                            hint = "That is ${colorItem.name}. Find ${quizTarget.name}!"
                            viewModel.onGentleHint()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(110.dp)
                        .testTag("color_card_${colorItem.id}"),
                    shape = RoundedCornerShape(24.dp),
                    color = bg,
                    border = BorderStroke(2.dp, WarmBorder),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = colorItem.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = fg
                        )
                        Text(
                            text = "${colorItem.hindiName} • ${colorItem.exampleObject}",
                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = DevanagariFontFamily),
                            color = fg.copy(alpha = 0.9f)
                        )
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun ShapesModuleContent(viewModel: BoloBeeViewModel) {
    val shapes = CurriculumData.shapes
    var quizTarget by remember { mutableStateOf(shapes.random()) }
    var feedback by remember { mutableStateOf<String?>(null) }
    var hint by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(feedback) {
        if (feedback != null) {
            delay(1300L)
            feedback = null
            quizTarget = shapes.random()
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(26.dp),
        color = Color.White,
        border = BorderStroke(2.dp, SkyBlue)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Find the Shape: ${quizTarget.name} (${quizTarget.hindiName})",
                style = MaterialTheme.typography.titleLarge.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            RewardBanner(message = feedback)
            GentleHintBanner(hintText = hint)
        }
    }

    Spacer(modifier = Modifier.height(14.dp))

    shapes.chunked(2).forEach { pair ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            pair.forEach { shape ->
                val accent = Color(shape.accentHex)
                Surface(
                    onClick = {
                        viewModel.playShape(shape)
                        if (shape.id == quizTarget.id) {
                            hint = null
                            feedback = "बहुत अच्छा!"
                            viewModel.onCorrectAnswer(useHindiPraise = true)
                        } else {
                            hint = "That is a ${shape.name}. Try finding ${quizTarget.name}!"
                            viewModel.onGentleHint()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(155.dp)
                        .testTag("shape_card_${shape.id}"),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    border = BorderStroke(2.dp, accent.copy(alpha = 0.5f)),
                    shadowElevation = 3.dp
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        ShapeIllustration(
                            shapeId = shape.id,
                            accentColor = accent,
                            modifier = Modifier.size(74.dp)
                        )
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "${shape.name} • ${shape.hindiName}",
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = DevanagariFontFamily),
                                color = CocoaInk
                            )
                            Text(
                                text = shape.sidesText,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CocoaMuted,
                                maxLines = 1
                            )
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun ObjectMatchingActivity(viewModel: BoloBeeViewModel) {
    val allItems = CurriculumData.objectMatches
    var roundSeed by remember { mutableIntStateOf(0) }
    val target = remember(roundSeed) { allItems.random() }
    val choices = remember(target) {
        (allItems.filter { it.id != target.id }.shuffled().take(2) + target).shuffled()
    }
    var reward by remember(roundSeed) { mutableStateOf<String?>(null) }
    var hint by remember(roundSeed) { mutableStateOf<String?>(null) }

    LaunchedEffect(target) {
        viewModel.audioManager.speakEnglish("Match the picture with ${target.name}!", "audio/en_letter_a.ogg")
    }

    LaunchedEffect(reward) {
        if (reward != null) {
            delay(1300L)
            roundSeed++
        }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(2.5.dp, GrapePurple.copy(alpha = 0.5f)),
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Tap the picture for:",
                style = MaterialTheme.typography.bodyLarge,
                color = CocoaMuted
            )
            Text(
                text = "${target.name} (${target.hindiName})",
                style = MaterialTheme.typography.displayMedium.copy(fontFamily = DevanagariFontFamily),
                color = GrapePurple
            )
            Spacer(modifier = Modifier.height(10.dp))
            RewardBanner(message = reward)
            GentleHintBanner(hintText = hint)
            Spacer(modifier = Modifier.height(14.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                choices.forEach { choice ->
                    val accent = Color(choice.accentHex)
                    Surface(
                        onClick = {
                            if (choice.id == target.id) {
                                hint = null
                                reward = "Great job!"
                                viewModel.onCorrectAnswer()
                            } else {
                                hint = "That's ${choice.name}. Find ${target.name}!"
                                viewModel.onGentleHint()
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(130.dp)
                            .testTag("match_obj_${choice.id}"),
                        shape = RoundedCornerShape(24.dp),
                        color = accent.copy(alpha = 0.12f),
                        border = BorderStroke(2.dp, accent.copy(alpha = 0.5f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(14.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            ObjectIllustration(
                                illustrationKey = choice.illustrationKey,
                                accentColor = accent,
                                contentDescriptionText = choice.name,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}
