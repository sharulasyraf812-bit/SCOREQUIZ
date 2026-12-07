package com.example.scorequiz

import android.content.Context
import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.card.MaterialCardView

class HistoryFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_history, container, false)

        val tvHistoryTitle = view.findViewById<TextView>(R.id.tvHistoryTitle)
        val tvEmptyState = view.findViewById<TextView>(R.id.tvEmptyState)
        val llHistoryContainer = view.findViewById<LinearLayout>(R.id.llHistoryContainer)
        val btnClearHistory = view.findViewById<Button>(R.id.btnClearHistory)

        val prefs = requireActivity().getSharedPreferences("ScoreQuizPrefs", Context.MODE_PRIVATE)
        val allRecordsRaw = prefs.getString("ALL_RESULTS", "") ?: ""

        if (allRecordsRaw.isNotEmpty()) {
            val recordsList = allRecordsRaw.split("###").filter { it.isNotBlank() }
            tvHistoryTitle.text = "Saved Results (${recordsList.size})"
            tvEmptyState.visibility = View.GONE
            btnClearHistory.visibility = View.VISIBLE

            recordsList.forEachIndexed { index, recordText ->
                // Bina kad untuk setiap rekod
                val card = MaterialCardView(requireContext()).apply {
                    radius = 24f
                    cardElevation = 4f
                    setCardBackgroundColor(ContextCompat.getColor(requireContext(), R.color.white))
                    val params = LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                    )
                    params.setMargins(0, 0, 0, 24)
                    layoutParams = params
                }

                val innerLayout = LinearLayout(requireContext()).apply {
                    orientation = LinearLayout.VERTICAL
                    setPadding(36, 32, 36, 32)
                }

                val tvBadge = TextView(requireContext()).apply {
                    text = if (index == 0) "RECORD #${recordsList.size - index} (LATEST)" else "RECORD #${recordsList.size - index}"
                    textSize = 12f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(ContextCompat.getColor(requireContext(), R.color.primary_blue))
                }

                val tvDetails = TextView(requireContext()).apply {
                    text = recordText
                    textSize = 15f
                    setLineSpacing(6f, 1.0f)
                    setTextColor(ContextCompat.getColor(requireContext(), R.color.text_dark))
                    setPadding(0, 8, 0, 0)
                }

                innerLayout.addView(tvBadge)
                innerLayout.addView(tvDetails)
                card.addView(innerLayout)
                llHistoryContainer.addView(card)
            }
        } else {
            tvHistoryTitle.text = "Saved Results (0)"
            tvEmptyState.visibility = View.VISIBLE
            btnClearHistory.visibility = View.GONE
        }

        btnClearHistory.setOnClickListener {
            prefs.edit().remove("ALL_RESULTS").apply()
            llHistoryContainer.removeAllViews()
            tvHistoryTitle.text = "Saved Results (0)"
            tvEmptyState.visibility = View.VISIBLE
            btnClearHistory.visibility = View.GONE
            Toast.makeText(requireContext(), "All saved records cleared", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}