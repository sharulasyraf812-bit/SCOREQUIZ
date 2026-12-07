package com.example.scorequiz

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView
import com.google.android.material.switchmaterial.SwitchMaterial
import com.google.android.material.textfield.TextInputEditText
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class CalculatorFragment : Fragment() {

    private var latestSummaryToShare: String = ""
    private var latestRecordToSave: String = ""

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_calculator, container, false)

        val scrollView = view.findViewById<ScrollView>(R.id.scrollViewCalc)
        val etSubject = view.findViewById<TextInputEditText>(R.id.etSubjectName)
        val etObtained = view.findViewById<TextInputEditText>(R.id.etObtainedMarks)
        val etTotal = view.findViewById<TextInputEditText>(R.id.etTotalMarks)
        val rbCore = view.findViewById<RadioButton>(R.id.rbCore)
        val switchBonus = view.findViewById<SwitchMaterial>(R.id.switchBonus)
        val btnCalculate = view.findViewById<Button>(R.id.btnCalculate)

        val cardResult = view.findViewById<MaterialCardView>(R.id.cardResult)
        val tvPercentage = view.findViewById<TextView>(R.id.tvOutputPercentage)
        val tvGrade = view.findViewById<TextView>(R.id.tvOutputGrade)
        val tvStatus = view.findViewById<TextView>(R.id.tvOutputStatus)
        val btnSave = view.findViewById<Button>(R.id.btnSave)
        val btnShare = view.findViewById<Button>(R.id.btnShare)

        btnCalculate.setOnClickListener {
            val subjectName = etSubject.text.toString().trim()
            val obtainedStr = etObtained.text.toString().trim()
            val totalStr = etTotal.text.toString().trim()

            // INPUT VALIDATION
            if (subjectName.isEmpty()) {
                etSubject.error = "Please enter the subject or quiz title."
                etSubject.requestFocus()
                return@setOnClickListener
            }

            if (obtainedStr.isEmpty()) {
                etObtained.error = "Please enter the marks obtained."
                etObtained.requestFocus()
                return@setOnClickListener
            }

            if (totalStr.isEmpty()) {
                etTotal.error = "Please enter the total full marks."
                etTotal.requestFocus()
                return@setOnClickListener
            }

            val obtained = obtainedStr.toDoubleOrNull()
            val total = totalStr.toDoubleOrNull()

            if (obtained == null || total == null) {
                Toast.makeText(requireContext(), "Invalid numeric format.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (total <= 0 || total > 1000) {
                etTotal.error = "Total marks must be between 1 and 1000."
                etTotal.requestFocus()
                return@setOnClickListener
            }

            if (obtained < 0 || obtained > total) {
                etObtained.error = "Obtained marks must be between 0 and $total."
                etObtained.requestFocus()
                return@setOnClickListener
            }

            // RULE 1: Calculate percentage & optional +2% attendance bonus (capped at 100%)
            var percentage = (obtained / total) * 100.0
            if (switchBonus.isChecked) {
                percentage = minOf(100.0, percentage + 2.0)
            }

            // RULE 2: Determine Letter Grade
            val grade = when {
                percentage >= 80.0 -> "A (Distinction)"
                percentage >= 65.0 -> "B (Merit)"
                percentage >= 50.0 -> "C (Pass)"
                percentage >= 40.0 -> "D (Conditional Pass)"
                else -> "F (Fail)"
            }

            // RULE 3: Check Pass/Fail threshold based on Subject Category (Core 50% vs Elective 40%)
            val passThreshold = if (rbCore.isChecked) 50.0 else 40.0
            val categoryLabel = if (rbCore.isChecked) "Core" else "Elective"
            val isPassed = percentage >= passThreshold

            val statusText: String
            if (isPassed) {
                statusText = "PASSED ($categoryLabel - Minimum ${passThreshold.toInt()}%)"
                tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_pass))
            } else {
                val deficit = passThreshold - percentage
                statusText = String.format(
                    Locale.US,
                    "FAILED ($categoryLabel - Need %.1f%% more to pass)",
                    deficit
                )
                tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_fail))
            }

            // Display 3 Outputs
            val formattedPercent = String.format(Locale.US, "%.1f%%", percentage)
            tvPercentage.text = "Percentage: $formattedPercent"
            tvGrade.text = "Grade: $grade"
            tvStatus.text = "Status: $statusText"
            cardResult.visibility = View.VISIBLE

            // Auto-scroll to bottom so Save & Share buttons are visible
            scrollView.post {
                scrollView.fullScroll(View.FOCUS_DOWN)
            }

            // Prepare strings for Local Storage and Share Intent
            val timestamp = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale.getDefault()).format(Date())
            latestRecordToSave = """
                Subject: $subjectName ($categoryLabel)
                Score: $obtained / $total
                Percentage: $formattedPercent
                Grade: $grade
                Status: $statusText
                Saved On: $timestamp
            """.trimIndent()

            latestSummaryToShare = "Assessment Result for $subjectName: $formattedPercent (Grade $grade) - $statusText. Calculated via SCOREQUIZ."
        }

        // Save multiple records to SharedPreferences
        btnSave.setOnClickListener {
            if (latestRecordToSave.isNotEmpty()) {
                val prefs = requireActivity().getSharedPreferences("ScoreQuizPrefs", Context.MODE_PRIVATE)
                val existingHistory = prefs.getString("ALL_RESULTS", "") ?: ""

                // Tambah rekod baharu di bahagian paling atas menggunakan pemisah "###"
                val updatedHistory = if (existingHistory.isEmpty()) {
                    latestRecordToSave
                } else {
                    "$latestRecordToSave###$existingHistory"
                }

                prefs.edit().putString("ALL_RESULTS", updatedHistory).apply()
                Toast.makeText(requireContext(), "Result added to Saved Results!", Toast.LENGTH_SHORT).show()
            }
        }

        // Share via Android Share Intent
        btnShare.setOnClickListener {
            if (latestSummaryToShare.isNotEmpty()) {
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_SUBJECT, "SCOREQUIZ Assessment Result")
                    putExtra(Intent.EXTRA_TEXT, latestSummaryToShare)
                }
                startActivity(Intent.createChooser(shareIntent, "Share result via"))
            }
        }

        return view
    }
}