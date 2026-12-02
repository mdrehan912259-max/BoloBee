package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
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
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.onGloballyPositioned
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.R
import com.example.model.GameType
import com.example.ui.BoloBeeViewModel
import com.example.ui.MiniGameQuestion
import com.example.ui.PuzzleQuestion
import com.example.ui.components.GentleHintBanner
import com.example.ui.components.KidTopBar
import com.example.ui.components.ObjectIllustration
import com.example.ui.components.RewardBanner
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
import com.example.ui.theme.WarmBorder
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun MiniGamesScreen(
    viewModel: BoloBeeViewModel,
    gameType: GameType,
    onBackToHub: () -> Unit
) {
    val progress by viewModel.progress.collectAsStateWithLifecycle()
    val accent = Color(gameType.accentHex)

    var roundKey by remember { mutableIntStateOf(0) }
    val standardQuestions = remember(gameType, roundKey) {
        if (gameType != GameType.ALPHABET_PUZZLE) viewModel.generateQuestions(gameType, 10) else emptyList()
    }
    val puzzleQuestions = remember(gameType, roundKey) {
        if (gameType == GameType.ALPHABET_PUZZLE) viewModel.generatePuzzleQuestions(10) else emptyList()
    }

    var currentIndex by remember(roundKey) { mutableIntStateOf(0) }
    var roundStars by remember(roundKey) { mutableIntStateOf(0) }
    var roundFinished by remember(roundKey) { mutableStateOf(false) }
    var rewardMessage by remember(roundKey) { mutableStateOf<String?>(null) }
    var gentleHint by remember(roundKey) { mutableStateOf<String?>(null) }
    var advancing by remember(roundKey) { mutableStateOf(false) }

    val totalCount = 10

    LaunchedEffect(advancing) {
        if (advancing) {
            delay(1150L)
            rewardMessage = null
            gentleHint = null
            if (currentIndex + 1 >= totalCount) {
                roundFinished = true
                viewModel.onGameRoundFinished(gameType)
            } else {
                currentIndex++
            }
            advancing = false
        }
    }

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
                title = gameType.title,
                stars = progress.totalStars,
                onBack = {
                    viewModel.audioManager.stopLessonAudio()
                    onBackToHub()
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

            if (roundFinished) {
                GameRoundCompletedCard(
                    gameType = gameType,
                    starsEarned = roundStars + 2,
                    onPlayAgain = { roundKey++ },
                    onBackToGames = onBackToHub
                )
            } else {
                // Progress Bar (1..10)
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Question ${currentIndex + 1} of $totalCount",
                            style = MaterialTheme.typography.labelLarge,
                            color = CocoaInk
                        )
                        Text(
                            text = "★ $roundStars",
                            style = MaterialTheme.typography.labelLarge,
                            color = HoneyAmber
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / totalCount.toFloat() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(12.dp)
                            .clip(RoundedCornerShape(50)),
                        color = accent,
                        trackColor = WarmBorder
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                RewardBanner(
                    message = rewardMessage,
                    modifier = Modifier.padding(horizontal = 18.dp)
                )
                GentleHintBanner(
                    hintText = gentleHint,
                    modifier = Modifier.padding(horizontal = 18.dp)
                )

                Spacer(modifier = Modifier.height(10.dp))

                if (gameType == GameType.ALPHABET_PUZZLE) {
                    val puzzle = puzzleQuestions[currentIndex]
                    AlphabetPuzzleBoard(
                        question = puzzle,
                        accent = accent,
                        isLocked = advancing,
                        onSpeak = { viewModel.audioManager.speakEnglish(puzzle.audioText, puzzle.audioAsset) },
                        onCorrectSlot = { viewModel.playPopSfx() },
                        onWrongSlot = {
                            gentleHint = "Almost! Try placing the letter in its alphabet order!"
                            viewModel.onGentleHint()
                        },
                        onPuzzleSolved = {
                            gentleHint = null
                            roundStars++
                            rewardMessage = "Great job!"
                            viewModel.onCorrectAnswer(useHindiPraise = false)
                            advancing = true
                        }
                    )
                } else {
                    val q = standardQuestions[currentIndex]
                    LaunchedEffect(currentIndex, roundKey) {
                        if (q.isHindiAudio) {
                            viewModel.audioManager.speakHindi(q.targetAudioText, q.targetAudioAsset)
                        } else {
                            viewModel.audioManager.speakEnglish(q.targetAudioText, q.targetAudioAsset)
                        }
                    }

                    when (gameType) {
                        GameType.POP_LETTER -> {
                            PopLetterBoard(
                                question = q,
                                isLocked = advancing,
                                onSpeak = {
                                    viewModel.audioManager.speakEnglish(q.targetAudioText, q.targetAudioAsset)
                                },
                                onSelectOption = { choice ->
                                    if (!advancing) {
                                        if (choice == q.correctOption) {
                                            viewModel.playPopSfx()
                                            gentleHint = null
                                            roundStars++
                                            rewardMessage = "Great job!"
                                            viewModel.onCorrectAnswer(useHindiPraise = false)
                                            advancing = true
                                        } else {
                                            gentleHint = q.gentleHint
                                            viewModel.onGentleHint()
                                        }
                                    }
                                }
                            )
                        }

                        else -> {
                            StandardChoiceBoard(
                                gameType = gameType,
                                question = q,
                                accent = accent,
                                isLocked = advancing,
                                onSpeak = {
                                    if (q.isHindiAudio) {
                                        viewModel.audioManager.speakHindi(q.targetAudioText, q.targetAudioAsset)
                                    } else {
                                        viewModel.audioManager.speakEnglish(q.targetAudioText, q.targetAudioAsset)
                                    }
                                },
                                onSelectOption = { choice ->
                                    if (!advancing) {
                                        if (choice == q.correctOption) {
                                            gentleHint = null
                                            roundStars++
                                            val hindiPraise = q.isHindiAudio || currentIndex % 2 == 1
                                            rewardMessage = if (hindiPraise) "बहुत अच्छा!" else "Great job!"
                                            viewModel.onCorrectAnswer(useHindiPraise = hindiPraise)
                                            advancing = true
                                        } else {
                                            gentleHint = q.gentleHint
                                            viewModel.onGentleHint()
                                        }
                                    }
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

@Composable
private fun StandardChoiceBoard(
    gameType: GameType,
    question: MiniGameQuestion,
    accent: Color,
    isLocked: Boolean,
    onSpeak: () -> Unit,
    onSelectOption: (String) -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(2.5.dp, accent.copy(alpha = 0.5f)),
        shadowElevation = 5.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = question.promptText,
                style = MaterialTheme.typography.titleLarge.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk,
                textAlign = TextAlign.Center
            )
            Text(
                text = question.promptHindi,
                style = MaterialTheme.typography.bodyMedium.copy(fontFamily = DevanagariFontFamily),
                color = CocoaMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(14.dp))

            when (gameType) {
                GameType.FIND_LETTER -> {
                    Box(
                        modifier = Modifier
                            .size(160.dp)
                            .background(accent.copy(alpha = 0.1f), RoundedCornerShape(28.dp))
                            .padding(14.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        ObjectIllustration(
                            illustrationKey = question.illustrationKey ?: "apple",
                            accentColor = accent,
                            contentDescriptionText = question.targetDisplay,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = question.targetDisplay,
                        style = MaterialTheme.typography.headlineMedium,
                        color = CocoaInk
                    )
                }

                GameType.MATCH_LETTER -> {
                    Surface(
                        shape = RoundedCornerShape(28.dp),
                        color = accent.copy(alpha = 0.14f),
                        modifier = Modifier.size(136.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = question.targetDisplay,
                                style = MaterialTheme.typography.displayLarge.copy(fontSize = 72.sp),
                                color = accent
                            )
                        }
                    }
                }

                else -> {
                    Surface(
                        onClick = onSpeak,
                        modifier = Modifier
                            .size(126.dp)
                            .testTag("game_listen_speaker_button"),
                        shape = CircleShape,
                        color = SkyBlue,
                        shadowElevation = 6.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = "Replay question audio",
                                tint = Color.White,
                                modifier = Modifier.size(58.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Tap to hear again", style = MaterialTheme.typography.labelMedium, color = SkyBlue)
                }
            }

            if (gameType != GameType.LISTEN_CHOOSE) {
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = onSpeak,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Hear clue")
                    Spacer(Modifier.width(6.dp))
                    Text("Hear Clue", color = CocoaInk)
                }
            }
        }
    }

    Spacer(modifier = Modifier.height(18.dp))

    // 3 Large Choice Cards
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val optionPalette = listOf(CoralBerry, SkyBlue, MintTeal)
        question.options.forEachIndexed { idx, option ->
            val btnColor = optionPalette[idx % optionPalette.size]
            Surface(
                onClick = { if (!isLocked) onSelectOption(option) },
                modifier = Modifier
                    .weight(1f)
                    .height(100.dp)
                    .testTag("game_option_$idx"),
                shape = RoundedCornerShape(26.dp),
                color = btnColor,
                shadowElevation = 5.dp
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = option,
                        style = MaterialTheme.typography.displayMedium.copy(
                            fontFamily = DevanagariFontFamily,
                            fontSize = 42.sp
                        ),
                        color = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun AlphabetPuzzleBoard(
    question: PuzzleQuestion,
    accent: Color,
    isLocked: Boolean,
    onSpeak: () -> Unit,
    onCorrectSlot: () -> Unit,
    onWrongSlot: () -> Unit,
    onPuzzleSolved: () -> Unit
) {
    var slots by remember(question) { mutableStateOf(question.slots) }
    var selectedBankLetter by remember(question) { mutableStateOf<String?>(null) }
    val slotBounds = remember(question) { mutableStateMapOf<Int, Rect>() }

    LaunchedEffect(question) {
        onSpeak()
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(2.5.dp, accent.copy(alpha = 0.55f)),
        shadowElevation = 5.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = question.prompt,
                style = MaterialTheme.typography.titleLarge,
                color = CocoaInk,
                textAlign = TextAlign.Center
            )
            Text(
                text = "Drag a letter tile into the empty box (or tap tile, then tap box!)",
                style = MaterialTheme.typography.bodyMedium,
                color = CocoaMuted,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(18.dp))

            // 4 Puzzle Slots
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally)
            ) {
                slots.forEachIndexed { idx, slot ->
                    val filled = slot.placedLetter != null
                    Surface(
                        onClick = {
                            if (!isLocked && slot.isMissing && !filled && selectedBankLetter != null) {
                                val chosen = selectedBankLetter!!
                                if (chosen == slot.expectedLetter) {
                                    onCorrectSlot()
                                    val updated = slots.toMutableList()
                                    updated[idx] = slot.copy(placedLetter = chosen)
                                    slots = updated
                                    selectedBankLetter = null
                                    if (updated.none { it.placedLetter == null }) {
                                        onPuzzleSolved()
                                    }
                                } else {
                                    onWrongSlot()
                                }
                            }
                        },
                        modifier = Modifier
                            .size(68.dp)
                            .onGloballyPositioned { coords ->
                                slotBounds[idx] = coords.boundsInWindow()
                            }
                            .testTag("puzzle_slot_$idx"),
                        shape = RoundedCornerShape(20.dp),
                        color = when {
                            !slot.isMissing -> HoneySoft
                            filled -> MeadowGreen.copy(alpha = 0.18f)
                            else -> Color(0xFFF6F2E9)
                        },
                        border = BorderStroke(
                            width = 2.5.dp,
                            color = if (slot.isMissing && !filled) accent else MeadowGreen
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = slot.placedLetter ?: "?",
                                style = MaterialTheme.typography.headlineLarge,
                                color = if (filled) CocoaInk else accent
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Draggable & Tappable Letter Bank
            val placedSet = slots.filter { it.isMissing }.mapNotNull { it.placedLetter }.toSet()
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally)
            ) {
                question.bankLetters.forEachIndexed { bIdx, letter ->
                    val alreadyPlaced = letter in placedSet
                    if (!alreadyPlaced) {
                        var dragOffset by remember(question, letter) { mutableStateOf(Offset.Zero) }
                        var originCenter by remember(question, letter) { mutableStateOf(Offset.Zero) }
                        val isSelected = selectedBankLetter == letter

                        Surface(
                            onClick = {
                                if (!isLocked) {
                                    selectedBankLetter = if (isSelected) null else letter
                                }
                            },
                            modifier = Modifier
                                .size(68.dp)
                                .offset {
                                    IntOffset(
                                        dragOffset.x.roundToInt(),
                                        dragOffset.y.roundToInt()
                                    )
                                }
                                .onGloballyPositioned { coords ->
                                    val b = coords.boundsInWindow()
                                    originCenter = Offset(b.center.x, b.center.y)
                                }
                                .pointerInput(question, letter, slots) {
                                    detectDragGestures(
                                        onDrag = { change, dragAmount ->
                                            change.consume()
                                            dragOffset += dragAmount
                                        },
                                        onDragEnd = {
                                            val dropPoint = originCenter + dragOffset
                                            val hitIdx = slotBounds.entries.firstOrNull { (sIdx, rect) ->
                                                slots[sIdx].isMissing &&
                                                    slots[sIdx].placedLetter == null &&
                                                    rect.inflate(24f).contains(dropPoint)
                                            }?.key

                                            if (hitIdx != null) {
                                                val targetSlot = slots[hitIdx]
                                                if (targetSlot.expectedLetter == letter) {
                                                    onCorrectSlot()
                                                    val updated = slots.toMutableList()
                                                    updated[hitIdx] = targetSlot.copy(placedLetter = letter)
                                                    slots = updated
                                                    selectedBankLetter = null
                                                    if (updated.none { it.placedLetter == null }) {
                                                        onPuzzleSolved()
                                                    }
                                                } else {
                                                    onWrongSlot()
                                                }
                                            }
                                            dragOffset = Offset.Zero
                                        },
                                        onDragCancel = { dragOffset = Offset.Zero }
                                    )
                                }
                                .testTag("puzzle_tile_$bIdx"),
                            shape = RoundedCornerShape(20.dp),
                            color = if (isSelected) SkyBlue else accent,
                            shadowElevation = 6.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = letter,
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = if (isSelected || accent != HoneyAmber) Color.White else CocoaInk
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PopLetterBoard(
    question: MiniGameQuestion,
    isLocked: Boolean,
    onSpeak: () -> Unit,
    onSelectOption: (String) -> Unit
) {
    val infinite = rememberInfiniteTransition(label = "bubble_float")
    val phase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2f * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(4200, easing = LinearEasing), RepeatMode.Restart),
        label = "phase"
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 18.dp),
        shape = RoundedCornerShape(30.dp),
        color = Color.White,
        border = BorderStroke(2.5.dp, GrapePurple.copy(alpha = 0.55f)),
        shadowElevation = 5.dp
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Pop Letter:",
                    style = MaterialTheme.typography.titleLarge,
                    color = CocoaInk
                )
                Surface(
                    shape = CircleShape,
                    color = GrapePurple,
                    modifier = Modifier.size(54.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = question.targetDisplay,
                            style = MaterialTheme.typography.headlineLarge,
                            color = Color.White
                        )
                    }
                }
                OutlinedButton(
                    onClick = onSpeak,
                    shape = RoundedCornerShape(50),
                    modifier = Modifier.height(48.dp)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.VolumeUp, contentDescription = "Hear target letter")
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            val bubbleColors = listOf(CoralBerry, SkyBlue, MintTeal, HoneyAmber, GrapePurple)
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(280.dp)
                    .background(Color(0xFFF3F8FF), RoundedCornerShape(24.dp))
                    .padding(12.dp)
            ) {
                val boxW = maxWidth
                val boxH = maxHeight
                val positions = listOf(
                    0.12f to 0.14f,
                    0.62f to 0.12f,
                    0.37f to 0.40f,
                    0.10f to 0.65f,
                    0.64f to 0.63f
                )

                question.options.forEachIndexed { idx, letter ->
                    val base = positions[idx % positions.size]
                    val dx = (sin(phase + idx * 1.3f) * 10f).dp
                    val dy = (cos(phase + idx * 1.7f) * 12f).dp
                    val bColor = bubbleColors[idx % bubbleColors.size]

                    Surface(
                        onClick = { if (!isLocked) onSelectOption(letter) },
                        modifier = Modifier
                            .offset(
                                x = boxW * base.first + dx,
                                y = boxH * base.second + dy
                            )
                            .size(74.dp)
                            .testTag("pop_bubble_$idx"),
                        shape = CircleShape,
                        color = bColor,
                        border = BorderStroke(3.dp, Color.White.copy(alpha = 0.85f)),
                        shadowElevation = 6.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.headlineLarge,
                                color = if (bColor == HoneyAmber) CocoaInk else Color.White
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun GameRoundCompletedCard(
    gameType: GameType,
    starsEarned: Int,
    onPlayAgain: () -> Unit,
    onBackToGames: () -> Unit
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp),
        shape = RoundedCornerShape(32.dp),
        color = Color.White,
        border = BorderStroke(3.dp, HoneyAmber),
        shadowElevation = 8.dp
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_bolobee_celebrate),
                contentDescription = "BoloBee celebrating",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(140.dp)
                    .clip(CircleShape)
                    .background(HoneySoft)
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Awesome! बहुत अच्छा!",
                style = MaterialTheme.typography.headlineLarge.copy(fontFamily = DevanagariFontFamily),
                color = CocoaInk,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "You finished ${gameType.title}!",
                style = MaterialTheme.typography.titleMedium,
                color = CocoaMuted,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(12.dp))
            Surface(
                shape = RoundedCornerShape(50),
                color = HoneySoft
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Star, contentDescription = null, tint = HoneyAmber)
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = "+$starsEarned Stars Earned!",
                        style = MaterialTheme.typography.titleLarge,
                        color = CocoaInk
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = onBackToGames,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("game_done_hub_button"),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text("All Games", color = CocoaInk)
                }
                Button(
                    onClick = onPlayAgain,
                    modifier = Modifier
                        .weight(1f)
                        .height(56.dp)
                        .testTag("game_play_again_button"),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HoneyAmber, contentColor = CocoaInk)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = "Play again")
                    Spacer(Modifier.width(6.dp))
                    Text("Play Again")
                }
            }
        }
    }
}
