
package com.example.fbxtoolspro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFF5795FF),
                    background = Color(0xFF10172A),
                    surface = Color(0xFF1B2740)
                )
            ) {
                FBXApp()
            }
        }
    }
}

@Composable
fun FBXApp() {
    var tab by remember { mutableStateOf("Home") }
    var selected by remember { mutableStateOf("") }

    val tools = listOf(
        "Profile Manager",
        "Post Planner",
        "Engagement Tracker",
        "Account Security",
        "Recovery Guide",
        "2FA Guide"
    )

    Scaffold(
        containerColor = Color(0xFF10172A),
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF1B2740)
            ) {
                listOf(
                    "Home" to Icons.Default.Home,
                    "Tools" to Icons.Default.Build,
                    "Activity" to Icons.Default.History,
                    "Profile" to Icons.Default.Person
                ).forEach { (name, icon) ->
                    NavigationBarItem(
                        selected = tab == name,
                        onClick = {
                            tab = name
                            selected = ""
                        },
                        icon = { Icon(icon, null) },
                        label = { Text(name) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.Bolt,
                    null,
                    tint = Color(0xFF42D6B2),
                    modifier = Modifier.size(35.dp)
                )
                Spacer(Modifier.width(10.dp))
                Column {
                    Text(
                        "FB X TOOLS PRO",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "PERSONAL WORKSPACE",
                        color = Color(0xFF42D6B2),
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(Modifier.height(25.dp))

            if (selected.isNotEmpty()) {
                TextButton(onClick = { selected = "" }) {
                    Icon(Icons.Default.ArrowBack, null)
                    Text(" Back")
                }
                Text(
                    selected,
                    color = Color.White,
                    fontSize = 23.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    "Your personal planning and security workspace.",
                    color = Color.LightGray
                )
                Spacer(Modifier.height(15.dp))
                Text(
                    "This tool provides guidance and tracking. " +
                    "It does not automate Facebook accounts.",
                    color = Color.LightGray
                )
            } else {
                Text(
                    when (tab) {
                        "Home" -> "Welcome Back!"
                        "Tools" -> "All Tools"
                        "Activity" -> "Activity History"
                        else -> "My Profile"
                    },
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    "Manage your social workspace.",
                    color = Color(0xFFB7C4DA)
                )

                Spacer(Modifier.height(20.dp))

                if (tab == "Home" || tab == "Tools") {
                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(tools) { tool ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(125.dp)
                                    .clickable { selected = tool },
                                colors = CardDefaults.cardColors(
                                    containerColor = Color(0xFF1B2740)
                                ),
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Column(
                                    Modifier.padding(14.dp),
                                    verticalArrangement =
                                        Arrangement.SpaceBetween
                                ) {
                                    Icon(
                                        Icons.Default.Security,
                                        null,
                                        tint = Color(0xFF42D6B2),
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Text(
                                        tool,
                                        color = Color.White,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Text(
                        if (tab == "Activity")
                            "No activity recorded yet."
                        else
                            "Personal Guest Workspace",
                        color = Color.White
                    )
                }
            }
        }
    }
}
