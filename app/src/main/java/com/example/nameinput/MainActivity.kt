package com.example.nameinput

import android.graphics.Color
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.constraintlayout.widget.ConstraintLayout.LayoutParams

class MainActivity : AppCompatActivity() {

    private lateinit var etFirstName: EditText
    private lateinit var etLastName: EditText
    private lateinit var genderGroup: RadioGroup
    private lateinit var etBirthday: EditText
    private lateinit var btnSelect: Button
    private lateinit var calendarView: CalendarView
    private lateinit var etAddress: EditText
    private lateinit var etEmail: EditText
    private lateinit var cbTerms: CheckBox
    private lateinit var btnRegister: Button

    private var isCalendarVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.layout)

        // Ánh xạ view
        etFirstName = findViewById(R.id.etFirstName)
        etLastName = findViewById(R.id.etLastName)
        genderGroup = findViewById(R.id.genderGroup)
        etBirthday = findViewById(R.id.etBirthday)
        btnSelect = findViewById(R.id.btnSelect)
        etAddress = findViewById(R.id.etAddress)
        etEmail = findViewById(R.id.etEmail)
        cbTerms = findViewById(R.id.cbTerms)
        btnRegister = findViewById(R.id.btnRegister)

        // --- Thêm CalendarView động ---
        val layout = findViewById<ConstraintLayout>(R.id.main)
        calendarView = CalendarView(this).apply {
            visibility = View.GONE
            setBackgroundColor(Color.WHITE)
            elevation = 10f
        }

        // CalendarView ngay dưới ô nhập ngày sinh
        val params = LayoutParams(
            LayoutParams.MATCH_PARENT,
            600
        ).apply {
            topToBottom = R.id.etBirthday
            startToStart = R.id.main
            endToEnd = R.id.main
        }
        layout.addView(calendarView, params)

        // ẩn/hiện CalendarView
        btnSelect.setOnClickListener {
            isCalendarVisible = !isCalendarVisible
            calendarView.visibility = if (isCalendarVisible) View.VISIBLE else View.GONE
        }

        // Khi chọn ngày cập nhật
        calendarView.setOnDateChangeListener { _, year, month, dayOfMonth ->
            val date = "%02d/%02d/%d".format(dayOfMonth, month + 1, year)
            etBirthday.setText(date)
            calendarView.visibility = View.GONE
            isCalendarVisible = false
        }

        // Nút Register: kiểm tra dữ liệu
        btnRegister.setOnClickListener {
            validateForm()
        }
    }

    private fun validateForm() {
        var valid = true

        fun checkEmpty(editText: EditText): Boolean {
            val isEmpty = editText.text.toString().trim().isEmpty()

            if (isEmpty) {
                editText.background.setTint(Color.parseColor("#FF4444")) // đỏ
            } else {
                editText.background.setTintList(null)
            }

            return !isEmpty
        }
        
        valid = checkEmpty(etFirstName) && valid
        valid = checkEmpty(etLastName) && valid
        valid = checkEmpty(etBirthday) && valid
        valid = checkEmpty(etAddress) && valid
        valid = checkEmpty(etEmail) && valid

        if (genderGroup.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Please select gender", Toast.LENGTH_SHORT).show()
            valid = false
        }

        if (!cbTerms.isChecked) {
            Toast.makeText(this, "You must agree to the terms", Toast.LENGTH_SHORT).show()
            valid = false
        }

        if (valid) {
            Toast.makeText(this, "Registration successful!", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
        }
    }
}
