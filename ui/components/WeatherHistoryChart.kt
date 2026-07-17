package com.tecsup.weatherexplorer.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecsup.weatherexplorer.data.model.WeatherDataPoint
import java.time.format.DateTimeFormatter

@Composable
fun WeatherHistoryChart(
    dataPoints: List<WeatherDataPoint>,
    modifier: Modifier = Modifier
    //color: Color = MaterialTheme.colorScheme.primary
) {
    if (dataPoints.isEmpty()) {
        Text(
            text = "No hay datos para el rango seleccionado.",
            color = Color.Gray,
            modifier = Modifier.padding(16.dp)
        )
        return
    }

    val sortedDataPoints = dataPoints.sortedBy { it.date }

    val maxValue = sortedDataPoints.maxOf { it.value }
    val minValue = sortedDataPoints.minOf { it.value }
    val valueRange = (maxValue - minValue).coerceAtLeast(1f)

    Column(modifier = modifier.fillMaxWidth()) {

        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {

            val width = size.width
            val height = size.height

            val denominator = (sortedDataPoints.size - 1).coerceAtLeast(1)
            val spacing = width / denominator

            val points = sortedDataPoints.mapIndexed { index, point ->

                val x =
                    if (sortedDataPoints.size == 1)
                        width / 2f
                    else
                        index * spacing

                val y =
                    height - ((point.value - minValue) / valueRange) * height

                Offset(x, y)
            }

            if (points.size > 1) {

                val strokePath = Path().apply {
                    moveTo(points.first().x, points.first().y)

                    for (i in 1 until points.size) {

                        val previous = points[i - 1]
                        val current = points[i]

                        val controlX = (previous.x + current.x) / 2

                        cubicTo(
                            controlX,
                            previous.y,
                            controlX,
                            current.y,
                            current.x,
                            current.y
                        )
                    }
                }

                val fillPath = Path().apply {
                    addPath(strokePath)
                    lineTo(points.last().x, height)
                    lineTo(points.first().x, height)
                    close()
                }

                drawPath(
                    path = fillPath,
                    brush = Brush.verticalGradient(
                        listOf(
                            Color(0x8000E5FF),
                            Color.Transparent
                        )
                    )
                )

                drawPath(
                    path = strokePath,
                    color = Color(0xFF00E5FF),
                    style = Stroke(width = 4f)
                )
            }

            points.forEach { point ->

                drawCircle(
                    color = Color.White,
                    radius = 8f,
                    center = point
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            val formatter = DateTimeFormatter.ofPattern("dd/MM")

            if (sortedDataPoints.size == 1) {

                Text(
                    text = sortedDataPoints.first().date.format(formatter),
                    color = Color.LightGray,
                    fontSize = 10.sp
                )

            } else if (sortedDataPoints.size <= 5) {

                sortedDataPoints.forEach {

                    Text(
                        text = it.date.format(formatter),
                        color = Color.LightGray,
                        fontSize = 10.sp
                    )
                }

            } else {

                Text(
                    text = sortedDataPoints.first().date.format(formatter),
                    color = Color.LightGray,
                    fontSize = 10.sp
                )

                Text(
                    text = sortedDataPoints[sortedDataPoints.size / 2].date.format(formatter),
                    color = Color.LightGray,
                    fontSize = 10.sp
                )

                Text(
                    text = sortedDataPoints.last().date.format(formatter),
                    color = Color.LightGray,
                    fontSize = 10.sp
                )
            }
        }
    }
}