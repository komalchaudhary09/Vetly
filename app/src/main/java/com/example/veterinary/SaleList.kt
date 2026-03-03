package com.example.veterinary

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.VeterinaryTheme

class SaleList : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                SaleListBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaleListBody() {
    val context = LocalContext.current
    var notes by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            // FIXED: Ensure this is inside the topBar lambda
            TopAppBar(
                title = { Text("Flash Sale Checkout", fontSize = 20.sp, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { (context as? Activity)?.finish() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        bottomBar = {
            // FIXED: Ensure UI components are directly inside the bottomBar lambda
            Surface(shadowElevation = 8.dp) {
                Button(
                    onClick = {
                        context.startActivity(Intent(context, Confirm::class.java))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE91E63)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("PLACE SALE ORDER", fontWeight = FontWeight.Bold, color = Color.White)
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
            item { Spacer(modifier = Modifier.height(10.dp)) }

            // SALE ITEMS
            item {
                SaleOrderItem(
                    name = "Dog Anti Itch Powder",
                    category = "Premium Care",
                    originalPrice = 399,
                    salePrice = 250,
                    qty = 1,
                    image = R.drawable.sampoo
                )
            }
            item {
                SaleOrderItem(
                    name = "Idli - South Indian",
                    category = "Food",
                    originalPrice = 40,
                    salePrice = 20,
                    qty = 2,
                    image = R.drawable.sampoo // Replace with idli image if available
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            // Special Request
            item {
                Text("Special Instructions", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    placeholder = { Text("Add instructions for delivery...", color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF8F9FA),
                        unfocusedContainerColor = Color(0xFFF8F9FA)
                    )
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }
            item { HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE)) }
            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Flash Sale Promo
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF4CAF50))
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("SALE50", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFFE91E63))
                        Text("Extra 50% Sale Discount applied!", color = Color.Gray, fontSize = 12.sp)
                    }
                    Text("- ₹ 150.00", color = Color(0xFF4CAF50), fontWeight = FontWeight.Bold)
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
            item { HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE)) }
            item { Spacer(modifier = Modifier.height(16.dp)) }

            // Pricing Summary
            item {
                PriceRow("Bag Total", "₹ 439.00")
                PriceRow("Sale Savings", "- ₹ 189.00", isDiscount = true)
                PriceRow("Delivery Charge", "FREE", isDiscount = true)
                Spacer(modifier = Modifier.height(16.dp))
                HorizontalDivider(thickness = 1.dp, color = Color(0xFFEEEEEE))
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Total Amount", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold)
                    Text("₹ 250.00", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = Color(0xFFE91E63))
                }
            }
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun SaleOrderItem(name: String, category: String, originalPrice: Int, salePrice: Int, qty: Int, image: Int) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box {
            Image(
                painter = painterResource(id = image),
                contentDescription = null,
                modifier = Modifier.size(80.dp).clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
            Surface(
                color = Color.Red,
                shape = RoundedCornerShape(bottomEnd = 8.dp),
                modifier = Modifier.align(Alignment.TopStart)
            ) {
                Text("SALE", color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(4.dp))
            }
        }

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(category, color = Color.Gray, fontSize = 12.sp)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text("₹ $salePrice", fontWeight = FontWeight.Bold, color = Color(0xFFE91E63), fontSize = 16.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text("₹ $originalPrice", color = Color.Gray, fontSize = 12.sp, textDecoration = TextDecoration.LineThrough)
            }
        }

        Surface(
            shape = RoundedCornerShape(8.dp),
            color = Color(0xFFF2F2F2),
            modifier = Modifier.padding(start = 8.dp)
        ) {
            Text("x$qty", modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp), fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PriceRow(label: String, value: String, isDiscount: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontWeight = FontWeight.Medium, color = Color.DarkGray)
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            color = if (isDiscount) Color(0xFF4CAF50) else Color.Black
        )
    }
}