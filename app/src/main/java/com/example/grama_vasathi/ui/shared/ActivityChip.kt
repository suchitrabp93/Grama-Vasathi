package com.example.grama_vasathi.ui.shared

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Agriculture
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.FilterVintage
import androidx.compose.material.icons.outlined.Hiking
import androidx.compose.material.icons.outlined.LocalFlorist
import androidx.compose.material.icons.outlined.NaturePeople
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

fun getActivityIcon(activity: String): ImageVector {
    return when (activity) {
        "Cow Milking" -> Icons.Outlined.Agriculture
        "Field Plowing" -> Icons.Outlined.Agriculture
        "Local Cooking" -> Icons.Outlined.Fastfood
        "Birdwatching" -> Icons.Outlined.Visibility
        "Bullock Cart Ride" -> Icons.Outlined.Hiking
        "Harvest Participation" -> Icons.Outlined.LocalFlorist
        "Village Market Visit" -> Icons.Outlined.ShoppingCart
        "Yoga at Sunrise" -> Icons.Outlined.SelfImprovement
        else -> Icons.Outlined.NaturePeople
    }
}

@Composable
fun ActivityChip(
    label: String,
    selected: Boolean = false,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
    showIcon: Boolean = true
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary.copy(alpha = 0.15f)
        else MaterialTheme.colorScheme.surfaceVariant,
        label = "chipBg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.outline,
        label = "chipBorder"
    )
    val contentColor by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary
        else MaterialTheme.colorScheme.onSurface,
        label = "chipContent"
    )

    Surface(
        onClick = { onClick?.invoke() },
        modifier = modifier,
        shape = RoundedCornerShape(50.dp),
        color = bgColor,
        border = BorderStroke(1.dp, borderColor),
        enabled = onClick != null
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (showIcon) {
                Icon(
                    imageVector = getActivityIcon(label),
                    contentDescription = label,
                    modifier = Modifier.size(20.dp),
                    tint = contentColor
                )
                Spacer(Modifier.width(6.dp))
            }
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = contentColor
            )
        }
    }
}
