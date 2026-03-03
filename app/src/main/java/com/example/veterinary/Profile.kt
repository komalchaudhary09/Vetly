package com.example.veterinary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.VeterinaryTheme

class Profile : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                ProfileScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle Back */ }) {
                        // DOWNLOADED: Back Icon
                        Icon(painter = painterResource(id = R.drawable.back), contentDescription = "Back", tint = Color.White)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)) {

            // Decorative background curve
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(bottomStart = 100.dp, bottomEnd = 100.dp))
                    .background(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFE91E63), Color(0xFFC2185B))
                        )
                    )
            )

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                item {
                    Spacer(modifier = Modifier.height(20.dp))
                    Box(contentAlignment = Alignment.BottomEnd) {
                        Image(
                            painter = painterResource(id = R.drawable.profile),
                            contentDescription = "Profile Picture",
                            modifier = Modifier
                                .size(120.dp)
                                .clip(CircleShape)
                                .background(Color.White),
                            contentScale = ContentScale.Crop
                        )

                        // Camera Edit Button
                        Surface(
                            modifier = Modifier.size(35.dp),
                            shape = CircleShape,
                            color = Color.White,
                            shadowElevation = 4.dp
                        ) {
                            // DOWNLOADED: Camera Icon
                            Icon(
                                painter = painterResource(id = R.drawable.cam),
                                contentDescription = null,
                                modifier = Modifier.padding(8.dp),
                                tint = Color.Gray
                            )
                        }
                    }
                    Text(
                        text = "Roan Atkinson",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 16.dp)
                    )
                    Text(
                        text = "Entrepreneur",
                        color = Color.Gray,
                        fontSize = 16.sp
                    )
                }

                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = "My Orders", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                            Spacer(modifier = Modifier.height(16.dp))

                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                // DOWNLOADED: Various Order Icons
                                OrderActionItem(R.drawable.walet, "Pending Payment", Color(0xFF03A9F4))
                                OrderActionItem(R.drawable.deliivery, "Delivered", Color(0xFFFFC107))
                                OrderActionItem(R.drawable.process, "Processing", Color(0xFFE91E63))
                            }
                            Spacer(modifier = Modifier.height(20.dp))
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                OrderActionItem(R.drawable.cncel, "Cancelled", Color(0xFF4CAF50))
                                OrderActionItem(R.drawable.heart, "Wishlist", Color(0xFFFF5252))
                                OrderActionItem(R.drawable.care, "Customer Care", Color(0xFF7C4DFF))
                            }
                        }
                    }
                }

                item {
                    // DOWNLOADED: Profile List Icons
                    ProfileListItem(R.drawable.profile, "Edit Profile")
                    ProfileListItem(R.drawable.location, "Shipping Address")
                }

                item {
                    Spacer(modifier = Modifier.height(30.dp))
                    Row(
                        modifier = Modifier.clickable { /* Logout */ },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // DOWNLOADED: Logout Icon
                        Icon(painter = painterResource(id = R.drawable.out), contentDescription = null, tint = Color.Gray)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Logout", color = Color.Gray, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(50.dp))
                }
            }
        }
    }
}

@Composable
fun OrderActionItem(iconId: Int, label: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        Icon(painter = painterResource(id = iconId), contentDescription = null, tint = color, modifier = Modifier.size(30.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = label, fontSize = 11.sp, textAlign = TextAlign.Center)
    }
}

@Composable
fun ProfileListItem(iconId: Int, label: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = painterResource(id = iconId), contentDescription = null, tint = Color.Gray, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = label, modifier = Modifier.weight(1f), fontWeight = FontWeight.Medium)
        // DOWNLOADED: Arrow Icon
        Icon(painter = painterResource(id = R.drawable.right), contentDescription = null, tint = Color.LightGray, modifier = Modifier.size(16.dp))
    }
}