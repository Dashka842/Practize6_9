package com.samsungeducation.practize6_9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.samsungeducation.practize6_9.ui.theme.Practize6_9Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Practize6_9Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    Column {
        CircleTopEnd()
        CircleCenterPurple()
    }
}

@Composable
fun CircleTopEnd() {
    Image(
        painter = painterResource(id = R.drawable.circle),
        contentDescription = null,
        alignment = Alignment.TopEnd,
        contentScale = ContentScale.None,
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Black)
    )
}

@Composable
fun CircleCenterPurple() {
    Image(
        painter = painterResource(id = R.drawable.circle),
        contentDescription = null,
        alignment = Alignment.Center,
        contentScale = ContentScale.FillBounds,
        colorFilter = ColorFilter.tint(Color(0xFF9C27B0)),
        modifier = Modifier
            .size(width = 240.dp, height = 120.dp)
            .background(Color.Blue)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Practize6_9Theme {
        Greeting()
    }
}