package com.example.fruitshop.ui.theme.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fruitshop.R
import com.example.fruitshop.ui.theme.model.UserLogin

@Composable
fun LoginScreen(
    viewModel: LoginViewModel, // Fayl tepasidagi ViewModel klassiga ulanadi
    onSignUpClick: () -> Unit,
    onLoginSuccess: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }
    val brandGreen = Color(0xFF53B175)

    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Image(
            painter = painterResource(id = R.drawable.carrot),
            contentDescription = "Logo",
            modifier = Modifier.size(50.dp)
        )

        Spacer(modifier = Modifier.height(60.dp))

        Column(modifier = Modifier.fillMaxWidth()) {
            Text("Logging", fontSize = 28.sp, fontWeight = FontWeight.Bold)
            Text("Enter your emails and password", color = Color.Gray)
        }

        Spacer(modifier = Modifier.height(40.dp))

        // Email
        TextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Email") },
            colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Password
        TextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Password") },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff, contentDescription = null)
                }
            },
            colors = TextFieldDefaults.colors(focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                errorContainerColor = Color.Transparent                )
        )

        viewModel.errorMessage?.let {
            Text(it, color = Color.Red, modifier = Modifier.padding(top = 10.dp))
        }

        Spacer(modifier = Modifier.height(40.dp))

        Button(
            onClick = { viewModel.login(UserLogin(email, password, 1440), onLoginSuccess) },
            modifier = Modifier.fillMaxWidth().height(60.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = brandGreen),
            enabled = !viewModel.isLoading
        ) {
            if (viewModel.isLoading) CircularProgressIndicator(color = Color.White)
            else Text("Log In", fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row {
            Text("Don't have an account? ")
            Text("Singup", color = brandGreen, modifier = Modifier.clickable { onSignUpClick() })
        }
    }
}