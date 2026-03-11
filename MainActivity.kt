package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


data class Message(val author: String, val text_body: String)
@Composable
fun MessageCard(msg: Message)  {
    Row( modifier = Modifier.padding(20.dp))  {
        Image(
            painter = painterResource(R. drawable.profile),
            contentDescription = "Imagem do perfil",
            modifier = Modifier
                .size(45.dp)
                .clip(CircleShape)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = msg.author)
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = msg.text_body)
        }

    }
    Spacer(modifier = Modifier.height(25.dp))
}


@Preview(showBackground = true)
@Composable
fun PreviewMsg () {
    Column() {
        MessageCard(msg = Message("Gabriel", "la pulga"))
        MessageCard(msg = Message("Gabriel", "et"))
        MessageCard(msg = Message("Gabriel", "."))
    }
}
