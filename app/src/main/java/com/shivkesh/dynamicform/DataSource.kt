package com.shivkesh.dynamicform

import android.text.InputType

object DataSource {
    val formList = mutableListOf(
        FormItem.Header("Basic Information"),
        FormItem.DatePicker(1, "Registration Date"),
        FormItem.TextInput(2, "OPD No", inputType = InputType.TYPE_CLASS_NUMBER),
        FormItem.TextInput(3, "ARM No", inputType = InputType.TYPE_CLASS_NUMBER),
        FormItem.TextInput(4, "RCH No", inputType = InputType.TYPE_CLASS_NUMBER),
        FormItem.TextInput(5, "Name of Pregnant Women", inputType = InputType.TYPE_CLASS_TEXT),
        FormItem.TextInput(6, "Age of Pregnant Women", inputType = InputType.TYPE_CLASS_NUMBER, maxLength = 2),
        FormItem.DatePicker(7, "Date of Birth"),
        FormItem.TextInput(8, "Mobile Number", inputType = InputType.TYPE_CLASS_NUMBER, maxLength = 10),
        FormItem.DropDown(
            9,
            "Phone Ownership",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Women herself"),
                DDLItem(2, "Husband"),
                DDLItem(3, "Relative"),
                DDLItem(4, "Others", true, "TEXT"),
            )
        ),
        FormItem.TextInput(10, "Alternate Phone Number", inputType = InputType.TYPE_CLASS_NUMBER, maxLength = 10),
        FormItem.DropDown(
            11,
            "Alternate Phone Ownership",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Women herself"),
                DDLItem(2, "Husband"),
                DDLItem(3, "Relative"),
                DDLItem(4, "Others", true, "TEXT"),
            )
        ),
        FormItem.RadioChoice(
            12,
            "WhatsApp Available",
            options = listOf(
                DDLItem(1, "Yes"),
                DDLItem(2, "No"),
            )
        ),
        FormItem.TextInput(13, "Residence Address", inputType = InputType.TYPE_CLASS_TEXT, lines = 4),
        FormItem.TextInput(14, "Pincode", inputType = InputType.TYPE_CLASS_NUMBER, maxLength = 6),
        FormItem.DropDown(
            15,
            "Native Address",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Maharashtra"),
                DDLItem(2, "Bihar"),
                DDLItem(3, "Gujarat"),
                DDLItem(4, "Rajasthan"),
                DDLItem(5, "Others"),
            )
        ),
        FormItem.DropDown(
            16,
            "Religion",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Hindu"),
                DDLItem(2, "Muslim"),
                DDLItem(3, "Christian"),
                DDLItem(4, "Sikh"),
                DDLItem(5, "Jain"),
                DDLItem(6, "Buddhist"),
            )
        ),
        FormItem.DropDown(
            17,
            "Occupation of Pregnant Women",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Homemaker"),
                DDLItem(2, "Daily Wage Worker (construction, factory, street vendor)"),
                DDLItem(3, "Informal Worker (domestic worker, caregiver, home based work)"),
                DDLItem(4, "Salaried Worker (government, private company, hospital, teacher)"),
                DDLItem(5, "Agricultural Worker"),
                DDLItem(6, "Student"),
                DDLItem(7, "Self Employed (tailor, beauty parlour, small shop owner)"),
                DDLItem(8, "Others"),
            )
        ),
        FormItem.DropDown(
            18,
            "Religion",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "UnEmployed"),
                DDLItem(2, "Daily Wage Worker (construction, factory, street vendor)"),
                DDLItem(3, "Informal Worker (domestic worker, caregiver, home based work)"),
                DDLItem(4, "Salaried Worker (government, private company, hospital, teacher)"),
                DDLItem(5, "Agricultural Worker"),
                DDLItem(6, "Student"),
                DDLItem(7, "Self Employed (tailor, beauty parlour, small shop owner)"),
                DDLItem(8, "Others")
            )
        ),
        FormItem.DropDown(
            19,
            "Nuclear family or extended(joint) family",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Nuclear"),
                DDLItem(2, "Joint")
            )
        ),
        FormItem.DropDown(
            20,
            "When did you move to Mumbai?",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "Native"),
                DDLItem(2, "0-2 years"),
                DDLItem(3, "3-5 years"),
                DDLItem(4, "5-10 years"),
                DDLItem(5, "10+ years"),
                DDLItem(6, "Temporary"),
            )
        ),
        FormItem.DropDown(
            21,
            "Education",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "1-5th std"),
                DDLItem(2, "6-9th std"),
                DDLItem(3, "10th Pass"),
                DDLItem(4, "12th Pass"),
                DDLItem(5, "Graduate"),
                DDLItem(6, "Post Graduate"),
                DDLItem(7, "Illiterate")
            )
        ),
        FormItem.DropDown(
            22,
            "Monthly household income",
            options = listOf(
                DDLItem(0, "Select"),
                DDLItem(1, "0-5000"),
                DDLItem(2, "5001-10000"),
                DDLItem(3, "10001-15000"),
                DDLItem(4, "15001-20000"),
                DDLItem(5, "20001-25000"),
                DDLItem(6, "25001-30000"),
                DDLItem(7, "30000-999999"),

                )
        ),
        FormItem.TextInput(23, "Haemoglobin", inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL, maxLength = 5),
        FormItem.MultiChoice(
            24,
            "High Risk Conditions",
            options = listOf(
                DDLItem(0, "Anemia"),
                DDLItem(1, "Hypertension"),
                DDLItem(2, "Diabetes"),
                DDLItem(3, "Hypothyroidism"),
                DDLItem(4, "Prev LSCS"),
                DDLItem(5, "Bad Obstetric History"),
                DDLItem(6, "Previous Preterm Delivery"),
                DDLItem(7, "Rh Negative"),
                DDLItem(8, "Epilepsy / Fits"),
                DDLItem(9, "Asthama"),
                DDLItem(10, "Placenta Previa"),
                DDLItem(11, "TB"),
                DDLItem(12, "HIV"),
                DDLItem(13, "STI"),
                DDLItem(14, "Heart Disease"),
                DDLItem(15, "Age"),
                DDLItem(16, "Height"),
                DDLItem(17, "Hepatitis"),
                DDLItem(18, "Twins"),
                DDLItem(19, "Triplets"),
                DDLItem(20, "Others", true, "TEXT"),
            )
        ),
    )
}
