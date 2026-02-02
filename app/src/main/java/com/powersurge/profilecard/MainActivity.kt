package com.powersurge.profilecard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.powersurge.profilecard.ui.theme.ProfileCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileCardTheme {
                ProfileLayout(
                    "Dominic Anderson",
                    "I am a student studying programming. I have learned about C#, CSS, HTML, Java, JavaScript, SQL, and now I am learning Kotlin!"
                )
            }
        }
    }
}

// Display and format the profile picture and text
@Composable
fun ProfileLayout(name: String, bio: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
            .background(color = Color.Gray)
    ) {
        ProfilePicture()
        ProfileText(name = name, bio = bio)
    }
}

// Make the profile text, set font size, line height, and alignment
@Composable
fun ProfileText(name: String, bio: String, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = name,
            fontSize = 72.sp,
            lineHeight = 80.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = bio,
            fontSize = 32.sp,
            lineHeight = 36.sp,
            textAlign = TextAlign.Center
        )
    }
}

// Make the profile picture
@Composable
fun ProfilePicture(modifier: Modifier = Modifier) {
    // Get the picture from drawable resources
    val image = painterResource(R.drawable.dominic_anderson_portrait)
    Box(
        // Align the picture to center
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = image,
            contentDescription = "Image of Dominic Anderson",
            // Make the picture rounded
            modifier = Modifier
                .clip(CircleShape)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ProfileCardTheme {
        ProfileLayout(
            "Dominic Anderson",
            "I am a student studying programming. I have learned about C#, CSS, HTML, Java, JavaScript, SQL, and now I am learning Kotlin!"
        )
    }
}