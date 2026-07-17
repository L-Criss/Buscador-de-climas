package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun TemperatureChart(

    temperatures: List<Float>,

    title: String = "Temperatura"

) {

    Column {

        Text(

            text = title,

            style = MaterialTheme.typography.titleMedium

        )

        Canvas(

            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)

        ) {

            if (temperatures.size < 2) return@Canvas

            val max = temperatures.maxOrNull() ?: return@Canvas
            val min = temperatures.minOrNull() ?: return@Canvas

            val range = (max - min).takeIf { it != 0f } ?: 1f

            val stepX = size.width / (temperatures.size - 1)

            for (i in 0 until temperatures.lastIndex) {

                val x1 = stepX * i
                val x2 = stepX * (i + 1)

                val y1 =
                    size.height -
                            ((temperatures[i] - min) / range) * size.height

                val y2 =
                    size.height -
                            ((temperatures[i + 1] - min) / range) * size.height

                drawLine(

                    color = Color.Blue,

                    start = Offset(x1, y1),

                    end = Offset(x2, y2),

                    strokeWidth = 4f

                )

            }

        }

    }

}