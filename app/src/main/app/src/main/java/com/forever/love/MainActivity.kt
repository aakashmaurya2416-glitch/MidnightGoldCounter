package com.forever.love

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ForeverApp()
        }
    }
}

@Composable
fun ForeverApp() {
    var page by remember { mutableStateOf("Home") }

    val pink = Color(0xFFF18BAF)
    val cream = Color(0xFFF5DFEA)

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF160F20)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF160F20),
                            Color(0xFF351C38),
                            Color(0xFF160F20)
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "FOREVER ♡",
                    color = pink,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 4.sp
                )

                Spacer(Modifier.height(38.dp))

                when (page) {
                    "Home" -> {
                        Text("♥", color = pink, fontSize = 65.sp)
                        Text(
                            "Two Hearts,",
                            color = cream,
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Light
                        )
                        Text(
                            "One Story.",
                            color = Color.White,
                            fontSize = 34.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(Modifier.height(30.dp))
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = Color(0xFF35243E)
                            ),
                            shape = RoundedCornerShape(24.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                Modifier.padding(25.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("YOUR JOURNEY TOGETHER", color = pink, fontSize = 12.sp)
                                Spacer(Modifier.height(12.dp))
                                Text("Forever starts here", color = Color.White, fontSize = 22.sp)
                                Text("Every moment matters ♡", color = cream, fontSize = 14.sp)
                            }
                        }
                    }

                    "Chat" -> PageContent("Our Chat ♡", "A private space for two.")
                    "Memories" -> PageContent("Our Memories ✧", "Your favourite moments, together.")
                    else -> PageContent("Just Us ∞", "Two people. One beautiful story.")
                }
            }

            NavigationBar(
                containerColor = Color(0xFF211629)
            ) {
                listOf("Home", "Chat", "Memories", "Us").forEach { item ->
                    NavigationBarItem(
                        selected = page == item,
                        onClick = { page = item },
                        icon = {
                            Text(
                                when (item) {
                                    "Home" -> "♡"
                                    "Chat" -> "✉"
                                    "Memories" -> "✧"
                                    else -> "∞"
                                },
                                fontSize = 20.sp
                            )
                        },
                        label = { Text(item) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = pink,
                            selectedTextColor = pink,
                            indicatorColor = Color(0xFF49304E),
                            unselectedTextColor = cream
                        )
                    )
                }
            }
        }
    }
}

@Composable
fun PageContent(title: String, subtitle: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(12.dp))
        Text(subtitle, color = Color(0xFFF5DFEA), fontSize = 15.sp, textAlign = TextAlign.Center)
    }
}
