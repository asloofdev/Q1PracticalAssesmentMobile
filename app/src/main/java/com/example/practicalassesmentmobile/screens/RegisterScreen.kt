package com.example.practicalassesmentmobile.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.practicalassesmentmobile.data.UserDao
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicalassesmentmobile.data.User
@Composable
fun RegisterScreen(
    userDao: UserDao,
    onComplete: () -> Unit,
    alreadyHaveAccount: () -> Unit
) {

    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),

        verticalArrangement = Arrangement.Center,

        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Register",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color=Color(0xFF333333),
        )

        Spacer(modifier = Modifier.height(16.dp))


        TextField(
            value = name,
            onValueChange = { name = it },
            label = { Text(text = "Name",
                fontWeight = FontWeight.Bold,
                color=Color(0xFF0b3d89),
                ) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = email,
            onValueChange = { email = it },
            label = { Text(text = "Email",
                fontWeight = FontWeight.Bold,
                color=Color(0xFF0b3d89),
                ) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        TextField(
            value = password,
            onValueChange = { password = it },
            label = { Text(text = "Password",
                fontWeight = FontWeight.Bold,
                color=Color(0xFF0b3d89),
                ) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                scope.launch {
                    val user = User(
                        name = name,
                        email = email,
                        password = password
                    )

                    userDao.insertUser(user)
                    onComplete()
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF24a0ed), // Custom hex background
                contentColor = Color.White
            )
        ) {
            Text("Register")
        }

        Spacer(modifier = Modifier.height(16.dp))


        TextButton(
            onClick = alreadyHaveAccount
        ) {
            Text(text = "Already Have an Account",
                color=Color(0xFF24a0ed),
            )
        }
    }
}