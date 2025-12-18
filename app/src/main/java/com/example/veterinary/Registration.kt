package com.example.veterinary

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.material3.ExposedDropdownMenuDefaults.outlinedTextFieldColors
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.veterinary.ui.theme.Green
import com.example.veterinary.ui.theme.White
import java.util.*

class Registration : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegistrationBody()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationBody() {
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var visibility by remember { mutableStateOf(false) }
    var checkbox by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf("") }
    var expandedGender by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val activity = context as Activity

    val calendar = Calendar.getInstance()
    val year = calendar.get(Calendar.YEAR)
    val month = calendar.get(Calendar.MONTH)
    val day = calendar.get(Calendar.DAY_OF_MONTH)

    val datePicker = DatePickerDialog(
        context,
        { _, y, m, d -> selectedDate = "$d/${m + 1}/$y" },
        year, month, day
    )

    val sharedPref = context.getSharedPreferences("User", Context.MODE_PRIVATE)
    val editor = sharedPref.edit()

    Scaffold { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Background Image
            Image(
                painter = painterResource(id = R.drawable.food),
                contentDescription = "Background",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            // Card with green semi-transparent background and blur
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
                    .align(Alignment.Center)
                    .graphicsLayer {
                        alpha = 0.6f // 60% transparency
                    }
                    .blur(16.dp),
                colors = CardDefaults.cardColors(containerColor = Green.copy(alpha = 0.6f)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Connect With Us",
                        modifier = Modifier.fillMaxWidth(),
                        style = TextStyle(
                            textAlign = TextAlign.Center,
                            color = White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // First Name
                    OutlinedTextField(
                        value = firstName,
                        onValueChange = { firstName = it },
                        placeholder = { Text("First Name") },
                        colors = outlinedTextFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = White,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = White,
                            focusedLabelColor = White,
                            unfocusedLabelColor = White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Last Name
                    OutlinedTextField(
                        value = lastName,
                        onValueChange = { lastName = it },
                        placeholder = { Text("Last Name") },
                        colors = outlinedTextFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = White,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = White,
                            focusedLabelColor = White,
                            unfocusedLabelColor = White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Gender Dropdown
                    ExposedDropdownMenuBox(
                        expanded = expandedGender,
                        onExpandedChange = { expandedGender = !expandedGender }
                    ) {
                        OutlinedTextField(
                            value = gender,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Select Gender", color = White) },
                            modifier = Modifier.fillMaxWidth(),
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedGender)
                            },
                            colors = outlinedTextFieldColors(
                                unfocusedContainerColor = Color.Transparent,
                                focusedBorderColor = White,
                                unfocusedBorderColor = Color.Transparent,
                                cursorColor = White,
                                focusedLabelColor = White,
                                unfocusedLabelColor = White
                            )
                        )
                        ExposedDropdownMenu(
                            expanded = expandedGender,
                            onDismissRequest = { expandedGender = false }
                        ) {
                            listOf("Male", "Female", "Other").forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        gender = option
                                        expandedGender = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Email
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("abc@gmail.com") },
                        colors = outlinedTextFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = White,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = White,
                            focusedLabelColor = White,
                            unfocusedLabelColor = White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Date of Birth
                    OutlinedTextField(
                        value = selectedDate,
                        onValueChange = {},
                        placeholder = { Text("dd/mm/yyyy") },
                        enabled = false,
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { datePicker.show() },
                        colors = outlinedTextFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = White,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = White,
                            focusedLabelColor = White,
                            unfocusedLabelColor = White
                        ),
                        shape = RoundedCornerShape(12.dp)
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Password
                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("****") },
                        visualTransformation = if (visibility) VisualTransformation.None else PasswordVisualTransformation(),
                        trailingIcon = {
                            IconButton(onClick = { visibility = !visibility }) {
                                Icon(
                                    painter = painterResource(
                                        if (visibility) R.drawable.eye
                                        else R.drawable.eyeoff
                                    ),
                                    contentDescription = null
                                )
                            }
                        },
                        colors = outlinedTextFieldColors(
                            unfocusedContainerColor = Color.Transparent,
                            focusedBorderColor = White,
                            unfocusedBorderColor = Color.Transparent,
                            cursorColor = White,
                            focusedLabelColor = White,
                            unfocusedLabelColor = White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Terms Checkbox
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = checkbox,
                            onCheckedChange = { checkbox = it },
                            colors = CheckboxDefaults.colors(
                                checkedColor = White,
                                checkmarkColor = Green
                            )
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("I agree to terms & conditions", color = White)
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Register Button
                    Button(
                        onClick = {
                            if (!checkbox) {
                                Toast.makeText(context, "Please accept terms & conditions", Toast.LENGTH_SHORT).show()
                                return@Button
                            }

                            // TODO: Firebase registration logic here
                            editor.putString("email", email)
                            editor.putString("password", password)
                            editor.putString("dob", selectedDate)
                            editor.apply()

                            Toast.makeText(context, "Registered successfully", Toast.LENGTH_SHORT).show()
                            activity.finish()
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = White),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Register", color = Green)
                    }
                }
            }
        }
    }
}
