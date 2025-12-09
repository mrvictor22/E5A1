package com.example.e5a1.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import com.example.e5a1.data.model.ExpenseCategory

@Composable
fun CategoryChip(
    category: ExpenseCategory,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = {
            Text("${category.icon} ${category.displayName}")
        }
    )
}
