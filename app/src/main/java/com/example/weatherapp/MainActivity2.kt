package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.WeatherAppTheme

class WeatherDetailActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherAppTheme {
                WeatherScreen2()
            }
        }
    }
}

@Composable
fun WeatherScreen2() {
    val purpleGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFA0B5EB),
            Color(0xFFEA52F8),
            Color(0xFF0066FF)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(purpleGradient)
            .padding(horizontal = 20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start
            ) {
                Text(text = "El Salvador", color = Color.White, fontSize = 26.sp, fontWeight = FontWeight.Bold)

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(text = "25°C", color = Color.White, fontSize = 55.sp, fontWeight = FontWeight.Bold)
                    Text(text = "Soleado", color = Color.White.copy(alpha = 0.85f), fontSize = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "PRONÓSTICO POR HORAS",
                    color = Color.White.copy(alpha = 0.8f),
                    fontSize = 14.sp,
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    HourlyItem("Ahora", "25°", "☀️")
                    HourlyItem("14:00", "26°", "☀️")
                    HourlyItem("16:00", "24°", "⛅")
                    HourlyItem("18:00", "22°", "⛅")
                    HourlyItem("20:00", "20°", "🌙")
                }
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("DETALLES", color = Color.White.copy(alpha = 0.8f))
                    Spacer(modifier = Modifier.height(12.dp))
                    DetailRow("Humedad", "65%", "Viento", "12 km/h")
                    Spacer(modifier = Modifier.height(8.dp))
                    DetailRow("Presión", "1012 hPa", "UV", "5")
                }
            }

            Text(
                text = "PRONÓSTICO SEMANAL",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp,
            )

            Card(
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.2f)),
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    WeeklyItem("Lun", "☀️", "28°", "22°")
                    HorizontalDivider(color = Color.White.copy(alpha = 0.15f), thickness = 0.5.dp)

                    WeeklyItem("Mar", "⛅", "27°", "21°")
                    HorizontalDivider(color = Color.White.copy(alpha = 0.15f), thickness = 0.5.dp)

                    WeeklyItem("Mié", "🌧️", "26°", "20°")
                    HorizontalDivider(color = Color.White.copy(alpha = 0.15f), thickness = 0.5.dp)

                    WeeklyItem("Jue", "⛅", "25°", "19°")
                    HorizontalDivider(color = Color.White.copy(alpha = 0.15f), thickness = 0.5.dp)

                    WeeklyItem("Vie", "🌧️", "24°", "18°")
                }
            }
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun HourlyItem(time: String, temp: String, icon: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(time, color = Color.White, fontSize = 12.sp)
        Text(icon, fontSize = 22.sp, modifier = Modifier.padding(vertical = 4.dp))
        Text(temp, color = Color.White, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DetailRow(label1: String, value1: String, label2: String, value2: String) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Column {
            Text(label1, color = Color.White.copy(alpha = 0.75f), fontSize = 12.sp)
            Text(value1, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(label2, color = Color.White.copy(alpha = 0.75f), fontSize = 12.sp)
            Text(value2, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }
    }
}

@Composable
fun WeeklyItem(day: String, icon: String, maxTemp: String, minTemp: String) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(day, color = Color.White, modifier = Modifier.width(45.dp), fontSize = 16.sp)
        Text(icon, fontSize = 22.sp)
        Row {
            Text(text = maxTemp, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Medium)
            Text(text = " / ", color = Color.White.copy(alpha = 0.7f), fontSize = 16.sp)
            Text(text = minTemp, color = Color.White.copy(alpha = 0.7f), fontSize = 16.sp)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun WeatherScreen2Preview() {
    WeatherAppTheme {
        WeatherScreen2()
    }
}