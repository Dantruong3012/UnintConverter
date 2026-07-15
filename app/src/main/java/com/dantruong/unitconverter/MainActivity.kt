package com.dantruong.unitconverter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.KeyboardDoubleArrowRight
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dantruong.unitconverter.ui.theme.UnitConverterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UnitConverterTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UnitConverter(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun UnitConverter(modifier: Modifier = Modifier) {
    val textInput = remember { mutableStateOf("") }
    val isOpen = remember { mutableStateOf(false) }
    val isOpen2 = remember { mutableStateOf(false) }
    val convertFrom = remember { mutableStateOf("") }
    val convertTo = remember { mutableStateOf("") }
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        Text(text = "Unit converter")
        Spacer(modifier = Modifier.padding(3.dp))
        OutlinedTextField(
            value = textInput.value,
            onValueChange = {
                if (it.matches(Regex("^\\d*\\.?\\d*\$"))) {
                    textInput.value = it
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )
        Spacer(modifier = Modifier.padding(6.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            // from
            Box {
                Button(onClick = { isOpen.value = true }) {
                    Text(if (convertFrom.value.isEmpty()) "Select" else convertFrom.value)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
                DropdownMenu(expanded = isOpen.value, onDismissRequest = {
                    isOpen.value = false
                }) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeters") },
                        onClick = {convertFrom.value = "Centimeters"
                        isOpen.value = false}
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meters") },
                        onClick = {
                            convertFrom.value = "Meters"
                            isOpen.value = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = {
                            convertFrom.value = "Feet"
                            isOpen.value = false
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.width(16.dp))
            Icon(Icons.Default.KeyboardDoubleArrowRight, contentDescription = null)
            Spacer(modifier = Modifier.width(16.dp))
            // to
            Box {
                Button(onClick =  { isOpen2.value = true }) {
                    Text(if (convertTo.value.isEmpty()) "Select" else convertTo.value)
                    Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                }
                DropdownMenu(expanded = isOpen2.value, onDismissRequest = {
                    isOpen2.value = false
                }) {
                    DropdownMenuItem(
                        text = { Text(text = "Centimeters") },
                        onClick = {
                            isOpen2.value = false
                            convertTo.value = "Centimeters"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Meters") },
                        onClick = {
                            isOpen2.value = false
                            convertTo.value = "Meters"
                        }
                    )
                    DropdownMenuItem(
                        text = { Text(text = "Feet") },
                        onClick = {
                            isOpen2.value = false
                            convertTo.value = "Feet"
                        }
                    )
                }
            }
        }
        Text(text = "Result = ${Converter(convertFrom.value, convertTo.value, textInput.value.toDoubleOrNull() ?: 0.0)}")
    }
}

fun Converter(convertFrom: String, convertTo: String, convertValue: Double): Double {
    if (convertFrom == convertTo) return convertValue

    val valueInMeters = when (convertFrom) {
        "Centimeters" -> convertValue / 100.0
        "Feet" -> convertValue * 0.3048
        "Meters" -> convertValue
        else -> convertValue
    }
    
    val result = when (convertTo) {
        "Centimeters" -> valueInMeters * 100.0
        "Feet" -> valueInMeters / 0.3048
        "Meters" -> valueInMeters
        else -> valueInMeters
    }
    
    // Làm tròn đến 4 chữ số thập phân
    return Math.round(result * 10000.0) / 10000.0
}