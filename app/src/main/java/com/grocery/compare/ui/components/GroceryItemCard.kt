package com.grocery.compare.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grocery.compare.models.GroceryItem
import com.grocery.compare.models.Platform
import com.grocery.compare.models.PlatformPrice
import com.grocery.compare.ui.theme.SavingsGreen
import com.grocery.compare.ui.theme.SavingsRed
import com.grocery.compare.ui.theme.TextSecondary

@Composable
fun GroceryItemCard(
    item: GroceryItem,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = item.category,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
                if (item.savingsPercent > 0) {
                    SavingsBadge(percent = item.savingsPercent)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Platform price summary row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Platform.entries.forEach { platform ->
                    val priceInfo = item.prices.find { it.platform == platform }
                    PlatformPricePill(
                        platform = platform,
                        priceInfo = priceInfo,
                        isLowest = priceInfo?.isAvailable == true &&
                            priceInfo.price == item.lowestPrice?.price,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            if (item.savingsAmount > 0) {
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        Icons.Default.LocalOffer,
                        contentDescription = null,
                        tint = SavingsGreen,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "Save up to ₹${String.format("%.0f", item.savingsAmount)} by choosing wisely",
                        style = MaterialTheme.typography.labelSmall,
                        color = SavingsGreen,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}

@Composable
private fun PlatformPricePill(
    platform: Platform,
    priceInfo: PlatformPrice?,
    isLowest: Boolean,
    modifier: Modifier = Modifier
) {
    val bgColor = if (isLowest) platformBgColor(platform) else Color(0xFFF5F5F5)
    val borderColor = if (isLowest) platformColor(platform) else Color.Transparent

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(bgColor)
            .padding(horizontal = 8.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = platform.shortName,
                fontSize = 9.sp,
                color = if (isLowest) platformColor(platform) else TextSecondary,
                fontWeight = if (isLowest) FontWeight.Bold else FontWeight.Normal
            )
            Spacer(modifier = Modifier.height(2.dp))
            if (priceInfo?.isAvailable == true) {
                Text(
                    text = "₹${String.format("%.0f", priceInfo.price)}",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isLowest) platformColor(platform) else Color(0xFF212121)
                )
            } else {
                Text(
                    text = "N/A",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun SavingsBadge(percent: Int) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(Color(0xFFFFEBEE))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = "$percent% off",
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = SavingsRed
        )
    }
}
