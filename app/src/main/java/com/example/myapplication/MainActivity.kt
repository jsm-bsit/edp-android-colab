package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.isSystemInDarkTheme
import com.example.myapplication.ui.theme.MyApplicationTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApplicationTheme {
                BusinessCard()
            }
        }
    }
}

@Composable
fun BusinessCard() {
    val isDark = isSystemInDarkTheme()
    val backgroundColor = if (isDark) Color(0xFF121212) else Color(0xFFFAFAFA)
    val topToneColor = if (isDark) Color(0xFF2C1A1A) else Color(0xFFFFEBEE) // More noticeable red tone
    val accentColor = if (isDark) Color(0xFFEF5350) else Color(0xFFB71C1C) // Stronger red
    val textColor = if (isDark) Color(0xFFE2E2E6) else Color(0xFF333333)
    val subTextColor = if (isDark) Color(0xFFAAAAAA) else Color.Gray

    Box(modifier = Modifier.fillMaxSize()) {
        // Two-toned Background
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.45f)
                    .background(topToneColor)
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(0.55f)
                    .background(backgroundColor)
            )
        }

        // Main Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.myprofile),
                contentDescription = "Profile Photo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape)
                    .border(2.dp, accentColor, CircleShape) // Added red border
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Jose Saturnino Malong",
                style = TextStyle(
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Light,
                    letterSpacing = 1.5.sp,
                    color = textColor
                )
            )

            Text(
                text = "ANDROID STUDENT",
                style = TextStyle(
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp,
                    color = accentColor
                )
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Contact Info
            Column(
                modifier = Modifier.width(220.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                MinimalContactRow(Icons.Default.Call, "+63 918 727 6367", accentColor, subTextColor)
                MinimalContactRow(Icons.Default.Share, "@josemalong", accentColor, subTextColor)
                MinimalContactRow(Icons.Default.Email, "joseM@gmail.com", accentColor, subTextColor)
            }
        }
    }
}

@Composable
fun MinimalContactRow(icon: ImageVector, label: String, tint: Color, textColor: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label,
            fontSize = 14.sp,
            color = textColor,
            fontWeight = FontWeight.Normal
        )
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun BusinessCardPreview() {
    MyApplicationTheme(darkTheme = false) {
        BusinessCard()
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun BusinessCardDarkPreview() {
    MyApplicationTheme(darkTheme = true) {
        BusinessCard()
    }
}
