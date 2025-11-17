package com.example.s63606_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar
import com.example.s63606_lab3_task3.databinding.ActivityMainBinding

class MainActivity: AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShoutMode: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupListeners()
    }

    private fun setupListeners() {
        binding.edtName.addTextChangedListener(object: TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int,
                                           count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before:
            Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
            isShoutMode = isChecked
            updateGreeting()
        }

        binding.seekTextSize.setOnSeekBarChangeListener(object: SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val size: Float = if (progress < 12) {
                    12f
                } else {
                    progress.toFloat()
                }
                binding.txtGreeting.textSize = size
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        var greetingText = ""

        if (isGreetingEnabled) {
            if (currentName.isNotEmpty()) {
                greetingText = "Hello, $currentName!"
            } else {
                greetingText = "Please type your name."
            }
        } else {
            greetingText = ""
        }

        if (isShoutMode) {
            binding.txtGreeting.text = greetingText.uppercase()
        } else {
            binding.txtGreeting.text = greetingText
        }
    }
}