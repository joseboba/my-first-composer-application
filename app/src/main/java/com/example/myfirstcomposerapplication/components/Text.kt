package com.example.myfirstcomposerapplication.components

import android.R
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
fun MyTexts(modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = "Pepe")
        Text(text = "Pepe rojo", color = Color.Red)
        Text(text = "Pepe", fontSize = 25.sp)
        Text(text = "FontStyle: Pepe", fontStyle = FontStyle.Italic)
        Text(text = "FontWeight: Pepe", fontWeight = FontWeight.SemiBold, fontSize = 25.sp)
        Text(text = "LetterSpacing", letterSpacing = 20.sp)
        Text("TextDecoration", textDecoration = TextDecoration.Underline, color = Color.Blue)
        Text(
            text = "TextDecorationCombine",
            textDecoration = TextDecoration.Underline + TextDecoration.LineThrough
        )
        Text(
            "Align, Align, Align, Align, Align, Align, Align, Align, Align, Align, Align, Align",
            modifier = Modifier.fillMaxWidth().background(Color.Red),
            textAlign = TextAlign.Justify,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}