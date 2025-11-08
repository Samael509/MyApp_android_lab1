package com.uyutov.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CutCornerShape
import org.w3c.dom.Text
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(text = "hello world",
                modifier = Modifier
                    .background(color = Color.Green)
                    .border(
                        BorderStroke(2.dp, Color.Blue),
                        shape =  CutCornerShape(8.dp)
                    )
                    .padding(start = 30.dp, top = 16.dp, end = 25.dp, bottom = 32.dp),
                fontWeight = FontWeight.Bold,
                color = Color.Red,
                fontSize = 20.sp,
                fontFamily = FontFamily.Cursive


            )
        }
        println("hello world")
    }
}
