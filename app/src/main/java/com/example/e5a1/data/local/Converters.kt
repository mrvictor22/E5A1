package com.example.e5a1.data.local

import androidx.room.TypeConverter
import com.example.e5a1.data.model.ExpenseCategory

class Converters {
    @TypeConverter
    fun fromCategory(category: ExpenseCategory): String = category.name

    @TypeConverter
    fun toCategory(value: String): ExpenseCategory = ExpenseCategory.valueOf(value)
}
