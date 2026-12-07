package com.example.scorequiz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import androidx.fragment.app.Fragment

class AboutFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_about, container, false)

        val btnGithub = view.findViewById<Button>(R.id.btnGithub)
        btnGithub.setOnClickListener {
            val githubUrl = "https://github.com/sharulasyraf812-bit/SCOREQUIZ"
            try {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(githubUrl))
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Cannot open browser.", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}