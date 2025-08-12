package com.example.advance_android_cse227

import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidUserException

class FirebaseForgotPassword : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var emailEditText: TextInputEditText
    private lateinit var sendResetEmailButton: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var backToLoginLink : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_firebase_forgot_password)

        auth = FirebaseAuth.getInstance()
        emailEditText = findViewById(R.id.UserEmailEditText)
        sendResetEmailButton = findViewById(R.id.sendResetEmailButton)
        progressBar = findViewById(R.id.progressBarForgotPassword)
        backToLoginLink = findViewById(R.id.backToLoginLink)

        backToLoginLink.setOnClickListener {
            val intent = android.content.Intent(this, FirebaseLogin::class.java)
            startActivity(intent)
        }

        sendResetEmailButton.setOnClickListener {
            val email = emailEditText.text.toString().trim()

            if (!validateEmail(email)) {
                return@setOnClickListener
            }

            showLoading(true)

            auth.sendPasswordResetEmail(email)
                .addOnCompleteListener { task ->
                    showLoading(false)
                    try{
                    if (task.isSuccessful) {
                        Log.d("ForgotPassword", "Password reset email sent to $email")
                        Toast.makeText(
                            this,
                            "Password reset email sent to $email. Please check your inbox (and spam folder).",
                            Toast.LENGTH_LONG
                        ).show()
                    } else {
                        Log.w("ForgotPassword", "sendPasswordResetEmail:failure", task.exception)
                        val errorMessage = when (task.exception) {
                            is FirebaseAuthInvalidUserException -> "No account found with this email address."
                            else -> "Failed to send password reset email. Error: ${task.exception?.message}"
                        }
                        Toast.makeText(this, errorMessage, Toast.LENGTH_LONG).show()
                    }
                    }
                    catch(e: Exception){
                        Log.e("ForgotPassword", "Error sending password reset email", e)
                        Toast.makeText(this, "Error sending password reset email: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
        }
    }

    private fun validateEmail(email: String): Boolean {
        if (email.isEmpty()) {
            emailEditText.error = "Email is required"
            emailEditText.requestFocus()
            return false
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.error = "Please enter a valid email address"
            emailEditText.requestFocus()
            return false
        }
        emailEditText.error = null
        return true
    }

    private fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        sendResetEmailButton.isEnabled = !isLoading
        emailEditText.isEnabled = !isLoading
    }
}

