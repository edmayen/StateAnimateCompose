package com.example.stateanimate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.stateanimate.ui.theme.StateAnimateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StateAnimateTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AdvancedAnimatedBox(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
private fun AnimatedBoxDemo(modifier: Modifier) {
    var expanded by remember { mutableStateOf(false) }
    val size by animateDpAsState(
        targetValue = if (expanded) 200.dp else 100.dp,
        animationSpec = tween(
            durationMillis = 600,
            easing = LinearOutSlowInEasing
        ),
        label = "BoxSizeAnimation"
    )
    val color by animateColorAsState(
        targetValue = if (expanded) Color(0xFF7E57C2) else Color(0xFF26A69A),
        animationSpec = tween(
            durationMillis = 600
        ),
        label = "BoxColorAnimation"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable { expanded = !expanded },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(size)
                .clip(RoundedCornerShape(20.dp))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (expanded) "Tap to Shrink" else "Tap to expand",
                color = Color.White,
                style = MaterialTheme.typography.titleMedium,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
private fun AdvancedAnimatedBox(modifier: Modifier) {
    var toggled by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if(toggled) 360f else 0f,
        animationSpec = tween(800),
        label = "Rotation"
    )

    val alphaAni by animateFloatAsState(
        targetValue = if (toggled) 1f else 0.5f,
        animationSpec = tween(600),
        label = "Alpha"
    )

    val txtSize by animateIntAsState(
        targetValue = if (toggled) 28 else 18,
        animationSpec = tween(500),
        label = "TextSize"
    )

    val cornerRadius by animateDpAsState(
        targetValue = if (toggled) 64.dp else 8.dp,
        animationSpec = tween(700),
        label = "CornerRadius"
    )

    val color by animateColorAsState(
        targetValue = if (toggled) Color(0xFF42A5F5) else Color(0xFFFF7043),
        animationSpec = tween(700),
        label = "Color"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .clickable {
                toggled = !toggled
            },
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .size(200.dp)
                .graphicsLayer {
                    rotationZ = rotation
                    alpha = alphaAni
                }
                .clip(RoundedCornerShape(cornerRadius))
                .background(color),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = if (toggled) "Animated!" else "Tap me",
                color = Color.White,
                fontSize = txtSize.sp,
                textAlign = TextAlign.Center
            )
        }
    }
}