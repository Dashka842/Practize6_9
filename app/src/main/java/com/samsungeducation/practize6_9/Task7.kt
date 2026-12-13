package com.samsungeducation.practize6_9

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun ContactColumnLeft() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        Text(text = "Имя: Нил")
        Text(text = "Отчество: Абрамович")
        Text(text = "Фамилия: Джостен")
        Text(text = "Мобильный телефон: +7 111 111 29 45")
        Text(text = "Адрес: Печальная область, Тоскливый район, город Грусть, проспект Разочарования, дом 13")
    }
}

@Composable
fun ContactCardsList() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        repeat(3) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray)
                    .padding(8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Имя: Нил")
                Text(text = "Отчество: Абрамович")
                Text(text = "Фамилия: Джостен")
                Text(text = "Мобильный телефон: +7 111 111 29 45")
                Text(
                    text = "Адрес: Печальная область, Тоскливый район, город Грусть, проспект Разочарования, дом 13",
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
fun ContactCardWithNil() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color.LightGray)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Имя: Нил")
            Text(text = "Отчество: Абрамович")
            Text(text = "Фамилия: Джостен")
            Text(text = "Мобильный телефон: +7 111 111 29 45")
            Text(
                text = "Адрес: Печальная область, Тоскливый район, город Грусть, проспект Разочарования, дом 13",
                textAlign = TextAlign.Center
            )
        }

        Image(
            painter = painterResource(id = R.drawable.sad_nil),
            contentDescription = "Ava",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .padding(start = 8.dp)
                .size(60.dp)
                .clip(CircleShape)
        )
    }
}