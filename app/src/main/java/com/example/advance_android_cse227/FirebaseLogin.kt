package com.example.advance_android_cse227

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class  FirebaseLogin : AppCompatActivity() {
    private lateinit var auth: FirebaseAuth
    private lateinit var email: EditText
    private lateinit var password: EditText
    private lateinit var loginButton: Button
    private lateinit var forgotPass : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_firebase_login)
        auth = FirebaseAuth.getInstance()
        email = findViewById(R.id.UserEmail)
        password = findViewById(R.id.UserPassword)
        loginButton = findViewById(R.id.LoginButton)
        forgotPass = findViewById(R.id.forgotPassword)

        val notregistered = findViewById<TextView>(R.id.notRegisteredLink)
        notregistered.setOnClickListener {
            val intent = Intent(this, FirebaseRegister::class.java)
            startActivity(intent)
        }

        forgotPass.setOnClickListener {
            val intent = Intent(this, FirebaseForgotPassword::class.java)
            startActivity(intent)
        }

        loginButton.setOnClickListener {
            val emailText = email.text.toString()
            val passwordText = password.text.toString()
            if(emailText.isNotEmpty() && passwordText.isNotEmpty()){
                LoginUser(emailText, passwordText)
            }
            else{
                email.error = "Please enter email"
                password.error = "Please enter password"
            }
        }
    }
    private fun LoginUser(email: String, password: String){
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener(this) { task ->
                if (task.isSuccessful) {
                    val user = auth.currentUser
                    val intent = Intent(this, FirebaseHome::class.java)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show()
                }
            }
    }
}
