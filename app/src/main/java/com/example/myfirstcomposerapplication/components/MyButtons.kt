package com.example.myfirstcomposerapplication.components

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun MyButtons(modifier: Modifier) {
    Column(modifier = modifier.padding(20.dp)) {
        Button(
            onClick = { Log.i("Aris", "Buton pulsado") },
            enabled = true,
            shape = RoundedCornerShape(20),
            border = BorderStroke(width = 4.dp, color = Color.Red),
            colors = ButtonDefaults.buttonColors(
                contentColor = Color.Gray,
                containerColor = Color.White,
                disabledContentColor = Color.Yellow,
                disabledContainerColor = Color.Black
            )
        ) {
            Text("Pulsame")
        }

        OutlinedButton(
            onClick = {},
            colors = ButtonDefaults.outlinedButtonColors(containerColor = Color.Blue)
        ) {
            Text("Outlined")
        }

        TextButton (
            onClick = {},
        ) {
            Text("TextButton")
        }

        ElevatedButton (
            onClick = {},
            elevation = ButtonDefaults.elevatedButtonElevation()
        ) {
            Text("ElevatedButton")
        }

        FilledTonalButton (
            onClick = {},
        ) {
            Text("FilledTonalButton")
        }
    }
}