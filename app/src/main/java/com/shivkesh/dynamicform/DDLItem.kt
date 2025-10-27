package com.shivkesh.dynamicform

data class DDLItem(
    val id: Int,
    val name: String,
    val additionalInputRequired: Boolean = false,
    val inputType: String? = null // TEXT, NUMBER, DECIMAL, DATE, DATETIME
)