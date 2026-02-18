package com.example.jogododado

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jogododado.ui.theme.JogoDoDadoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JogoDoDadoTheme {
                JogoDoDado(modifier = Modifier
                    .fillMaxSize()
                    .safeDrawingPadding()
                    .background(Color(0xFF94B8A8)))
            }
        }
    }
}

@Composable
fun JogoDoDado(modifier: Modifier = Modifier) {
    var resultOne by remember { mutableStateOf(1) }
    var resultTwo by remember { mutableStateOf(1) }
    var accumulate by remember { mutableStateOf(0) }

    var imageResultFirst = when(resultOne) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    var imageResultSecond = when(resultTwo) {
        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> R.drawable.dice_6
    }

    val total = resultOne + resultTwo

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Roll the Dices",
            style = MaterialTheme.typography.headlineLarge,
            color = Color(0xFF2F4F4F),
            modifier = Modifier.padding(bottom = 20.dp)
        )
        Card (
            modifier = Modifier.padding(22.dp),
            elevation = CardDefaults.cardElevation(6.dp)
        ) {
            Column(
                modifier = Modifier.padding(
                    top = 12.dp,
                    bottom = 26.dp,
                    start = 0.dp,
                    end = 12.dp
                ),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        contentDescription = "Dado 1",
                        painter = painterResource(imageResultFirst),
                        modifier = Modifier.size(180.dp)
                    )
                    Image(
                        contentDescription = "Dado 2",
                        painter = painterResource(imageResultSecond),
                        modifier = Modifier.size(180.dp)
                    )
                }
                Text(
                    text = "Total of the Roll: $total",
                    color = Color(0xFF94B8A8)
                )
                Spacer(
                    modifier = Modifier.height(10.dp)
                )
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Button(
                        onClick = {
                            resultOne = (1..6).random()
                            resultTwo = (1..6).random()
                            accumulate += resultOne + resultTwo
                        },
                        modifier = Modifier.width(100.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF94B8A8))
                    ) {
                        Text(stringResource(R.string.rolar))
                    }
                    Spacer(
                        modifier = Modifier.width(16.dp)
                    )
                    Button(
                        onClick = {
                            resultOne = 1
                            resultTwo = 1
                            accumulate = 0
                        },
                        modifier = Modifier.width(100.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF94B8A8))
                    ) {
                        Text(stringResource(R.string.reset))
                    }
                }
                Spacer(
                    modifier = Modifier.height(16.dp)
                )
                Text(
                    text = "Total: $accumulate",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color(0xFF94B8A8)
                )
            }
        }
    }
}