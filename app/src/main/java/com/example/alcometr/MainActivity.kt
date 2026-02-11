package com.example.alcometr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            AlcometerScreen()
        }
    }
}

@Composable
fun AlcometerScreen() {

    var weightText by remember { mutableStateOf("") }
    var bottlesText by remember { mutableStateOf("") }
    var hoursText by remember { mutableStateOf("") }

    var isMale by remember { mutableStateOf(true) }
    var result by remember { mutableStateOf(0.0) }

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Alcometer",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF8E24AA), // purple
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = weightText,
            onValueChange = { weightText = it },
            label = { Text("Enter weight") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Column {
            Row {
                RadioButton(selected = isMale, onClick = { isMale = true })
                Text("Male", modifier = Modifier.padding(top = 12.dp))
            }
            Row {
                RadioButton(selected = !isMale, onClick = { isMale = false })
                Text("Female", modifier = Modifier.padding(top = 12.dp))
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = bottlesText,
            onValueChange = { bottlesText = it },
            label = { Text("Select bottles") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = hoursText,
            onValueChange = { hoursText = it },
            label = { Text("Select hours") },
            keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(
                keyboardType = androidx.compose.ui.text.input.KeyboardType.Number
            ),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val weight = weightText.toDoubleOrNull() ?: 0.0
                val bottles = bottlesText.toIntOrNull() ?: 0
                val hours = hoursText.toDoubleOrNull() ?: 0.0

                result = calculateAlcohol(weight, bottles, hours, isMale)
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("CALCULATE")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = String.format("%.2f", result),
            fontSize = 22.sp,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}

fun calculateAlcohol(weight: Double, bottles: Int, hours: Double, isMale: Boolean): Double {
    val litres = bottles * 0.33
    val grams = litres * 8 * 4.5
    val burning = weight / 10
    val gramsLeft = grams - (burning * hours)

    val value = if (isMale)
        gramsLeft / (weight * 0.7)
    else
        gramsLeft / (weight * 0.6)

    return if (value < 0) 0.0 else value
}
