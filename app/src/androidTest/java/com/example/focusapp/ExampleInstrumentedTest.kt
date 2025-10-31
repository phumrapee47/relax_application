package com.example.focusapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                FocusRelaxApp()
            }
        }
    }
}

@Composable
fun FocusRelaxApp() {
    var currentMode by remember { mutableStateOf(Mode.FOCUS) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF2C2C2C))
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            // Focus Mode
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                ModeScreen(
                    mode = Mode.FOCUS,
                    onModeChange = { currentMode = it }
                )
            }

            // Relax Mode
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
            ) {
                ModeScreen(
                    mode = Mode.RELAX,
                    onModeChange = { currentMode = it }
                )
            }
        }
    }
}

enum class Mode {
    FOCUS, RELAX
}

@Composable
fun ModeScreen(mode: Mode, onModeChange: (Mode) -> Unit) {
    val backgroundColor = if (mode == Mode.FOCUS) Color(0xFFFFF9F0) else Color(0xFFD4E4F7)
    val titleColor = if (mode == Mode.FOCUS) Color(0xFF6B8E23) else Color(0xFF5B7FDB)
    val cardColor = if (mode == Mode.FOCUS) Color(0xFFE6B8A8) else Color(0xFF8D9FD9)
    val sliderTrackColor = if (mode == Mode.FOCUS) Color(0xFFD89B7D) else Color(0xFF6B7FD8)

    var duration by remember { mutableStateOf(50) }
    var volume by remember { mutableStateOf(0.7f) }
    var ambience by remember { mutableStateOf(0.5f) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Toggle icon
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Switch",
                    modifier = Modifier.size(32.dp),
                    tint = Color.Gray
                )

                // Title
                Text(
                    text = if (mode == Mode.FOCUS) "Focus Mode 🔥" else "Relax Mode 💤",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = titleColor
                )

                // Profile icon
                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = CircleShape,
                    color = Color.Black
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = Color.White,
                        modifier = Modifier.padding(8.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Timer Card
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(0.8f),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = cardColor)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Candle illustration
                    CandleIllustration()

                    // Duration controls
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = { if (duration > 5) duration -= 5 },
                            modifier = Modifier.size(56.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(56.dp),
                                shape = CircleShape,
                                color = Color.Black.copy(alpha = 0.6f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "−",
                                        fontSize = 32.sp,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Text(
                            text = "$duration Min",
                            fontSize = 36.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 24.dp)
                        )

                        IconButton(
                            onClick = { if (duration < 120) duration += 5 },
                            modifier = Modifier.size(56.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(56.dp),
                                shape = CircleShape,
                                color = Color.Black.copy(alpha = 0.6f)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = "+",
                                        fontSize = 32.sp,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Start button
                    Button(
                        onClick = { /* Start timer */ },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp),
                        shape = RoundedCornerShape(28.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF5C7557)
                        )
                    ) {
                        Text(
                            text = "Start",
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Volume slider
            SliderCard(
                value = volume,
                onValueChange = { volume = it },
                icon = "🔊",
                trackColor = sliderTrackColor,
                backgroundColor = cardColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Ambience slider
            SliderCard(
                value = ambience,
                onValueChange = { ambience = it },
                icon = "📊",
                trackColor = sliderTrackColor,
                backgroundColor = cardColor
            )
        }
    }
}

@Composable
fun CandleIllustration() {
    val infiniteTransition = rememberInfiniteTransition(label = "flame")
    val flameScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "flameScale"
    )

    Box(
        modifier = Modifier.size(180.dp),
        contentAlignment = Alignment.Center
    ) {
        // Candle body
        Box(
            modifier = Modifier
                .width(60.dp)
                .height(120.dp)
                .offset(y = 20.dp)
                .clip(RoundedCornerShape(bottomStart = 8.dp, bottomEnd = 8.dp))
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFDD965),
                            Color(0xFFFFC947)
                        )
                    )
                )
        )

        // Wick
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(20.dp)
                .offset(y = (-50).dp)
                .background(Color(0xFF5D4E37))
        )

        // Flame
        Box(
            modifier = Modifier
                .size(40.dp * flameScale)
                .offset(y = (-75).dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 50.dp,
                        topEnd = 50.dp,
                        bottomStart = 20.dp,
                        bottomEnd = 20.dp
                    )
                )
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color(0xFFFF6B4A),
                            Color(0xFFFDD965)
                        )
                    )
                )
        )

        // Inner flame
        Box(
            modifier = Modifier
                .size(20.dp * flameScale)
                .offset(y = (-72).dp)
                .clip(
                    RoundedCornerShape(
                        topStart = 25.dp,
                        topEnd = 25.dp,
                        bottomStart = 10.dp,
                        bottomEnd = 10.dp
                    )
                )
                .background(Color(0xFFFFF4A3))
        )
    }
}

@Composable
fun SliderCard(
    value: Float,
    onValueChange: (Float) -> Unit,
    icon: String,
    trackColor: Color,
    backgroundColor: Color
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(72.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = icon,
                fontSize = 28.sp,
                modifier = Modifier.padding(end = 12.dp)
            )

            Slider(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.weight(1f),
                colors = SliderDefaults.colors(
                    thumbColor = Color.White,
                    activeTrackColor = trackColor,
                    inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                )
            )
        }
    }
}