package com.example.veterinary

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.VeterinaryTheme

class Confirm : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                ConfirmBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConfirmBody() {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Complete Order", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle Back */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        bottomBar = {
            // Bottom Order Bar
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shadowElevation = 8.dp,
                color = Color.White
            ) {
                Row(
                    modifier = Modifier
                        .padding(16.dp)
                        .navigationBarsPadding(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(text = "₹ 50.00", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text(text = "Your order (2 items)", color = Color.Gray, fontSize = 14.sp)
                    }
                    Button(
                        onClick = { /* Handle Place Order */ },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.height(50.dp).width(160.dp)
                    ) {
                        Text("PLACE ORDER", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            // Delivering Section
            item {
                Text(
                    text = "Delivering to",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.profile), // Replace with your profile icon
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Benjamin Porter", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(text = "+91 22869 19836", color = Color.Gray)
                    }
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
            }

            // Delivery Address
            item {
                AddressSection(
                    icon = Icons.Default.LocationOn,
                    title = "Delivery Address",
                    type = "Home",
                    detail = "Akshya Nagar 1st Block 1st Cross,\nRammurthy Nagar, Bangalore-560016"
                )
            }

            // Delivery Time
            item {
                AddressSection(
                    icon = Icons.Default.DateRange,
                    title = "Delivery Time",
                    type = "",
                    detail = "25th October, 2019 12:45 pm"
                )
            }

            // Payment Method
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row {
                        Icon(Icons.Default.Menu, contentDescription = null, tint = Color(0xFFE91E63))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Payment Method", fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                    Text(text = "Change", color = Color(0xFFE91E63), fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                // Card Details
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 36.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .border(1.dp, Color(0xFFEEEEEE), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text("VISA", color = Color(0xFF0033A0), fontWeight = FontWeight.ExtraBold, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("**** **** **** 5967", fontWeight = FontWeight.Bold)
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
            }

            // Summary
            item {
                SummaryRow("Item Total", "₹ 60.00")
                SummaryRow("Delivery Charge", "FREE")
                SummaryRow("Promo - (FOOD10)", "- ₹ 10.00", isPromo = true)
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun AddressSection(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, type: String, detail: String) {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row {
                Icon(icon, contentDescription = null, tint = Color(0xFFE91E63))
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Text(text = "Change", color = Color(0xFFE91E63), fontWeight = FontWeight.Bold)
        }
        Column(modifier = Modifier.padding(start = 36.dp, top = 4.dp)) {
            if (type.isNotEmpty()) {
                Text(text = type, fontWeight = FontWeight.Bold)
            }
            Text(text = detail, color = Color.Gray, fontSize = 14.sp)
        }
        HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
    }
}

@Composable
fun SummaryRow(label: String, amount: String, isPromo: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, fontWeight = FontWeight.Medium, color = if (isPromo) Color(0xFF4CAF50) else Color.DarkGray)
        Text(text = amount, fontWeight = FontWeight.Medium, color = if (isPromo) Color(0xFF4CAF50) else Color.Black)
    }
}