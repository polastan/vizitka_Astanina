package com.example.vizitka

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.vizitka.ui.theme.VizitkaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VizitkaTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column(
        modifier = Modifier.fillMaxSize()
    ) {

    }
    Image(
        painter = painterResource(id = R.drawable.profile_photo),
        contentDescription = "Profile photo",
        modifier = Modifier.size(150.dp)
    )

    Text(
        text = "Матюшевский Юрий Александрович",
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        textAlign = TextAlign.Center
    )

    Text(
        text = "Музыкальный исполнитель",
        fontSize = 18.sp,
        color = Color.Gray,
        textAlign = TextAlign.Center
    )

    Column {

        Text(text = "+7 (902) 566 39 61")
        Text(text = "scalevillain")
        Text(text = "astanina07082@mail.ru")

    }

    Row {
        Icon(painter = painterResource(id = R.drawable.ic_phone), contentDescription = null)
        Text(text = "+7 (902) 566 39 6")
    }

    Row {
        Icon(painter = painterResource(id = R.drawable.ic_share), contentDescription = null)
        Text(text = "scalevillain")
    }

    Row {
        Icon(painter = painterResource(id = R.drawable.ic_email), contentDescription = null)
        Text(text = "astanina07082@mail.ru")
    }
}




@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    VizitkaTheme {
        BusinessCard()
    }
}