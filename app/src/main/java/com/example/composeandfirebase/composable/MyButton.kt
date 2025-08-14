package com.example.composeandfirebase.composable

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MyButton(
    buText: String,
    onClick: () -> Unit,
) {
    Button(
        onClick = { onClick() },
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 4.dp, pressedElevation = 8.dp
        ),
        shape = RectangleShape,
        contentPadding = PaddingValues(vertical = 18.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black,
            contentColor = Color.White
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = buText,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}
