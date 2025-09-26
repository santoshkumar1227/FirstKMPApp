package com.example.mykmp.login.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mykmp.Dimens
import com.example.mykmp.data.UserPreferences
import com.example.mykmp.login.data.LoginRepository
import com.example.mykmp.login.viewmodel.LoginViewModel
import com.example.mykmp.widgets.FullScreenLoading
import mykmp.composeapp.generated.resources.Res
import mykmp.composeapp.generated.resources.app_logo
import mykmp.composeapp.generated.resources.password
import mykmp.composeapp.generated.resources.splash_logo
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.koin.compose.koinInject

@Composable
fun LoginScreen(
    viewModel: LoginViewModel = koinInject(),
    onSignIn: (String) -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier.weight(0.3f),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(Res.drawable.splash_logo),
                contentDescription = stringResource(Res.string.app_logo),
                modifier = Modifier.size(Dimens.dimen120)
            )
        }

        Box(
            modifier = Modifier.weight(0.7f).padding(
                top = Dimens.dimen16
            )
        ) {
            Column {
                // Email / Phone field
                UserName(viewModel)
                Spacer(modifier = Modifier.height(Dimens.dimen16))
                // Password field
                Password(viewModel)
                Spacer(modifier = Modifier.height(Dimens.dimen16))

                // Sign In button
                SignIn(viewModel)
            }
        }
        // Navigate if login successful
        if (viewModel.isLoginSuccessful) {
            LaunchedEffect(Unit) {
                onSignIn.invoke(viewModel.username)
            }
        }
    }

    // Overlay loading screen
    if (viewModel.isLoading) {
        FullScreenLoading()
    }

}

@Composable
fun SignIn(viewModel: LoginViewModel) {
    Button(
        enabled = !viewModel.isLoading,
        onClick = {
            viewModel.login()
        },
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Sign In")
    }
}

@Composable
fun Password(viewModel: LoginViewModel) {
    var passwordVisible by remember { mutableStateOf(false) }
    OutlinedTextField(
        value = viewModel.password,
        onValueChange = { viewModel.onPasswordChange(it) },
        label = { Text(stringResource(Res.string.password)) },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
        leadingIcon = {
            Icon(Icons.Filled.Lock, contentDescription = "Email Icon")
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        trailingIcon = {
            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                val icon =
                    if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                Icon(icon, contentDescription = "Toggle Password Visibility")
            }
        },
        isError = viewModel.passwordError != null,
        enabled = !viewModel.isLoading // disables interaction
    )
    if (viewModel.passwordError != null) {
        Text(
            text = viewModel.passwordError ?: "",
            color = Color.Red,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Composable
fun UserName(viewModel: LoginViewModel) {
    OutlinedTextField(
        value = viewModel.username,
        onValueChange = { viewModel.onUsernameChange(it) },
        label = { Text("Email or Phone") },
        singleLine = true,
        modifier = Modifier.fillMaxWidth(),
        leadingIcon = {
            Icon(Icons.Filled.Email, contentDescription = "Email Icon")
        },
        isError = viewModel.usernameError != null,
        enabled = !viewModel.isLoading // disables interaction
    )
    if (viewModel.usernameError != null) {
        Text(
            text = viewModel.usernameError ?: "",
            color = Color.Red,
            style = MaterialTheme.typography.bodySmall
        )
    }
}

@Preview
@Composable
fun PreviewLogin() {
    LoginScreen(
        viewModel = LoginViewModel(
            loginRepository = LoginRepository(
                prefs = object : UserPreferences {
                    override suspend fun saveUsername(username: String) {
                        TODO("Not yet implemented")
                    }

                    override suspend fun getUsername(): String? {
                        TODO("Not yet implemented")
                    }

                    override suspend fun savePassword(password: String) {
                        TODO("Not yet implemented")
                    }

                    override suspend fun getPassword(): String? {
                        TODO("Not yet implemented")
                    }
                }
            )
        )
    ) {}
}