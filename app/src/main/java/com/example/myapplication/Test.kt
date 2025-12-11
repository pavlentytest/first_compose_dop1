package com.example.myapplication

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Ddd() {
    Text(modifier = Modifier.padding(top = 100.dp),
        text = "Отменить",
        color = Color.Green,
        fontSize = 24.sp)
}
@Preview(showSystemUi = true)
@Composable
fun PreviewShowText() {
    Ddd()
}
