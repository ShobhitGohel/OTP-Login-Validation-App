package com.shobhu.assignment3

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val correctOtp = "1234"   // hardcoded OTP for now
    private var wrongOtpCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etOtp = findViewById<EditText>(R.id.etOtp)
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        val tvWarning = findViewById<TextView>(R.id.tvWarning)

        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                validateInputs(etEmail, etPassword, etOtp, btnLogin)
            }
            override fun afterTextChanged(s: Editable?) {}
        }

        etEmail.addTextChangedListener(watcher)
        etPassword.addTextChangedListener(watcher)
        etOtp.addTextChangedListener(watcher)

        btnLogin.setOnClickListener {
            val enteredOtp = etOtp.text.toString().trim()

            if (enteredOtp == correctOtp) {
                Toast.makeText(this, "Login Successful 🎉", Toast.LENGTH_SHORT).show()
                tvWarning.visibility = TextView.GONE
                wrongOtpCount = 0
            } else {
                wrongOtpCount++
                if (wrongOtpCount >= 3) {
                    tvWarning.text = "❌ Wrong OTP entered 3 times!"
                    tvWarning.visibility = TextView.VISIBLE
                    btnLogin.isEnabled = false
                } else {
                    Toast.makeText(this, "Wrong OTP. Try again.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun validateInputs(
        etEmail: EditText,
        etPassword: EditText,
        etOtp: EditText,
        btnLogin: Button
    ) {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString().trim()
        val otp = etOtp.text.toString().trim()

        val validEmail = Patterns.EMAIL_ADDRESS.matcher(email).matches()
        val validPassword = password.isNotEmpty()
        val otpNotEmpty = otp.isNotEmpty()

        // Only enable login button if everything is filled (OTP will be checked on button click)
        btnLogin.isEnabled = validEmail && validPassword && otpNotEmpty
    }
}
