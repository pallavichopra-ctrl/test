package com.grocery.compare.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DeliveryDining
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.grocery.compare.models.GroceryItem
import com.grocery.compare.models.Platform
import com.grocery.compare.models.PlatformPrice
import com.grocery.compare.ui.components.PlatformBadge
import com.grocery.compare.ui.components.platformBgColor
import com.grocery.compare.ui.components.platformColor
import com.grocery.compare.ui.theme.SavingsGreen
import com.grocery.compare.ui.theme.SavingsRed
import com.grocery.compare.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    item: GroceryItem,
    onBackClick: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(item.name, maxLines = 1) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Header card
            ItemHeaderCard(item = item)

            // Price comparison section
            Text(
                text = "Price Comparison",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            // Platform cards
            val sortedPrices = item.prices.sortedBy {
                if (it.isAvailable) it.price else Double.MAX_VALUE
            }
            sortedPrices.forEachIndexed { index, priceInfo ->
                PlatformPriceCard(
                    priceInfo = priceInfo,
                    rank = if (priceInfo.isAvailable) index + 1 else null,
                    isLowest = priceInfo.isAvailable && priceInfo.price == item.lowestPrice?.price,
                    lowestPrice = item.lowestPrice?.price
                )
            }

            // Summary card
            if (item.savingsAmount > 0) {
                SavingsSummaryCard(item = item)
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun ItemHeaderCard(item: GroceryItem) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.name,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = item.category,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider()
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                SummaryMetric(
                    label = "Best Price",
                    value = "₹${String.format("%.0f", item.lowestPrice?.price ?: 0.0)}",
                    valueColor = SavingsGreen
                )
                SummaryMetric(
                    label = "Highest Price",
                    value = "₹${String.format("%.0f", item.highestPrice?.price ?: 0.0)}",
                    valueColor = MaterialTheme.colorScheme.error
                )
                SummaryMetric(
                    label = "Max Savings",
                    value = "₹${String.format("%.0f", item.savingsAmount)}",
                    valueColor = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Composable
private fun SummaryMetric(label: String, value: String, valueColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = valueColor
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )
    }
}

@Composable
private fun PlatformPriceCard(
    priceInfo: PlatformPrice,
    rank: Int?,
    isLowest: Boolean,
    lowestPrice: Double?
) {
    val platformColor = platformColor(priceInfo.platform)
    val platformBg = platformBgColor(priceInfo.platform)
    val borderColor = if (isLowest) platformColor else Color(0xFFE0E0E0)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isLowest) 4.dp else 1.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isLowest) platformBg else Color.White
        ),
        border = androidx.compose.foundation.BorderStroke(
            width = if (isLowest) 2.dp else 1.dp,
            color = borderColor
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    PlatformBadge(platform = priceInfo.platform)
                    if (isLowest) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier
                                .clip(RoundedCornerShape(4.dp))
                                .background(SavingsGreen)
                                .padding(horizontal = 8.dp, vertical = 3.dp)
                        ) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = null,
                                tint = Color.White,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "Best Price",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                    rank?.let {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "#$it",
                            style = MaterialTheme.typography.labelMedium,
                            color = TextSecondary
                        )
                    }
                }

                if (!priceInfo.isAvailable) {
                    Text(
                        text = "Not Available",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                }
            }

            if (priceInfo.isAvailable) {
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Column {
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "₹${String.format("%.0f", priceInfo.price)}",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = platformColor
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "/ ${priceInfo.unit}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                        if (priceInfo.originalPrice > priceInfo.price) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "₹${String.format("%.0f", priceInfo.originalPrice)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary,
                                    textDecoration = TextDecoration.LineThrough
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${priceInfo.discountPercent}% off",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = SavingsRed,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Savings vs lowest price
                    if (!isLowest && lowestPrice != null) {
                        val extra = priceInfo.price - lowestPrice
                        if (extra > 0) {
                            Column(horizontalAlignment = Alignment.End) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Default.TrendingDown,
                                        contentDescription = null,
                                        tint = SavingsRed,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "₹${String.format("%.0f", extra)} more",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = SavingsRed,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                                Text(
                                    text = "than best price",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }

                if (priceInfo.deliveryTime.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.DeliveryDining,
                            contentDescription = null,
                            tint = SavingsGreen,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Delivery: ${priceInfo.deliveryTime}",
                            style = MaterialTheme.typography.bodySmall,
                            color = SavingsGreen
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SavingsSummaryCard(item: GroceryItem) {
    val bestPlatform = item.lowestPrice?.platform
    val worstPlatform = item.highestPrice?.platform

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFE8F5E9)
        )
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.LocalOffer,
                    contentDescription = null,
                    tint = SavingsGreen,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Smart Savings Tip",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = SavingsGreen
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = SavingsGreen,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Buy from ${bestPlatform?.displayName} to save ₹${
                        String.format("%.0f", item.savingsAmount)
                    } (${item.savingsPercent}%)",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFF1B5E20)
                )
            }

            if (worstPlatform != null && bestPlatform != worstPlatform) {
                Spacer(modifier = Modifier.height(6.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.TrendingDown,
                        contentDescription = null,
                        tint = SavingsRed,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Avoid ${worstPlatform.displayName} for this item",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color(0xFFB71C1C)
                    )
                }
            }
        }
    }
}
