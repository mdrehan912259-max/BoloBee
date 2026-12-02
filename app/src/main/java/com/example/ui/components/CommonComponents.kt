package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.CocoaInk
import com.example.ui.theme.CocoaMuted
import com.example.ui.theme.HoneyAmber
import com.example.ui.theme.HoneySoft
import com.example.ui.theme.MeadowGreen
import com.example.ui.theme.MeadowSoft
import com.example.ui.theme.SkyBlue
import com.example.ui.theme.SkySoft
import com.example.ui.theme.WarmBorder

@Composable
fun OfflineModeBadge(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.testTag("offline_mode_badge"),
        shape = RoundedCornerShape(50),
        color = MeadowSoft,
        border = BorderStroke(1.5.dp, MeadowGreen.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.CloudOff,
                contentDescription = "Offline Mode Active",
                tint = MeadowGreen,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = "100% Offline",
                style = MaterialTheme.typography.labelMedium,
                color = CocoaInk
            )
        }
    }
}

@Composable
fun StarCounterBadge(stars: Int, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.testTag("star_counter_badge"),
        shape = RoundedCornerShape(50),
        color = HoneySoft,
        border = BorderStroke(1.5.dp, HoneyAmber)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = Icons.Rounded.Star,
                contentDescription = "Stars earned",
                tint = HoneyAmber,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "$stars",
                style = MaterialTheme.typography.titleMedium,
                color = CocoaInk
            )
        }
    }
}

@Composable
fun KidTopBar(
    title: String,
    stars: Int,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        FilledTonalIconButton(
            onClick = onBack,
            modifier = Modifier
                .size(52.dp)
                .testTag("back_button"),
            colors = IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = Color.White,
                contentColor = CocoaInk
            )
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                contentDescription = "Go back",
                modifier = Modifier.size(28.dp)
            )
        }

        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = CocoaInk,
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 12.dp),
            textAlign = TextAlign.Center
        )

        StarCounterBadge(stars = stars)
    }
}

@Composable
fun AudioControlsBar(
    isSpeaking: Boolean,
    isPaused: Boolean,
    onSpeak: () -> Unit,
    onPauseResume: () -> Unit,
    onReplay: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            onClick = onSpeak,
            modifier = Modifier
                .height(54.dp)
                .testTag("speaker_button"),
            shape = RoundedCornerShape(28.dp),
            color = SkyBlue,
            shadowElevation = 3.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = "Listen",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
                Text(
                    text = if (isSpeaking) "Listening..." else "Listen",
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White
                )
            }
        }

        FilledTonalIconButton(
            onClick = onPauseResume,
            modifier = Modifier
                .size(54.dp)
                .testTag("pause_resume_button"),
            colors = IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = SkySoft,
                contentColor = CocoaInk
            )
        ) {
            Icon(
                imageVector = if (isSpeaking && !isPaused) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                contentDescription = if (isSpeaking && !isPaused) "Pause voice" else "Resume voice",
                modifier = Modifier.size(26.dp)
            )
        }

        FilledTonalIconButton(
            onClick = onReplay,
            modifier = Modifier
                .size(54.dp)
                .testTag("replay_button"),
            colors = IconButtonDefaults.filledTonalIconButtonColors(
                containerColor = HoneySoft,
                contentColor = CocoaInk
            )
        ) {
            Icon(
                imageVector = Icons.Rounded.Replay,
                contentDescription = "Replay voice",
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
fun BoloBeeMascotBanner(
    message: String,
    celebrating: Boolean = false,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "bee_bob")
    val bobOffset by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            animation = tween(1100),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob"
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        border = BorderStroke(1.5.dp, WarmBorder),
        shadowElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(
                    id = if (celebrating) R.drawable.img_bolobee_celebrate else R.drawable.img_bolobee_mascot
                ),
                contentDescription = "BoloBee mascot",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(64.dp)
                    .graphicsLayer { translationY = bobOffset }
                    .clip(CircleShape)
                    .background(HoneySoft)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.titleMedium,
                color = CocoaInk,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun GentleHintBanner(
    hintText: String?,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = hintText != null,
        enter = fadeIn() + scaleIn(initialScale = 0.94f),
        exit = fadeOut() + scaleOut(targetScale = 0.94f),
        modifier = modifier
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = HoneySoft,
            border = BorderStroke(1.5.dp, HoneyAmber)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🐝  ${hintText.orEmpty()}",
                    style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.SemiBold),
                    color = CocoaInk,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun RewardBanner(
    message: String?,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = message != null,
        enter = fadeIn() + scaleIn(initialScale = 0.85f),
        exit = fadeOut() + scaleOut(targetScale = 0.85f),
        modifier = modifier
    ) {
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MeadowSoft,
            border = BorderStroke(2.dp, MeadowGreen),
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Star,
                    contentDescription = "Earned Star",
                    tint = HoneyAmber,
                    modifier = Modifier.size(26.dp)
                )
                Text(
                    text = "${message.orEmpty()}  +1 ★",
                    style = MaterialTheme.typography.titleLarge,
                    color = CocoaInk
                )
            }
        }
    }
}
