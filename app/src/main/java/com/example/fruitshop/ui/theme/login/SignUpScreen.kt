package com.example.fruitshop.ui.theme.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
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
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fruitshop.R

@Composable
fun SignUpScreen(
    onLoginClick: () -> Unit,
    onSignUpSuccess: () -> Unit = {}
) {
    var username by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    val brandGreen = Color(0xFF53B175)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp),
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
            Text(
                text = "Sign Up",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
            Text(
                text = "Enter your credentials to continue",
                fontSize = 16.sp,
                color = Color.Gray
            )
        }

        Spacer(modifier = Modifier.height(30.dp))


        Text(text = "Username", color = Color.Gray, modifier = Modifier.fillMaxWidth())
        TextField(
            value = username,
            onValueChange = { username = it },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = brandGreen
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))


        Text(text = "Email", color = Color.Gray, modifier = Modifier.fillMaxWidth())
        TextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                if (email.contains("@") && email.contains(".")) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = brandGreen)
                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = brandGreen
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))


        Text(text = "Password", color = Color.Gray, modifier = Modifier.fillMaxWidth())
        TextField(
            value = password,
            onValueChange = { password = it },
            visualTransformation = if (isPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth(),
            trailingIcon = {
                IconButton(onClick = { isPasswordVisible = !isPasswordVisible }) {
                    Icon(
                        imageVector = if (isPasswordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        contentDescription = null,
                        tint = Color.Gray
                    )
                }
            },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = brandGreen
            ),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Shartlar matni (Terms of Service)
        Text(
            text = buildAnnotatedString {
                append("By continuing you agree to our ")
                withStyle(style = SpanStyle(color = brandGreen)) {
                    append("Terms of Service")
                }
                append(" and ")
                withStyle(style = SpanStyle(color = brandGreen)) {
                    append("Privacy Policy.")
                }
            },
            fontSize = 14.sp,
            color = Color.Gray,
            lineHeight = 20.sp
        )

        Spacer(modifier = Modifier.height(30.dp))


        Button(
            onClick = { onSignUpSuccess() },
            modifier = Modifier
                .fillMaxWidth()
                .height(65.dp),
            shape = RoundedCornerShape(18.dp),
            colors = ButtonDefaults.buttonColors(containerColor = brandGreen)
        ) {
            Text(text = "Sign Up", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(20.dp))


        Row {
            Text(text = "Already have an account? ", color = Color.Black)
            Text(
                text = "Singin",
                color = brandGreen,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { onLoginClick() }
            )
        }
    }
}