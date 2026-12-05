package com.example.weatherlynajiproject.ui.components

import android.graphics.drawable.Icon
import android.widget.Space
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.SegmentedButtonDefaults.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherlynajiproject.data.model.Forecast
import com.example.weatherlynajiproject.ui.theme.Navy
import com.example.weatherlynajiproject.ui.theme.Secondary
import com.example.weatherlynajiproject.ui.theme.Surface

@Composable
fun ForecastItem(forecast: Forecast){
    Card(
        modifier = Modifier.width(92.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = Surface
        )
    ) {

        Column(
            modifier = Modifier.fillMaxWidth().padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = forecast.time,
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                color = Secondary
            )
            Icon(
                painter = painterResource(forecast.statusIcon),
                contentDescription = "Status Icon",
                modifier = Modifier.size(36.dp)
            )
            Text(
                text = "${forecast.temperature}°",
                fontSize = 18.sp,
                color = Navy,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}