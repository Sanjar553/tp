package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Scaffold(
          modifier = Modifier.fillMaxSize(),
          contentWindowInsets = WindowInsets.safeDrawing
        ) { innerPadding ->
          HelloWorldScreen(
            modifier = Modifier.padding(innerPadding)
          )
        }
      }
    }
  }
}

@Composable
fun HelloWorldScreen(modifier: Modifier = Modifier) {
  var name by remember { mutableStateOf("") }
  val focusManager = LocalFocusManager.current

  // Ambient background color scheme (twilight slate theme)
  val backgroundGradient = Brush.verticalGradient(
    colors = listOf(
      Color(0xFF0F172A), // Deep indigo
      Color(0xFF1E293B), // Dark slate
      Color(0xFF0F172A)  // Smooth dark blue
    )
  )

  // Pulsing animation for the decorative heart icon
  val infiniteTransition = rememberInfiniteTransition(label = "PulseTransition")
  val pulseScale by infiniteTransition.animateFloat(
    initialValue = 1.0f,
    targetValue = 1.15f,
    animationSpec = infiniteRepeatable(
      animation = tween(1200, easing = { x -> x }),
      repeatMode = RepeatMode.Reverse
    ),
    label = "PulseScale"
  )

  var visible by remember { mutableStateOf(false) }
  LaunchedEffect(Unit) {
    visible = true
  }

  Box(
    modifier = modifier
      .fillMaxSize()
      .background(backgroundGradient),
    contentAlignment = Alignment.Center
  ) {
    AnimatedVisibility(
      visible = visible,
      enter = fadeIn(animationSpec = tween(1000)) + scaleIn(animationSpec = tween(1000)),
      exit = fadeOut(animationSpec = tween(500)) + scaleOut(animationSpec = tween(500))
    ) {
      Column(
        modifier = Modifier
          .fillMaxWidth()
          .padding(24.dp)
          .widthIn(max = 500.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
      ) {
        // Soft gradient backdrop card
        Card(
          modifier = Modifier
            .fillMaxWidth()
            .testTag("hello_card")
            .clip(RoundedCornerShape(32.dp)),
          colors = CardDefaults.cardColors(
            containerColor = Color(0x33FFFFFF) // Glossy semi-transparent slate
          ),
          elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
          Column(
            modifier = Modifier
              .fillMaxWidth()
              .padding(horizontal = 24.dp, vertical = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally
          ) {
            // Heart icon with infinite pulsing animation
            Icon(
              imageVector = Icons.Default.Favorite,
              contentDescription = "Pulsing heart",
              tint = Color(0xFFEF4444), // Crimson/Coral Rose
              modifier = Modifier
                .size(64.dp)
                .scale(pulseScale)
                .testTag("pulse_heart")
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Greeting text in elegant Uzbek/English
            Text(
              text = if (name.trim().isEmpty()) "Salom, Dunyo!" else "Salom, ${name.trim()}!",
              fontSize = 32.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
              textAlign = TextAlign.Center,
              lineHeight = 40.sp,
              fontFamily = FontFamily.SansSerif,
              modifier = Modifier.testTag("greeting_text")
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
              text = "Jetpack Compose ilovasiga xush kelibsiz",
              fontSize = 16.sp,
              fontWeight = FontWeight.Normal,
              color = Color(0xFF94A3B8), // Muted slate gray
              textAlign = TextAlign.Center,
              modifier = Modifier.testTag("sub_greeting_text")
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Elegant rounded input field to personalize the greeting
            OutlinedTextField(
              value = name,
              onValueChange = { name = it },
              label = { Text("Ismingizni kiriting", color = Color(0xFF94A3B8)) },
              placeholder = { Text("Masalan: Sanjar", color = Color(0xFF64748B)) },
              leadingIcon = {
                Icon(
                  imageVector = Icons.Default.Person,
                  contentDescription = "User icon",
                  tint = Color(0xFF38BDF8) // Soft sky blue accent
                )
              },
              singleLine = true,
              keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Done
              ),
              keyboardActions = KeyboardActions(
                onDone = { focusManager.clearFocus() }
              ),
              colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color(0xFF38BDF8),
                unfocusedBorderColor = Color(0xFF475569),
                cursorColor = Color(0xFF38BDF8)
              ),
              shape = RoundedCornerShape(16.dp),
              modifier = Modifier
                .fillMaxWidth()
                .testTag("name_input_field")
            )
          }
        }
      }
    }
  }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
  MyApplicationTheme {
    HelloWorldScreen()
  }
}
