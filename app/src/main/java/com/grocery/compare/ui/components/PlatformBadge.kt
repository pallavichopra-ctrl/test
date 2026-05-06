package com.grocery.compare.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grocery.compare.models.Platform
import com.grocery.compare.ui.theme.AmazonLightOrange
import com.grocery.compare.ui.theme.AmazonOrange
import com.grocery.compare.ui.theme.BigBasketGreen
import com.grocery.compare.ui.theme.BigBasketLightGreen
import com.grocery.compare.ui.theme.FlipkartBlue
import com.grocery.compare.ui.theme.FlipkartLightBlue

@Composable
fun PlatformBadge(platform: Platform, modifier: Modifier = Modifier) {
    val (bgColor, textColor) = when (platform) {
        Platform.AMAZON -> AmazonLightOrange to AmazonOrange
        Platform.FLIPKART -> FlipkartLightBlue to FlipkartBlue
        Platform.BIGBASKET -> BigBasketLightGreen to BigBasketGreen
    }
    Text(
        text = platform.shortName,
        fontSize = 11.sp,
        fontWeight = FontWeight.Bold,
        color = textColor,
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .background(bgColor)
            .padding(horizontal = 8.dp, vertical = 3.dp)
    )
}

fun platformColor(platform: Platform): Color = when (platform) {
    Platform.AMAZON -> AmazonOrange
    Platform.FLIPKART -> FlipkartBlue
    Platform.BIGBASKET -> BigBasketGreen
}

fun platformBgColor(platform: Platform): Color = when (platform) {
    Platform.AMAZON -> AmazonLightOrange
    Platform.FLIPKART -> FlipkartLightBlue
    Platform.BIGBASKET -> BigBasketLightGreen
}
