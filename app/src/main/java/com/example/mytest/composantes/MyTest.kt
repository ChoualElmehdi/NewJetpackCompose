package com.example.mytest.composantes

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text as MaterialText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Text(
    text: String = "",
    padding: Int = 20,
    size: Int = 15
) {
    MaterialText(
        text = text,
        modifier = Modifier.padding(padding.dp),
        fontSize = size.sp,
        color = Color.Red
    )
}

@Composable
fun Augmentation() {
    var compteur by remember { mutableStateOf(1) }

    Text("Compteur = $compteur")

    Button(onClick = { compteur++ }) {
        MaterialText("Cliquer !!")
    }
}
