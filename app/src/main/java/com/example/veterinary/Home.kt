package com.example.veterinary

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.VeterinaryTheme

// SHARED MODEL
data class Product(
    val name: String,
    val price: String,
    val image: Int
)

class Home : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VeterinaryTheme {
                HomeBody()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeBody() {
    val context = LocalContext.current

    Scaffold(
        containerColor = Color(0xFFF2F2F2),
        bottomBar = { HomeBottomNavBar() }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = "Komal", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Row {
                    Icon(painterResource(id = R.drawable.noti), null, Modifier.padding(end = 16.dp))
                    Icon(painterResource(id = R.drawable.profile), null)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Sale Banner linking to Sale.kt
            Image(
                painter = painterResource(id = R.drawable.sale),
                contentDescription = "Sale Banner",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .clickable {
                        context.startActivity(Intent(context, Sale::class.java))
                    }
            )

            Spacer(modifier = Modifier.height(25.dp))

            val products = listOf(
                Product("Dog Anti Itch Powder", "Rs. 399", R.drawable.sampoo),
                Product("Strong Cleaning Toy", "Rs. 640", R.drawable.toy),
                Product("Pet Dog Pee Pad", "Rs. 50", R.drawable.mat),
                Product("Drool Skin Tablet", "Rs. 600", R.drawable.skin)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(products) { product ->
                    ProductCard(
                        product = product,
                        onClick = {
                            // CHECK: If this is the first product, go to One.kt
                            if (product.name == "Dog Anti Itch Powder") {
                                val intent = Intent(context, One::class.java)
                                context.startActivity(intent)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }, // Added clickable modifier to the card
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Image(painterResource(product.image), null, Modifier.height(100.dp).fillMaxWidth())
            Spacer(Modifier.height(8.dp))
            Text(product.name, fontSize = 12.sp, maxLines = 1)
            Text(product.price, fontWeight = FontWeight.Bold, color = Color(0xFF4CAF50))
        }
    }
}

@Composable
fun HomeBottomNavBar() {
    Surface(
        color = Color.White,
        modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars),
        shadowElevation = 8.dp
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().height(70.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(painterResource(R.drawable.home), null, Modifier.size(28.dp), tint = Color(0xFF81AE9C))
            Icon(painterResource(R.drawable.profile), null, Modifier.size(28.dp), tint = Color.Gray)
            Icon(painterResource(R.drawable.heart), null, Modifier.size(28.dp), tint = Color.Gray)
            Icon(painterResource(R.drawable.profile), null, Modifier.size(28.dp), tint = Color.Gray)
        }
    }
}