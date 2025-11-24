package com.example.modifymobile.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.appcompat.app.AppCompatActivity
import com.example.modifymobile.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val textWatcher = object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        override fun afterTextChanged(s: Editable?) {
            validateInputFields()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etMood.addTextChangedListener(textWatcher)

        binding.buttonBuscarPlaylists.setOnClickListener {
            val mood = binding.etMood.text.toString()
            if (mood.isNotEmpty()) {
                val intent = Intent(this, PlaylistsActivity::class.java)
                intent.putExtra("EXTRA_MOOD", mood)
                startActivity(intent)
            }
        }
    }
    private fun validateInputFields() {
        val mood = binding.etMood.text.toString().trim()

        binding.buttonBuscarPlaylists.isEnabled = mood.length >= 2
    }
}
