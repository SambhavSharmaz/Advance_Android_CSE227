package com.example.advance_android_cse227

import android.app.Activity
import android.os.Bundle
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.advance_android_cse227.databinding.ActivityAddEditNoteBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions
import kotlin.text.isEmpty
import kotlin.text.trim

class AddEditNoteActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditNoteBinding
    private lateinit var firestore: FirebaseFirestore
    private lateinit var auth: FirebaseAuth
    private var currentNoteId: String? = null

    companion object {
        const val EXTRA_NOTE_ID = "com.example.advance_android_cse227.EXTRA_NOTE_ID"
        const val EXTRA_NOTE_TITLE = "com.example.advance_android_cse227.EXTRA_NOTE_TITLE"
        const val EXTRA_NOTE_CONTENT = "com.example.advance_android_cse227.EXTRA_NOTE_CONTENT"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditNoteBinding.inflate(layoutInflater)
        setContentView(binding.root)

        firestore = FirebaseFirestore.getInstance()
        auth = FirebaseAuth.getInstance()

        setSupportActionBar(binding.toolbarAddEditNote)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        currentNoteId = intent.getStringExtra(EXTRA_NOTE_ID)
        if (currentNoteId != null) {
            binding.toolbarAddEditNote.title = "Edit Note"
            binding.noteTitleEditText.setText(intent.getStringExtra(EXTRA_NOTE_TITLE))
            binding.noteContentEditText.setText(intent.getStringExtra(EXTRA_NOTE_CONTENT))
        } else {
            binding.toolbarAddEditNote.title = "New Note"
        }

        binding.fabSaveNote.setOnClickListener {
            saveNote()
        }
    }

    private fun saveNote() {
        val title = binding.noteTitleEditText.text.toString().trim()
        val content = binding.noteContentEditText.text.toString().trim()
        val userId = auth.currentUser?.uid

        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Title and content cannot be empty", Toast.LENGTH_SHORT).show()
            return
        }
        if (userId == null) {
            Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
            return
        }

        val note = Note(
            id = currentNoteId,
            title = title,
            content = content,
            userId = userId
        )

        val noteRef = if (currentNoteId != null) {
            firestore.collection("users").document(userId).collection("notes").document(currentNoteId!!)
        } else {
            firestore.collection("users").document(userId).collection("notes").document()
        }

        note.id = noteRef.id

        noteRef.set(note, SetOptions.merge())
            .addOnSuccessListener {
                Toast.makeText(this, "Note saved", Toast.LENGTH_SHORT).show()
                setResult(Activity.RESULT_OK)
                finish()
            }
            .addOnFailureListener { e ->
                Toast.makeText(this, "Error saving note: ${e.message}", Toast.LENGTH_SHORT).show()
            }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
