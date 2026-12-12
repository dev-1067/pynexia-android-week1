package com.devaansh.bmicalculator

import androidx.annotation.ColorRes
import androidx.annotation.StringRes

/**
 * The four WHO weight bands for adults, with the copy and colour used to
 * present each one.
 *
 * Keeping the thresholds here rather than inside the activity means the
 * classification rule lives in exactly one place.
 */
enum class BmiCategory(
    @StringRes val labelRes: Int,
    @StringRes val adviceRes: Int,
    @ColorRes val colorRes: Int
) {
    UNDERWEIGHT(R.string.category_underweight, R.string.advice_underweight, R.color.category_underweight),
    NORMAL(R.string.category_normal, R.string.advice_normal, R.color.category_normal),
    OVERWEIGHT(R.string.category_overweight, R.string.advice_overweight, R.color.category_overweight),
    OBESE(R.string.category_obese, R.string.advice_obese, R.color.category_obese);

    companion object {
        /** Maps a BMI value onto its band. Boundaries follow the WHO cut-offs. */
        fun of(bmi: Double): BmiCategory = when {
            bmi < 18.5 -> UNDERWEIGHT
            bmi < 25.0 -> NORMAL
            bmi < 30.0 -> OVERWEIGHT
            else -> OBESE
        }
    }
}
