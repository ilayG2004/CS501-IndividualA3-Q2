package com.example.profileheader

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.profileheader.ui.theme.ProfileHeaderTheme
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.zIndex

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ProfileHeaderTheme {
                ProfileScreen()
            }
        }
    }
}

@Composable
fun ProfileScreen(modifier: Modifier = Modifier) {
    // Box serves as container and background
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

        ProfileHeader()

        Spacer(Modifier.height(80.dp))

    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileHeader() {

    val bannerHeight = 180.dp
    val avatarSize = 110.dp
    // Boxes draw children in the order they appear. Stuff drawn later usually goes above the other
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
    ) {



        // Top banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(bannerHeight)
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF3F51B5), Color(0xFF1A237E))
                    )
                )
        )

        // Top App Bar layered above banner
        TopAppBar(
            title = { Text("John's Profile") },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Color.Transparent
            )
        )

        // Foreground Avatar (overlapping banner)
        Box(
            modifier = Modifier
                .size(avatarSize)
                .align(Alignment.TopStart)
                .offset(y = (bannerHeight - avatarSize / 2), x=10.dp)
                .zIndex(2f)   // keep above card
                .clip(CircleShape)
                .background(Color.LightGray)
                .border(3.dp, Color.White, CircleShape)
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = null,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        // Card overlapping banner
        Card(
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            modifier = Modifier
                .fillMaxWidth(0.7f)
                .padding(horizontal = 16.dp)
                .align(Alignment.TopCenter)
                .offset(y = bannerHeight - avatarSize / 2, x=55.dp)

        ) {

            Column(
                modifier = Modifier.padding(top = 16.dp, bottom = 16.dp, start=10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text("John Jetpack", style = MaterialTheme.typography.titleLarge)
                Text("Android Developer")

                Spacer(Modifier.height(8.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                    AssistChip(
                        onClick = {},
                        label = { Text("Open to work", fontSize = 11.sp) }
                    )

                    AssistChip(
                        onClick = {},
                        label = { Text("jee@gmail.com", fontSize = 11.sp) }
                    )
                }

                Spacer(Modifier.height(16.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {

                    Button(onClick = {}) {
                        Text("Follow")
                    }

                    FilledTonalButton(onClick = {}) {
                        Text("Message")
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun PreviewProfileScreen(){
    ProfileScreen()
}