package com.example.gmailui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

data class Mail(
    val sender: String,
    val title: String,
    val content: String,
    val time: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val mailList = listOf(
            Mail("Edurila.com", "$19 Only (First 10 spots)", "Are you looking to learn web design?", "12:34 PM"),
            Mail("Chris Abad", "Help make Campaign Monitor better", "Let us know your thoughts!", "11:22 AM"),
            Mail("Tuto.com", "8h de formation gratuite", "Photoshop, SEO, Blender, CSS...", "11:04 AM"),
            Mail("Support", "Société OVH : suivi", "Details of your service...", "10:26 AM"),
            Mail("Matt from Ionic", "The New Ionic Creator Is Here!", "Announcing the new Creator", "09:50 AM")
        )

        setContent {
            GmailApp(mailList)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GmailApp(list: List<Mail>) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inbox", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Menu, contentDescription = null, tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Filled.Search, contentDescription = null, tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color(0xFFD32F2F))
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {},
                containerColor = Color(0xFFD32F2F)
            ) {
                Icon(Icons.Filled.Edit, contentDescription = "Compose", tint = Color.White)
            }
        }
    ) { padding ->

        Column(Modifier.padding(padding)) {

            // Banner xám
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFE0E0E0))
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.Gray)
                Spacer(Modifier.width(10.dp))
                Text("Touch a sender image to select that conversation.")
            }

            // Danh sách email
            LazyColumn {
                items(list) { mail ->
                    MailItem(mail)
                    Divider()
                }
            }
        }
    }
}

@Composable
fun MailItem(mail: Mail) {
    val avatarColor = remember {
        Color(Random.nextInt(120, 200), Random.nextInt(120, 200), Random.nextInt(120, 200))
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp)
            .clickable { },
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Row {
            // Avatar tròn
            Box(
                modifier = Modifier
                    .size(45.dp)
                    .background(avatarColor, shape = CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    mail.sender.first().toString(),
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(12.dp))

            // Nội dung mail
            Column {
                Text(mail.sender, fontWeight = FontWeight.Bold)
                Text(mail.title, maxLines = 1)
                Text(mail.content, maxLines = 1, color = Color.Gray)
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(mail.time, fontSize = 12.sp, color = Color.Gray)
            Icon(Icons.Filled.Star, contentDescription = null, tint = Color.Gray)
        }
    }
}
