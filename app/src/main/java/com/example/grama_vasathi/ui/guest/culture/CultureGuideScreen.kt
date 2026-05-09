package com.example.grama_vasathi.ui.guest.culture

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.CardGiftcard
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Checkroom
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Sanitizer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

data class CultureTipData(
    val id: Int,
    val title: String,
    val icon: ImageVector,
    val tips: List<String>
)

@Composable
fun CultureGuideScreen() {
    val tips = remember { getCulturalTips() }
    val pagerState = rememberPagerState(pageCount = { tips.size })

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(top = 16.dp)
    ) {
        Text(
            text = "Cultural Guide",
            style = MaterialTheme.typography.headlineLarge,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Tips for a respectful and enriching visit",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
            modifier = Modifier.padding(horizontal = 24.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 32.dp),
            pageSpacing = 16.dp,
            modifier = Modifier.weight(1f)
        ) { page ->
            CulturalTipCard(tip = tips[page])
        }

        // Dots indicator
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            tips.indices.forEach { index ->
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (index == pagerState.currentPage) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (index == pagerState.currentPage)
                                MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline
                        )
                )
            }
        }
    }
}

@Composable
private fun CulturalTipCard(tip: CultureTipData) {
    Card(
        modifier = Modifier.fillMaxSize(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Icon in a circular background
            Box(
                modifier = Modifier
                    .size(72.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = tip.icon,
                    contentDescription = tip.title,
                    modifier = Modifier.size(36.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = tip.title,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontWeight = FontWeight.Bold
                ),
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(24.dp))

            tip.tips.forEach { tipText ->
                Text(
                    text = "• $tipText",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                )
            }
        }
    }
}

private fun getCulturalTips(): List<CultureTipData> = listOf(
    CultureTipData(
        id = 1,
        title = "How to Greet Locals",
        icon = Icons.Default.Handshake,
        tips = listOf(
            "Greet with folded hands and say 'Namaskara' — it shows respect",
            "Address elders as 'Sir/Madam' or use respectful terms",
            "A warm smile goes a long way in rural communities"
        )
    ),
    CultureTipData(
        id = 2,
        title = "What to Wear",
        icon = Icons.Default.Checkroom,
        tips = listOf(
            "Wear modest, comfortable clothing that covers shoulders and knees",
            "Cotton and linen fabrics work best in rural Karnataka's climate",
            "Carry a light shawl or dupatta for temple visits"
        )
    ),
    CultureTipData(
        id = 3,
        title = "Table Manners",
        icon = Icons.Default.Restaurant,
        tips = listOf(
            "Meals are traditionally eaten with the right hand on a banana leaf",
            "Wait for the host to invite you before starting your meal",
            "Finishing all food on your plate is considered respectful"
        )
    ),
    CultureTipData(
        id = 4,
        title = "Footwear Etiquette",
        icon = Icons.Default.Sanitizer,
        tips = listOf(
            "Always remove footwear before entering homes and temples",
            "Leave shoes at the designated area near the entrance",
            "Carry slip-on shoes for easy removal"
        )
    ),
    CultureTipData(
        id = 5,
        title = "Temple Visit Rules",
        icon = Icons.Default.Place,
        tips = listOf(
            "Dress modestly — cover shoulders and knees before entering",
            "Follow the clockwise path (pradakshina) around the sanctum",
            "Photography may be restricted — always ask permission first"
        )
    ),
    CultureTipData(
        id = 6,
        title = "Language Basics",
        icon = Icons.Default.ChatBubble,
        tips = listOf(
            "'Namaskara' = Hello, 'Dhanyavada' = Thank you",
            "'Hau' = Yes, 'Illa' = No, 'Yeshtu?' = How much?",
            "Locals appreciate any attempt to speak their language"
        )
    ),
    CultureTipData(
        id = 7,
        title = "Gift Giving",
        icon = Icons.Default.CardGiftcard,
        tips = listOf(
            "Bring sweets, fruits, or school supplies as gifts for the host family",
            "Avoid leather items as gifts — many families are vegetarian",
            "Present gifts with both hands as a sign of respect"
        )
    ),
    CultureTipData(
        id = 8,
        title = "Photography Rules",
        icon = Icons.Default.CameraAlt,
        tips = listOf(
            "Always ask permission before photographing people, especially women",
            "Avoid photographing religious ceremonies without explicit consent",
            "Share copies of photos with your hosts — they love keepsakes"
        )
    )
)
