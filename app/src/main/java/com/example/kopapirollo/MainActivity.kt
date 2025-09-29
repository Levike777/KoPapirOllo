package com.example.kopapirollo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.kopapirollo.ui.theme.KoPapirOlloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme { Greeting() }
        }
    }
}


@Composable
fun Greeting() {

    var jatekos by remember { mutableIntStateOf(0) }
    var gep by remember { mutableIntStateOf(0) }
    var nyeresekSzama by remember { mutableIntStateOf(0) }



    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Button(onClick = {
            jatekos = 1
            gep = Random.nextInt(0, 4)
        }
        ) { Text("Kő") }
        Button(onClick = {
            jatekos = 2
            gep = Random.nextInt(0, 4)
        }) { Text("Papír") }
        Button(onClick = {
            jatekos = 3
            gep = Random.nextInt(0, 4)
        }) { Text("Olló") }


        if (jatekos == 1 && gep == 1) {
            Text("Döntetlen!")
        } else if (jatekos == 1 && gep == 2) {
            Text("Vesztettél!")

        } else if (jatekos == 1 && gep == 3) {
            Text("Nyertél!")
            nyeresekSzama++
        } else if (jatekos == 2 && gep == 1) {
            Text("Nyertél!")
            nyeresekSzama++
        } else if (jatekos == 2 && gep == 2) {
            Text("Döntetlen!")
        } else if (jatekos == 2 && gep == 3) {
            Text("Vesztettél!")

        } else if (jatekos == 3 && gep == 1) {
            Text("Vesztettél!")

        } else if (jatekos == 3 && gep == 2) {
            Text("Nyertél!")
            nyeresekSzama++
        } else if (jatekos == 3 && gep == 3) {
            Text("Döntetlen!")
        }

        Text("$nyeresekSzama")
        Text("$vesztesekSzama")
    }}


