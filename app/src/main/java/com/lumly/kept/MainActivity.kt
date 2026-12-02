package com.lumly.kept

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.lumly.kept.ui.theme.CategoryEntertainment
import com.lumly.kept.ui.theme.CategoryFood
import com.lumly.kept.ui.theme.CategoryHousing
import com.lumly.kept.ui.theme.CategorySalary
import com.lumly.kept.ui.theme.CategorySavings
import com.lumly.kept.ui.theme.CategoryShopping
import com.lumly.kept.ui.theme.CategoryTransport
import com.lumly.kept.ui.theme.EmeraldMintPrimary
import com.lumly.kept.ui.theme.EmeraldTealLight
import com.lumly.kept.ui.theme.ExpenseRedDark
import com.lumly.kept.ui.theme.ExpenseRedLight
import com.lumly.kept.ui.theme.IncomeGreenDark
import com.lumly.kept.ui.theme.IncomeGreenLight
import com.lumly.kept.ui.theme.KeptTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KeptTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ThemeShowcaseScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ThemeShowcaseScreen(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Kept Design Theme",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = "Ganan Money Management Tokens",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Brand & Primary
            SectionHeader(title = "Brand & Financial Status Colors")
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                ColorBadge(name = "Primary", color = MaterialTheme.colorScheme.primary, modifier = Modifier.weight(1f))
                ColorBadge(name = "Income", color = IncomeGreenLight, modifier = Modifier.weight(1f))
                ColorBadge(name = "Expense", color = ExpenseRedLight, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Category Accents
            SectionHeader(title = "Category Color Palette")
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryPill(name = "Food", color = CategoryFood)
                CategoryPill(name = "Shopping", color = CategoryShopping)
                CategoryPill(name = "Housing", color = CategoryHousing)
                CategoryPill(name = "Transport", color = CategoryTransport)
                CategoryPill(name = "Entertainment", color = CategoryEntertainment)
                CategoryPill(name = "Salary", color = CategorySalary)
                CategoryPill(name = "Savings", color = CategorySavings)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Typography Showcase Card
            SectionHeader(title = "Typography Scale")
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = "Display Large ($4,250.00)", style = MaterialTheme.typography.displayLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Headline Large: Monthly Report", style = MaterialTheme.typography.headlineLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Title Medium: Recent Transactions", style = MaterialTheme.typography.titleMedium)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Body Large: Groceries & Supermarket", style = MaterialTheme.typography.bodyLarge)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = "Label Small: •••• 4829 Visa Card", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
fun SectionHeader(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onBackground,
        modifier = Modifier.padding(bottom = 10.dp)
    )
}

@Composable
fun ColorBadge(name: String, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = color)
    ) {
        Box(
            modifier = Modifier.padding(14.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}

@Composable
fun CategoryPill(name: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = color.copy(alpha = 0.15f)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(10.dp)
                    .background(color, CircleShape)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = name,
                style = MaterialTheme.typography.labelMedium,
                color = color,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Preview(showBackground = true, name = "Light Mode")
@Composable
fun ThemeShowcasePreviewLight() {
    KeptTheme(darkTheme = false) {
        ThemeShowcaseScreen()
    }
}

@Preview(showBackground = true, name = "Dark Mode")
@Composable
fun ThemeShowcasePreviewDark() {
    KeptTheme(darkTheme = true) {
        ThemeShowcaseScreen()
    }
}
