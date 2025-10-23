package com.example.calculator

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun SimpleCalculator() {
    var input by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val buttonColor = Color(0xFF052344) // deep blue
    val backgroundColor = Color.Black
    val textColor = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Jess' Calculator",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = textColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = input,
            color = textColor,
            fontSize = 24.sp,
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            textAlign = TextAlign.End
        )

        AnimatedContent(
            targetState = result,
            transitionSpec = {
                fadeIn(tween(300)) togetherWith fadeOut(tween(300))
            },
            label = "resultAnimation"
        ) { animatedResult ->
            Text(
                text = "RESULT: $animatedResult",
                color = textColor,
                fontSize = 20.sp,
                modifier = Modifier.padding(15.dp)
            )
        }


        Spacer(modifier = Modifier.height(20.dp))

        val rows = listOf(
            listOf("7", "8", "9", "+"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "*"),
            listOf("0", ".", "/", "=")
        )

        for (row in rows) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(vertical = 6.dp)
            ) {
                for (text in row) {
                    Button(
                        onClick = {
                            if (text == "=") {
                                result = try { evaluateExpression(input).toString() }
                                catch (e: Exception) { "Error" }
                            } else input += text
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = buttonColor),
                        modifier = Modifier.size(70.dp)
                    ) {
                        Text(text, color = textColor, fontSize = 25.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { input = ""; result = "" },
            colors = ButtonDefaults.buttonColors(containerColor = buttonColor)
        ) {
            Text("Refresh", color = textColor)
        }
    }
}


fun evaluateExpression(expr: String): Double {
    return try {
        val cleanExpr = expr.replace(" ", "")

        if (cleanExpr.isEmpty()) return 0.0

        var currentNumber = ""
        var result = 0.0
        var lastOperator = '+'

        for (char in cleanExpr) {
            if (char.isDigit() || char == '.') {
                currentNumber += char
            } else if (char in listOf('+', '-', '*', '/')) {
                val num = currentNumber.toDoubleOrNull() ?: 0.0
                result = when (lastOperator) {
                    '+' -> result + num
                    '-' -> result - num
                    '*' -> result * num
                    '/' -> result / num
                    else -> result
                }
                lastOperator = char
                currentNumber = ""
            }
        }

        val num = currentNumber.toDoubleOrNull() ?: 0.0
        result = when (lastOperator) {
            '+' -> result + num
            '-' -> result - num
            '*' -> result * num
            '/' -> result / num
            else -> result
        }

        result
    } catch (e: Exception) {
        Double.NaN
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorPreview() {
    SimpleCalculator()
}
