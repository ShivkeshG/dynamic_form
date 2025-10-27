package com.shivkesh.dynamicform

sealed class FormItem {
    data class Header(val title: String) : FormItem()
    data class TextInput(
        val id: Int,
        val hint: String,
        var value: String? = null,
        val inputType: Int,
        val maxLength: Int? = null,
        val required: Boolean = true,
        val lines: Int? = null
    ) : FormItem()

    data class RadioChoice(
        val id: Int,
        val title: String,
        val options: List<DDLItem>,
        var selectedId: Int? = null,
        val required: Boolean = true
    ) : FormItem()

    data class DatePicker(
        val id: Int,
        val title: String,
        var date: String? = null,
        val required: Boolean = true
    ) : FormItem()

    data class MultiChoice(
        val id: Int,
        val title: String,
        val options: List<DDLItem>,
        val selectedIds: MutableSet<Int> = mutableSetOf(),
        val required: Boolean = true
    ) : FormItem()

    data class DropDown(
        val id: Int,
        val title: String,
        val options: List<DDLItem>,
        var selectedId: Int? = null,
        val required: Boolean = true
    ) : FormItem()
}