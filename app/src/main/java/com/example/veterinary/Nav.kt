package com.example.veterinary

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext // Added this import
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

class Nav : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NavBody()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavBody() {
    Scaffold(
        bottomBar = {
            BottomNavBar()
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.Center
        ) {
            Text(text = "Screen Content Here")
        }
    }
}

@Composable
fun BottomNavBar() {
    // FIX: Obtain the context here
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(70.dp)
            .background(Color(0xFF9AC9B2)),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(id = R.drawable.home),
            contentDescription = "Home",
            modifier = Modifier.clickable {

                val intent = Intent(context, Home::class.java)
                context.startActivity(intent)
            },
            tint = Color.Black
        )

        Icon(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Pets",
            modifier = Modifier.clickable { },
            tint = Color.Black
        )

        Icon(
            painter = painterResource(id = R.drawable.heart),
            contentDescription = "Favorites",
            modifier = Modifier.clickable { },
            tint = Color.Black
        )

        Icon(
            painter = painterResource(id = R.drawable.profile),
            contentDescription = "Profile",
            modifier = Modifier.clickable { },
            tint = Color.Black
        )
    }
}