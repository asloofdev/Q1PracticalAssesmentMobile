package com.example.practicalassesmentmobile.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.practicalassesmentmobile.data.UserDao
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.graphics.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.ButtonDefaults
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    userDao: UserDao,
    onLoginSuccess: (String) -> Unit,
    onRegisterClick: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var errorMessage by remember {
        mutableStateOf("")
    }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Login",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color=Color(0xFF333333),
            )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = email,
            onValueChange = {
                email = it
            },
            label = {
                Text(text = "Email",
                    fontWeight = FontWeight.Bold,
                    color=Color(0xFF0b3d89),
                    )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = password,
            onValueChange = {
                password = it
            },
            label = {
                Text(text="Password",
                    fontWeight = FontWeight.Bold,
                    color=Color(0xFF0b3d89),
                    )
            }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                scope.launch {
                    val user = userDao.login(
                        email,
                        password
                    )

                    if (user != null) {
                        errorMessage = ""
                        onLoginSuccess(user.email)

                    } else {
                        errorMessage = "Invalid email or password"
                    }
                }
            },

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF24a0ed), // Custom hex background
                contentColor = Color.White
            )


        ) {
            Text("Login")
        }

        if (errorMessage.isNotEmpty()) {
            Spacer(
                modifier = Modifier.height(12.dp)
            )

            Text(
                text = errorMessage,
                color = Color.Red
            )
        }

        TextButton(
            onClick = onRegisterClick
        ) {
            Text(text = "Go to Register",
                color=Color(0xFF24a0ed),
                )
        }
    }
}