package com.shivkesh.dynamicform

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.shivkesh.dynamicform.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var recyclerView: RecyclerView
    private lateinit var formAdapter: FormAdapter

    private val viewModel: FormViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        handleRecyclerView()

        binding.btnSubmit.setOnClickListener {
            viewModel.submitForm()
        }
    }

    @SuppressLint("NotifyDataSetChanged")
    private fun handleRecyclerView() {
        recyclerView = binding.recyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)

        lifecycleScope.launch {
            viewModel.formItems.collect { items ->
                if (::formAdapter.isInitialized) {
                    // The adapter already exists, so just notify it of the data change
                    formAdapter.notifyDataSetChanged()
                } else {
                    // This is the first time, so create and set the adapter
                    formAdapter = FormAdapter(items) { position, updatedItem ->
                        viewModel.updateFormItem(position, updatedItem)

                        // Auto-calculate age when DOB is selected
                        if (updatedItem is FormItem.DatePicker && updatedItem.id == 7) {
                            updatedItem.date?.let { dob ->
                                val age = calculateAge(dob)
                                val ageItemPosition =
                                    items.indexOfFirst { it is FormItem.TextInput && it.id == 6 }
                                if (ageItemPosition != -1) {
                                    val ageItem = items[ageItemPosition] as FormItem.TextInput
                                    viewModel.updateFormItem(
                                        ageItemPosition,
                                        ageItem.copy(value = age.toString())
                                    )
                                }
                            }
                        }
                    }
                    recyclerView.adapter = formAdapter
                }
            }
        }
    }

    private fun calculateAge(dob: String): Int {
        val dobParts = dob.split("/")
        if (dobParts.size != 3) return 0

        val day = dobParts[0].toInt()
        val month = dobParts[1].toInt()
        val year = dobParts[2].toInt()

        val dobCalendar = Calendar.getInstance()
        dobCalendar.set(year, month - 1, day)

        val today = Calendar.getInstance()

        var age = today.get(Calendar.YEAR) - dobCalendar.get(Calendar.YEAR)
        if (today.get(Calendar.DAY_OF_YEAR) < dobCalendar.get(Calendar.DAY_OF_YEAR)) {
            age--
        }

        return age
    }
}