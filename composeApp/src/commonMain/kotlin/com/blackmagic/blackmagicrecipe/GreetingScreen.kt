package com.blackmagic.blackmagicrecipe

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import blackmagicrecipe.composeapp.generated.resources.Res
import blackmagicrecipe.composeapp.generated.resources.android_wifi_4_bar_off_24px
import coil3.compose.AsyncImage
import org.jetbrains.compose.resources.painterResource

@Composable
fun GreetingScreen(
    onNextClick: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AsyncImage(
            modifier = Modifier.size(200.dp),
            model = "https://c.dns-shop.ru/thumb/st4/fit/760/600/cc0d902c176e463a075773d3a27d0487/q93_3eaf97e1f3b5d2ebfaaaf99729a47a73e2c9c9e7e99ba63c834288cb15a7f69d.jpg",
            contentDescription = "Coffee image",
            error = painterResource(Res.drawable.android_wifi_4_bar_off_24px)
        )
        Text("Welcome to our App")
        Button(
            onClick = { onNextClick() }
        ) {
            Text("Go next")
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun Prew() {
    MaterialTheme {
        GreetingScreen({})
    }
}