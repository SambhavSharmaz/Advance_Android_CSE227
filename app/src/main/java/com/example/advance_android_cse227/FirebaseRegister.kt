package com.example.advance_android_cse227

import android.content.Intent
import android.os.Bundle
import android.util.Log // For logging errors
import android.util.Patterns // For email validation
import android.view.View // For ProgressBar visibility
import android.widget.Button
import android.widget.CheckBox // Assuming you have a terms CheckBox
import android.widget.EditText
import android.widget.ProgressBar // Assuming you add a ProgressBar to your XML
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException
import com.google.firebase.auth.UserProfileChangeRequest

class FirebaseRegister : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth

    private lateinit var nameEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var passwordEditText: EditText
    private lateinit var confirmPasswordEditText: EditText
    private lateinit var termsCheckBox: CheckBox
    private lateinit var registerButton: Button
    private lateinit var alreadyRegisteredTextView: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_firebase_register)

        auth = FirebaseAuth.getInstance()

        nameEditText = findViewById(R.id.UserName)
        emailEditText = findViewById(R.id.UserEmail) // From your XML, adjust ID if needed
        passwordEditText = findViewById(R.id.UserPassword) // From your XML, adjust ID if needed
        confirmPasswordEditText = findViewById(R.id.UserConfirmPassword) // From your XML
        termsCheckBox = findViewById(R.id.termsCheckBox) // Ensure this ID exists in your XML
        registerButton = findViewById(R.id.RegisterButton)
        alreadyRegisteredTextView = findViewById(R.id.alreadyRegistered)
        progressBar = findViewById(R.id.progressBar) // Add a ProgressBar to your XML

        registerButton.setOnClickListener {
            performRegistration()
        }

        alreadyRegisteredTextView.setOnClickListener {
            val intent = Intent(this, FirebaseLogin::class.java)
            startActivity(intent)
            finish()
        }
    }

    private fun performRegistration() {
        val name = nameEditText.text.toString().trim()
        val email = emailEditText.text.toString().trim()
        val password = passwordEditText.text.toString().trim()
        val confirmPassword = confirmPasswordEditText.text.toString().trim()

        if (!validateInput(name, email, password, confirmPassword)) {
            return
        }

        showLoading(true)

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    Log.d("FirebaseRegister", "createUserWithEmail:success")
                    val firebaseUser = auth.currentUser

                    val profileUpdates = UserProfileChangeRequest.Builder()
                        .setDisplayName(name.ifEmpty { null })
                        .build()

                    firebaseUser?.updateProfile(profileUpdates)
                        ?.addOnCompleteListener { profileTask ->
                            showLoading(false)
                            if (profileTask.isSuccessful) {
                                Log.d("FirebaseRegister", "User profile updated.")
                            } else {
                                Log.w("FirebaseRegister", "User profile update failed.", profileTask.exception)
                            }
                            Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
                            val intent = Intent(this, FirebaseLogin::class.java)
                            startActivity(intent)
                            finishAffinity()
                        }

                } else {
                    showLoading(false)
                    Log.w("FirebaseRegister", "createUserWithEmail:failure", task.exception)
                    try {
                        throw task.exception!!
                    } catch (e: FirebaseAuthWeakPasswordException) {
                        passwordEditText.error = "Password is too weak. Please use a stronger password."
                        passwordEditText.requestFocus()
                    } catch (e: FirebaseAuthUserCollisionException) {
                        emailEditText.error = "This email address is already in use."
                        emailEditText.requestFocus()
                    } catch (e: Exception) {
                        Toast.makeText(
                            baseContext, "Registration failed: ${e.message}",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
    }

    private fun validateInput(name: String, email: String, password: String, confirmPassword: String): Boolean {
        if (email.isEmpty()) {
            emailEditText.error = "Email is required."
            emailEditText.requestFocus()
            return false
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailEditText.error = "Please enter a valid email address."
            emailEditText.requestFocus()
            return false
        }
        // Name validation (optional, can be empty if you allow it)
        // if (name.isEmpty()) {
        //     nameEditText.error = "Name is required."
        //     nameEditText.requestFocus()
        //     return false
        // }

        if (password.isEmpty()) {
            passwordEditText.error = "Password is required."
            passwordEditText.requestFocus()
            return false
        }
        if (password.length < 6) {
            passwordEditText.error = "Password must be at least 6 characters."
            passwordEditText.requestFocus()
            return false
        }
        if (confirmPassword.isEmpty()) {
            confirmPasswordEditText.error = "Please confirm your password."
            confirmPasswordEditText.requestFocus()
            return false
        }
        if (password != confirmPassword) {
            confirmPasswordEditText.error = "Passwords do not match."
            confirmPasswordEditText.requestFocus()
            confirmPasswordEditText.text.clear()
            passwordEditText.text.clear()
            return false
        }
        if (!termsCheckBox.isChecked) {
            Toast.makeText(this, "You must agree to the terms and conditions.", Toast.LENGTH_LONG).show()
            return false
        }
        return true
    }

    private fun showLoading(isLoading: Boolean) {
        progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        registerButton.isEnabled = !isLoading
        emailEditText.isEnabled = !isLoading
        passwordEditText.isEnabled = !isLoading
        confirmPasswordEditText.isEnabled = !isLoading
        nameEditText.isEnabled = !isLoading
    }
}
