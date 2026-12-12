package com.devaansh.bmicalculator

import android.os.Bundle
import android.view.inputmethod.InputMethodManager
import androidx.annotation.StringRes
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.getSystemService
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import com.devaansh.bmicalculator.databinding.ActivityMainBinding
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import java.util.Locale

/**
 * Takes a height in centimetres and a weight in kilograms, validates both,
 * and shows the resulting BMI together with its WHO category.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonCalculate.setOnClickListener { calculate() }
        binding.buttonReset.setOnClickListener { reset() }

        // Clear a field's error as soon as the user starts correcting it,
        // instead of leaving the red text there until the next submit.
        binding.inputHeight.doAfterTextChanged { binding.layoutHeight.error = null }
        binding.inputWeight.doAfterTextChanged { binding.layoutWeight.error = null }
    }

    private fun calculate() {
        // Both fields are read before the early return so that two empty
        // inputs show two errors, not just the first one.
        val heightCm = readMeasurement(
            binding.layoutHeight, binding.inputHeight,
            MIN_HEIGHT_CM, MAX_HEIGHT_CM, R.string.error_height_range
        )
        val weightKg = readMeasurement(
            binding.layoutWeight, binding.inputWeight,
            MIN_WEIGHT_KG, MAX_WEIGHT_KG, R.string.error_weight_range
        )
        if (heightCm == null || weightKg == null) {
            binding.cardResult.isVisible = false
            return
        }

        hideKeyboard()

        val heightM = heightCm / 100.0
        val bmi = weightKg / (heightM * heightM)
        showResult(bmi)
    }

    /**
     * Reads one numeric field.
     *
     * @return the value, or null if the field was empty, not a number, or
     *         outside the plausible range. The error is written onto the
     *         [TextInputLayout] in every failing case.
     */
    private fun readMeasurement(
        layout: TextInputLayout,
        field: TextInputEditText,
        min: Double,
        max: Double,
        @StringRes rangeErrorRes: Int
    ): Double? {
        val raw = field.text?.toString()?.trim().orEmpty()

        if (raw.isEmpty()) {
            layout.error = getString(R.string.error_required)
            return null
        }

        val value = raw.toDoubleOrNull()
        if (value == null || value < min || value > max) {
            layout.error = getString(rangeErrorRes, min.toInt(), max.toInt())
            return null
        }

        layout.error = null
        return value
    }

    private fun showResult(bmi: Double) {
        val category = BmiCategory.of(bmi)
        val color = ContextCompat.getColor(this, category.colorRes)

        binding.textBmiValue.text = String.format(Locale.getDefault(), "%.1f", bmi)
        binding.textBmiValue.setTextColor(color)
        binding.textCategory.setText(category.labelRes)
        binding.textCategory.setTextColor(color)
        binding.textAdvice.setText(category.adviceRes)
        binding.cardResult.strokeColor = color
        binding.cardResult.isVisible = true
    }

    private fun reset() {
        binding.inputHeight.text = null
        binding.inputWeight.text = null
        binding.layoutHeight.error = null
        binding.layoutWeight.error = null
        binding.cardResult.isVisible = false
        binding.inputHeight.requestFocus()
    }

    private fun hideKeyboard() {
        val view = currentFocus ?: return
        getSystemService<InputMethodManager>()
            ?.hideSoftInputFromWindow(view.windowToken, 0)
        view.clearFocus()
    }

    private companion object {
        // Wide enough to accept any real adult, narrow enough to catch a
        // weight typed into the height box.
        const val MIN_HEIGHT_CM = 50.0
        const val MAX_HEIGHT_CM = 260.0
        const val MIN_WEIGHT_KG = 10.0
        const val MAX_WEIGHT_KG = 400.0
    }
}
