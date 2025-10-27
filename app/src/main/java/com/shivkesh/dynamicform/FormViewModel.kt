package com.shivkesh.dynamicform

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FormViewModel : ViewModel() {

    private val _formItems = MutableStateFlow<MutableList<FormItem>>(mutableListOf())
    val formItems: StateFlow<MutableList<FormItem>> = _formItems.asStateFlow()

    init {
        // Load initial data from the DataSource
        _formItems.value = DataSource.formList
    }

    // Function to update a specific form item
    fun updateFormItem(position: Int, updatedItem: FormItem) {
        val currentItems = _formItems.value
        if (position >= 0 && position < currentItems.size) {
            currentItems[position] = updatedItem
            _formItems.value = currentItems // Trigger LiveData update
        }
    }

    fun submitForm(){

    }
}
