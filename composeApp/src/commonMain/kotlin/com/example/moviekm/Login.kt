package com.example.moviekm

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import moviekm.composeapp.generated.resources.compose_multiplatform
import moviekm.composeapp.generated.resources.Res
import org.jetbrains.compose.resources.painterResource
import androidx.compose.ui.platform.LocalFocusManager

private val EMAIL_FORMAT = Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
private val PASSWORD_FORMAT = Regex("^[A-Za-z0-9]{6,}$")

@Composable
fun Login() {
    val focusManager = LocalFocusManager.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var navigateToHome by remember { mutableStateOf(false) }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    fun validateEmail(email: String) = EMAIL_FORMAT.matches(email)
    fun validatePassword(password: String) = PASSWORD_FORMAT.matches(password)

    fun submit() {
        var valid = true
        if (!validateEmail(email)) {
            emailError = "Invalid email"
            valid = false
        }
        if (!validatePassword(password)) {
            passwordError =
                "Password must be at least 6 characters with only numbers and letters."
            valid = false
        }
        if (valid) navigateToHome = true
    }

    if (navigateToHome) {
        HomePage()
    } else {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.White)
                .statusBarsPadding() // only respect top bar
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp) //  like space-y-4 in Tailwind
            ) {
                Image(
                    painterResource(Res.drawable.compose_multiplatform),
                    contentDescription = null,
                    //modifier = Modifier.padding(top = 24.dp)
                )

                // Email field
                OutlinedTextField(
                    value = email,
                    onValueChange = {
                        email = it
                        emailError = null // Clear error when user types
                    },

                    label = { Text("Enter your email") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Email,
                        imeAction = ImeAction.Next
                    ),
                    keyboardActions = KeyboardActions(
                        onNext = { focusManager.moveFocus(FocusDirection.Down) }
                    ),
                    isError = emailError !== null,
                    singleLine = true
                    // supportingText = emailError?.let {
                    //   { Text(it, color = Color.Red) }
                    //}
                )
                emailError?.let { errorMsg ->
                    Text(
                        errorMsg,
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Start)
                    )
                }

                // Password field
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        passwordError = null // Clear error when user types
                    },
                    label = { Text("Enter your password") },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password,
                        imeAction = ImeAction.Done
                    ),
                    keyboardActions = KeyboardActions(
                        onDone = { submit() }
                    ),
                    visualTransformation = PasswordVisualTransformation(),
                    isError = passwordError != null,
                    singleLine = true
                )
                passwordError?.let { errorMsg ->
                    Text(
                        errorMsg,
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Start)
                    )
                }

                Button(
                    onClick = { submit() },
                    modifier = Modifier.fillMaxWidth().padding(top = 7.dp),
                    contentPadding = PaddingValues(15.dp),
                    shape = RoundedCornerShape(3.dp),
                    colors = ButtonDefaults.buttonColors(Color.Blue)
                ) {
                    Text("Sign Up", fontSize = 16.sp, color = Color.White)
                }
            }
        }
    }
}