package com.azizkhodja.transportapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.azizkhodja.transportapp.ui.theme.AccentYellow
import com.azizkhodja.transportapp.ui.theme.CardBlue
import com.azizkhodja.transportapp.ui.theme.DarkNavy
import com.azizkhodja.transportapp.ui.theme.TextPrimary

private data class TypeOption(val id: String, val label: String)

private val typeOptions = listOf(
    TypeOption("all", "Hammasi"),
    TypeOption("bus", "Avtobus"),
    TypeOption("metro", "Metro"),
    TypeOption("taxi", "Taksi"),
    TypeOption("train", "Poezd")
)

@Composable
fun TypeFilterChips(
    selected: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(typeOptions) { option ->
            val isSelected = option.id == selected
            FilterChip(
                selected = isSelected,
                onClick = { onSelect(option.id) },
                label = { Text(option.label) },
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = CardBlue,
                    labelColor = TextPrimary,
                    selectedContainerColor = AccentYellow,
                    selectedLabelColor = DarkNavy
                )
            )
        }
    }
}
