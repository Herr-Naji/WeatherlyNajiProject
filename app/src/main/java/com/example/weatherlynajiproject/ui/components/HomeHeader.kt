package com.example.weatherlynajiproject.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.LocationOn
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherlynajiproject.ui.theme.Navy
import com.example.weatherlynajiproject.ui.theme.Secondary
import com.example.weatherlynajiproject.ui.theme.primary
import java.time.format.TextStyle


@Composable
fun HomeHeader(cityName: String){
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,

    ) {

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                Icons.Outlined.LocationOn,
                contentDescription = "Locations Icons",
                modifier = Modifier.size(28.dp),
                tint = primary
            )
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    text = "CURRENT LOCATION",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium,
                    color = Secondary
                )
                Text(
                    text = cityName,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Navy
                )
            }
        }
        IconButton(
            onClick = {},
            modifier = Modifier.size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(color = Color(0xffE4F1FC)
                    , shape = RoundedCornerShape(14.dp))
        ) {
            Icon(
                Icons.Outlined.Search,
                contentDescription = "Search Icon",
                modifier = Modifier.size(24.dp),
                tint = primary
            )
        }
    }
}