package com.example.composeandfirebase.composable

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation

@OptIn(ExperimentalMaterial3Api::class, ExperimentalComposeUiApi::class)
@Composable
fun MyOutlinedTextField(
    modifier: Modifier = Modifier,
    label: String,
    isPassword: Boolean = false,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    textState: MutableState<String>,
) {
    val isVisible = remember { mutableStateOf(!isPassword) }
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = textState.value,
        onValueChange = {
            textState.value = it
        },
        modifier = modifier.fillMaxWidth(),
        label = {
            Text(text = label)
        },
        trailingIcon = if (isPassword) {
            {
                Icon(
                    imageVector = if (isVisible.value) Icons.Filled.VisibilityOff
                    else Icons.Filled.Visibility,
                    contentDescription = null,
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = ripple(false),
                    ) {
                        isVisible.value = !isVisible.value
                    }
                )
            }
        } else null,
        visualTransformation = if (isVisible.value) VisualTransformation.None
        else PasswordVisualTransformation(),
        colors = OutlinedTextFieldDefaults.colors(
            focusedLabelColor = Color.Black,
            unfocusedLabelColor = if (textState.value.isNotEmpty()) Color.Black else Color.Gray,
            focusedBorderColor = Color.Black,
            unfocusedBorderColor = if (textState.value.isNotEmpty()) Color.Black else Color.Gray,
        ),
        keyboardOptions = KeyboardOptions(
            keyboardType = keyboardType,
            imeAction = imeAction,
        ),
        keyboardActions = KeyboardActions(
            onDone = {
                keyboardController?.hide()
                focusManager.clearFocus()
            }
        ),
        maxLines = 1
    )
}
