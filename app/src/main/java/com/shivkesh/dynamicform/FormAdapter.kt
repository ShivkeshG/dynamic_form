package com.shivkesh.dynamicform

import android.app.DatePickerDialog
import android.content.Context
import android.text.Editable
import android.text.InputFilter
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.view.inputmethod.InputMethodManager
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class FormAdapter(
    private val items: List<FormItem>,
    private val onDataChanged: (position: Int, item: FormItem) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val VT_HEADER = 1
        private const val VT_TEXT_INPUT = 2
        private const val VT_RADIO_CHOICE = 3
        private const val VT_DATE_PICKER = 4
        private const val VT_MULTI_CHOICE = 5
        private const val VT_DROP_DOWN = 6
    }

    override fun getItemViewType(position: Int): Int {
        return when (items[position]) {
            is FormItem.Header -> VT_HEADER
            is FormItem.TextInput -> VT_TEXT_INPUT
            is FormItem.RadioChoice -> VT_RADIO_CHOICE
            is FormItem.DatePicker -> VT_DATE_PICKER
            is FormItem.MultiChoice -> VT_MULTI_CHOICE
            is FormItem.DropDown -> VT_DROP_DOWN
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            VT_HEADER -> HeaderViewHolder(
                inflater.inflate(
                    R.layout.form_item_header,
                    parent,
                    false
                )
            )

            VT_TEXT_INPUT -> TextInputViewHolder(
                inflater.inflate(
                    R.layout.form_item_text_input,
                    parent,
                    false
                )
            )

            VT_RADIO_CHOICE -> RadioChoiceViewHolder(
                inflater.inflate(
                    R.layout.form_item_radio_choice,
                    parent,
                    false
                )
            )

            VT_DATE_PICKER -> DatePickerViewHolder(
                inflater.inflate(
                    R.layout.form_item_date_picker,
                    parent,
                    false
                )
            )

            VT_MULTI_CHOICE -> MultiChoiceViewHolder(
                inflater.inflate(
                    R.layout.form_item_multi_choice,
                    parent,
                    false
                )
            )

            VT_DROP_DOWN -> DropDownViewHolder(
                inflater.inflate(
                    R.layout.form_item_dropdown,
                    parent,
                    false
                )
            )

            else -> throw IllegalArgumentException("Invalid view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = items[position]
        when (holder) {
            is HeaderViewHolder -> holder.bind(item as FormItem.Header)
            is TextInputViewHolder -> holder.bind(item as FormItem.TextInput) { updatedItem ->
                onDataChanged(position, updatedItem)
            }

            is RadioChoiceViewHolder -> holder.bind(item as FormItem.RadioChoice) { updatedItem ->
                onDataChanged(position, updatedItem)
            }

            is DatePickerViewHolder -> holder.bind(item as FormItem.DatePicker) { updatedItem ->
                onDataChanged(position, updatedItem)
            }

            is MultiChoiceViewHolder -> holder.bind(item as FormItem.MultiChoice) { updatedItem ->
                onDataChanged(position, updatedItem)
            }

            is DropDownViewHolder -> holder.bind(item as FormItem.DropDown) { updatedItem ->
                onDataChanged(position, updatedItem)
            }
        }
    }

    override fun getItemCount() = items.size

    class HeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.header_title)
        fun bind(item: FormItem.Header) {
            title.text = item.title
        }
    }

    class TextInputViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val label: TextView = itemView.findViewById(R.id.input_label)
        private val value: EditText = itemView.findViewById(R.id.input_value)
        private var textWatcher: TextWatcher? = null

        fun bind(item: FormItem.TextInput, onDataChanged: (FormItem.TextInput) -> Unit) {
            label.text = item.hint
            value.inputType = item.inputType
            item.lines?.let { value.setLines(it) }

            item.maxLength?.let {
                value.filters = arrayOf(InputFilter.LengthFilter(it))
            } ?: run {
                value.filters = arrayOf()
            }

            textWatcher?.let { value.removeTextChangedListener(it) }

            value.setText(item.value)

            textWatcher = object : TextWatcher {
                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (item.id == 6) { // Age of Pregnant Women
                        val age = s.toString().toIntOrNull()
                        if (age != null && (age < 15 || age > 60)) {
                            value.error = "Age must be between 15 and 60"
                        } else {
                            value.error = null
                        }
                    }
                    onDataChanged(item.copy(value = s.toString()))
                }
            }
            value.addTextChangedListener(textWatcher)

            value.setOnEditorActionListener { v, actionId, event ->
                if (actionId == EditorInfo.IME_ACTION_DONE ||
                    (event != null && event.keyCode == KeyEvent.KEYCODE_ENTER && event.action == KeyEvent.ACTION_DOWN)
                ) {
                    if (item.id == 6) { // Age of Pregnant Women
                        val age = value.text.toString().toIntOrNull()
                        if (age != null && (age < 15 || age > 60)) {
                            Toast.makeText(
                                itemView.context,
                                "Age must be between 15 and 60",
                                Toast.LENGTH_SHORT
                            ).show()
                            return@setOnEditorActionListener true
                        }
                    }

                    val imm =
                        itemView.context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
                    imm.hideSoftInputFromWindow(v.windowToken, 0)
                    v.clearFocus()
                    true
                } else {
                    false
                }
            }
        }
    }

    class RadioChoiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.choice_title)
        private val options: RadioGroup = itemView.findViewById(R.id.choice_options)

        fun bind(item: FormItem.RadioChoice, onDataChanged: (FormItem.RadioChoice) -> Unit) {
            title.text = item.title
            options.removeAllViews()

            item.options.forEach { option ->
                val radioButton = RadioButton(itemView.context)
                radioButton.id = option.id
                radioButton.text = option.name
                radioButton.isChecked = item.selectedId == option.id
                radioButton.setOnCheckedChangeListener { _, isChecked ->
                    if (isChecked) {
                        onDataChanged(item.copy(selectedId = option.id))
                    }
                }
                options.addView(radioButton)
            }
        }
    }

    class DatePickerViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.date_picker_title)
        private val value: TextView = itemView.findViewById(R.id.date_picker_value)

        fun bind(item: FormItem.DatePicker, onDataChanged: (FormItem.DatePicker) -> Unit) {
            title.text = item.title
            value.text = if (item.date.isNullOrEmpty()) "Select Date" else item.date

            value.setOnClickListener {
                val context = itemView.context
                val datePickerDialog = DatePickerDialog(context)
                datePickerDialog.setOnDateSetListener { _, year, month, dayOfMonth ->
                    val selectedDate = "$dayOfMonth/${month + 1}/$year"
                    value.text = selectedDate
                    onDataChanged(item.copy(date = selectedDate))
                }
                datePickerDialog.show()
            }
        }
    }

    class MultiChoiceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.multi_choice_title)
        private val optionsContainer: LinearLayout =
            itemView.findViewById(R.id.multi_choice_options)

        fun bind(item: FormItem.MultiChoice, onDataChanged: (FormItem.MultiChoice) -> Unit) {
            title.text = item.title
            optionsContainer.removeAllViews()

            item.options.forEach { option ->
                val checkBox = CheckBox(itemView.context).apply {
                    id = option.id
                    text = option.name
                    isChecked = item.selectedIds.contains(option.id)

                    setOnCheckedChangeListener { _, isChecked ->
                        if (isChecked) {
                            item.selectedIds.add(option.id)
                        } else {
                            item.selectedIds.remove(option.id)
                        }
                        onDataChanged(item)
                    }
                }
                optionsContainer.addView(checkBox)
            }
        }
    }

    class DropDownViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.dropdown_title)
        private val spinner: Spinner = itemView.findViewById(R.id.dropdown_spinner)

        fun bind(item: FormItem.DropDown, onDataChanged: (FormItem.DropDown) -> Unit) {
            title.text = item.title

            val adapter =
                ArrayAdapter(itemView.context, R.layout.spinner_item, item.options.map { it.name })
            adapter.setDropDownViewResource(R.layout.spinner_item)
            spinner.adapter = adapter

            item.selectedId?.let {
                val selectedPosition = item.options.indexOfFirst { option -> option.id == it }
                if (selectedPosition != -1) {
                    spinner.setSelection(selectedPosition)
                }
            }

            spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>?, view: View?,
                    position: Int,
                    id: Long
                ) {
                    val selectedOption = item.options[position]
                    if (item.selectedId != selectedOption.id) {
                        onDataChanged(item.copy(selectedId = selectedOption.id))
                    }
                }

                override fun onNothingSelected(parent: AdapterView<*>?) {}
            }
        }
    }
}
