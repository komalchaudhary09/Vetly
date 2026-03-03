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

class SaleConfirm : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                SaleConfirmBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaleConfirmBody() {
    val salePink = Color(0xFFE91E63)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Sale Confirmation", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle Back */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null)
                    }
                }
            )
        },
        bottomBar = {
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
                        Text(text = "₹ 250.00", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = salePink)
                        Text(text = "Flash Sale Price", color = Color.Gray, fontSize = 12.sp)
                    }
                    Button(
                        onClick = { /* Final Place Order Logic */ },
                        colors = ButtonDefaults.buttonColors(containerColor = salePink),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(50.dp).width(180.dp)
                    ) {
                        Text("PLACE SALE ORDER", fontWeight = FontWeight.Bold)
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
            // User Profile Section
            item {
                Text(
                    text = "Customer Details",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp)
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.profile), // Ensure this exists
                        contentDescription = "User Profile",
                        modifier = Modifier
                            .size(55.dp)
                            .clip(CircleShape)
                            .border(2.dp, salePink, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Benjamin Porter", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(text = "+91 22869 19836", color = Color.Gray)
                    }
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
            }

            // Sale Information Items
            item {
                SaleInfoSection(
                    icon = Icons.Default.LocationOn,
                    title = "Shipping Address",
                    detail = "Home: Akshya Nagar 1st Block 1st Cross, Bangalore-560016"
                )
            }

            item {
                SaleInfoSection(
                    icon = Icons.Default.DateRange,
                    title = "Estimated Delivery",
                    detail = "Today, within 45 minutes"
                )
            }

            // Payment Method
            item {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Row {
                        Icon(Icons.Default.Menu, contentDescription = null, tint = salePink)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Payment Mode", fontWeight = FontWeight.Bold, color = Color.Gray)
                    }
                    Text(text = "Edit", color = salePink, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.padding(start = 36.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("VISA", fontWeight = FontWeight.ExtraBold, color = Color(0xFF0033A0))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("**** 5967", fontWeight = FontWeight.Medium)
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFEEEEEE))
            }

            // Savings Summary
            item {
                Text(text = "Savings Summary", fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
                SaleSummaryRow("Item Total", "₹ 439.00")
                SaleSummaryRow("Sale Discount", "- ₹ 189.00", isSale = true)
                SaleSummaryRow("Delivery Fee", "FREE", isSale = true)
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
fun SaleInfoSection(icon: androidx.compose.ui.graphics.vector.ImageVector, title: String, detail: String) {
    val salePink = Color(0xFFE91E63)
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row {
                Icon(icon, contentDescription = null, tint = salePink)
                Spacer(modifier = Modifier.width(12.dp))
                Text(text = title, fontWeight = FontWeight.Bold, color = Color.Gray)
            }
            Text(text = "Change", color = salePink, fontWeight = FontWeight.Bold)
        }
        Text(
            text = detail,
            color = Color.Black,
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 36.dp, top = 4.dp, bottom = 16.dp)
        )
        HorizontalDivider(color = Color(0xFFEEEEEE))
        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun SaleSummaryRow(label: String, amount: String, isSale: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = if (isSale) Color(0xFF4CAF50) else Color.DarkGray)
        Text(
            text = amount,
            fontWeight = FontWeight.Bold,
            color = if (isSale) Color(0xFF4CAF50) else Color.Black
        )
    }
}