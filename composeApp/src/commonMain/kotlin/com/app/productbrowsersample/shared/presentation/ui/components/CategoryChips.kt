package com.app.productbrowsersample.shared.presentation.ui.components

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.app.productbrowsersample.shared.domain.repository.Category

/** Minimum height so the category row doesn't collapse before categories load. */
private val MinChipsHeight = 48.dp

@Composable
fun CategoryChips(
    categories: List<Category>,
    selectedSlug: String?,
    onCategorySelected: (String?) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .heightIn(min = MinChipsHeight)
            .padding(vertical = 4.dp),
    ) {
        if (categories.isEmpty()) {
            Box(
                modifier = Modifier
                    .height(MinChipsHeight)
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator(modifier = Modifier.padding(8.dp))
            }
        } else {
            val scrollState = rememberScrollState()
            Row(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .horizontalScroll(scrollState),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                FilterChip(
                    selected = selectedSlug == null,
                    onClick = { onCategorySelected(null) },
                    label = { Text("All") },
                )
                categories.forEach { category ->
                    FilterChip(
                        selected = selectedSlug == category.slug,
                        onClick = { onCategorySelected(category.slug) },
                        label = { Text(category.name) },
                    )
                }
            }
        }
    }
}
