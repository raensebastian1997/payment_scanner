package com.isma.trackerrn.ui.login

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.isma.trackerrn.data.model.LoginCredentials
import com.isma.trackerrn.ui.theme.TrackerTheme

@Composable
fun LoginScreen(
    state: LoginUiState,
    onCredentialsChange: (LoginCredentials) -> Unit,
    onSubmit: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .safeContentPadding()
            .imePadding()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )

        Spacer(Modifier.height(28.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.credentials.email,
            onValueChange = { email ->
                onCredentialsChange(
                    state.credentials.copy(email = email),
                )
            },
            label = { Text("Email") },
            singleLine = true,
            isError = state.errorMessage != null,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next,
            ),
        )

        Spacer(Modifier.height(14.dp))

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            value = state.credentials.password,
            onValueChange = { password ->
                onCredentialsChange(
                    state.credentials.copy(password = password),
                )
            },
            label = { Text("Password") },
            singleLine = true,
            isError = state.errorMessage != null,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done,
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    if (state.canSubmit) {
                        onSubmit()
                    }
                },
            ),
        )

        if (state.errorMessage != null) {
            Spacer(Modifier.height(10.dp))
            Text(
                modifier = Modifier.fillMaxWidth(),
                text = state.errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
                textAlign = TextAlign.Start,
            )
        }

        Spacer(Modifier.height(22.dp))

        Button(
            modifier = Modifier.fillMaxWidth(),
            enabled = state.canSubmit,
            onClick = onSubmit,
        ) {
            Text("Login")
        }
    }
}

@Preview
@Composable
private fun LoginScreenPreview() {
    TrackerTheme {
        LoginScreen(
            state = LoginUiState(),
            onCredentialsChange = {},
            onSubmit = {},
        )
    }
}
