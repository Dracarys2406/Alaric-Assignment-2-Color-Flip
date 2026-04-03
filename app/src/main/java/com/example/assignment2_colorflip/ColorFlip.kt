package com.example.assignment2_colorflip

import android.R.attr.onClick
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showSystemUi = true)
@Composable
fun colorFlip() {
    val darkMode = remember { mutableStateOf<Boolean>(true) }
    val bg = remember { mutableStateOf<Color>(Color.White)}

    Column(
        Modifier.fillMaxSize().background(bg.value)
    ) {

        Spacer(Modifier.height(60.dp))
        Button(onClick = {darkMode.value = !darkMode.value},
            modifier = Modifier.size(width = 160.dp, height = 75.dp)) {

            if (darkMode.value) {
                bg.value = Color.White
            } else {
                bg.value = Color.Black
            }
            Text("Flip Color", style = TextStyle(fontSize = 25.sp), color = Color.White)
        }
        Spacer(Modifier.height(60.dp))

        if (!darkMode.value) {
            Text(
                "Name: Aladdin\n\n" +
                        "Tech: Android\n\n" +
                        "Goal: Jeweler",
                style = TextStyle(fontSize = 40.sp),
                textAlign = TextAlign.Left, color = Color.White
            )
        }
        else {
            Text(
                "Name: Aladdin\n\n" +
                        "Tech: Android\n\n" +
                        "Goal: Jeweler",
                style = TextStyle(fontSize = 40.sp),
                textAlign = TextAlign.Left, color = Color.Black
            )
        }

    }
 }