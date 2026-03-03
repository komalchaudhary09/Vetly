package com.example.veterinary

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.VeterinaryTheme
import kotlin.random.Random

class Sale : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                SaleBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SaleBody() {
    Scaffold(
        containerColor = Color(0xFFF2F2F2),
        bottomBar = { SaleBottomNavBar() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Flash Sale",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(16.dp))

            /* ---------- PROMO BANNER ---------- */
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFFE91E63)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        "MEGA DISCOUNTS",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 22.sp
                    )
                    Text(
                        "Up to 50% OFF",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            /* ---------- PRODUCT GRID ---------- */
            val products = listOf(
                Product("Dog Anti Itch Powder", "399", R.drawable.sampoo),
                Product("Strong Cleaning Toy", "640", R.drawable.toy),
                Product("Pet Dog Pee Pad", "50", R.drawable.mat),
                Product("Drool Skin Tablet", "600", R.drawable.skin)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(products) { product ->
                    SaleProductCard(product)
                }
            }
        }
    }
}

@Composable
fun SaleProductCard(product: Product) {
    val discountPercent = remember { Random.nextInt(10, 46) }

    val originalPrice = try {
        product.price.filter { it.isDigit() }.toInt()
    } catch (_: Exception) { 0 }

    val discountedPrice = originalPrice - (originalPrice * discountPercent / 100)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                Image(
                    painter = painterResource(id = product.image),
                    contentDescription = null,
                    modifier = Modifier
                        .height(100.dp)
                        .fillMaxWidth()
                )

                Surface(
                    color = Color.Red,
                    shape = RoundedCornerShape(4.dp),
                    modifier = Modifier.padding(4.dp)
                ) {
                    Text(
                        text = "$discountPercent% OFF",
                        color = Color.White,
                        fontSize = 10.sp,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = product.name,
                fontSize = 12.sp,
                maxLines = 1,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "Rs. $discountedPrice",
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4CAF50),
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text(
                    text = "Rs. $originalPrice",
                    color = Color.Gray,
                    fontSize = 11.sp,
                    textDecoration = TextDecoration.LineThrough
                )
            }
        }
    }
}

@Composable
fun SaleBottomNavBar() {
    val context = LocalContext.current
    Surface(
        color = Color.White,
        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
        shadowElevation = 15.dp
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.home),
                contentDescription = "Home",
                modifier = Modifier
                    .size(28.dp)
                    .clickable {
                        val intent = Intent(context, Home::class.java)
                        context.startActivity(intent)
                    },
                tint = Color.Gray
            )

            Icon(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Pets",
                modifier = Modifier
                    .size(28.dp)
                    .clickable { },
                tint = Color.Gray
            )

            Icon(
                painter = painterResource(id = R.drawable.heart),
                contentDescription = "Favorites",
                modifier = Modifier
                    .size(28.dp)
                    .clickable { },
                tint = Color.Gray
            )

            Icon(
                painter = painterResource(id = R.drawable.profile),
                contentDescription = "Profile",
                modifier = Modifier
                    .size(28.dp)
                    .clickable { },
                tint = Color.Gray
            )
        }
    }
}