package com.example.advance_android_cse227

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.PopupMenu
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.advance_android_cse227.databinding.ActivityFirebaseHomeBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.google.firebase.firestore.Query

class FirebaseHome : AppCompatActivity() {

    private lateinit var binding: ActivityFirebaseHomeBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var firestore: FirebaseFirestore
    private var currentUser: FirebaseUser? = null
    private lateinit var noteAdapter: NoteAdapter
    private var notesListener: ListenerRegistration? = null

    private val addEditNoteLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFirebaseHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()
        currentUser = auth.currentUser

        setSupportActionBar(binding.toolbarHomepage)
        updateUserProfileUI()
        setupRecyclerView()

        if (currentUser == null) {
            startActivity(Intent(this, FirebaseLogin::class.java))
            finish()
            return
        }

        loadNotes()

        binding.fabAddItem.setOnClickListener {
            val intent = Intent(this, AddEditNoteActivity::class.java)
            addEditNoteLauncher.launch(intent)
        }
    }

    private fun setupRecyclerView() {
        noteAdapter = NoteAdapter(
            onItemClick = { note ->
                val intent = Intent(this, AddEditNoteActivity::class.java).apply {
                    putExtra(AddEditNoteActivity.EXTRA_NOTE_ID, note.id)
                    putExtra(AddEditNoteActivity.EXTRA_NOTE_TITLE, note.title)
                    putExtra(AddEditNoteActivity.EXTRA_NOTE_CONTENT, note.content)
                }
                addEditNoteLauncher.launch(intent)
            },
            onItemLongClick = { note ->
                showNoteOptionsPopup(binding.root.findViewById(R.id.dataRecyclerView) , note)
            }
        )
        binding.dataRecyclerView.apply {
            layoutManager = GridLayoutManager(this@FirebaseHome, 3)
            adapter = noteAdapter
        }
    }
    private fun showNoteOptionsPopup(anchorView: View, note: Note) {
        val popup = PopupMenu(this, anchorView.findViewById(R.id.noteTitleTextView) ?: anchorView)
        popup.menuInflater.inflate(R.menu.note_item_menu, popup.menu)
        popup.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.action_edit_note -> {
                    val intent = Intent(this, AddEditNoteActivity::class.java).apply {
                        putExtra(AddEditNoteActivity.EXTRA_NOTE_ID, note.id)
                        putExtra(AddEditNoteActivity.EXTRA_NOTE_TITLE, note.title)
                        putExtra(AddEditNoteActivity.EXTRA_NOTE_CONTENT, note.content)
                    }
                    addEditNoteLauncher.launch(intent)
                    true
                }
                R.id.action_delete_note -> {
                    confirmDeleteNote(note)
                    true
                }
                else -> false
            }
        }
        popup.show()
    }


    private fun loadNotes() {
        currentUser?.uid?.let { userId ->
            binding.loadingProgressBar.visibility = View.VISIBLE
            binding.emptyStateTextView.visibility = View.GONE

            notesListener = firestore.collection("users").document(userId).collection("notes")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .addSnapshotListener { snapshots, e ->
                    binding.loadingProgressBar.visibility = View.GONE
                    if (e != null) {
                        Log.w("FirebaseHome", "Listen failed.", e)
                        binding.emptyStateTextView.text = "Error loading notes."
                        binding.emptyStateTextView.visibility = View.VISIBLE
                        noteAdapter.submitList(emptyList())
                        return@addSnapshotListener
                    }

                    if (snapshots != null && !snapshots.isEmpty) {
                        val notesList = snapshots.toObjects(Note::class.java)
                        noteAdapter.submitList(notesList)
                        binding.emptyStateTextView.visibility = View.GONE
                    } else {
                        noteAdapter.submitList(emptyList())
                        binding.emptyStateTextView.text = "No items yet. Tap '+' to add one!"
                        binding.emptyStateTextView.visibility = View.VISIBLE
                    }
                }
        } ?: run {
            binding.loadingProgressBar.visibility = View.GONE
            binding.emptyStateTextView.text = "Please log in to see your notes."
            binding.emptyStateTextView.visibility = View.VISIBLE
        }
    }

    private fun confirmDeleteNote(note: Note) {
        AlertDialog.Builder(this)
            .setTitle("Delete Note")
            .setMessage("Are you sure you want to delete '${note.title}'?")
            .setPositiveButton("Delete") { _, _ ->
                deleteNoteFromFirestore(note)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun deleteNoteFromFirestore(note: Note) {
        currentUser?.uid?.let { userId ->
            note.id?.let { noteId ->
                firestore.collection("users").document(userId).collection("notes").document(noteId)
                    .delete()
                    .addOnSuccessListener {
                        Toast.makeText(this, "Note deleted", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener { e ->
                        Toast.makeText(this, "Error deleting note: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
            }
        }
    }


    private fun updateUserProfileUI() {
        currentUser?.let { user ->
            binding.userNameTextView.text = user.displayName ?: "User"
            binding.userEmailTextView.text = user.email
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.homepage_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_logout -> {
                auth.signOut()
                startActivity(Intent(this, FirebaseLogin::class.java))
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        notesListener?.remove()
    }
}
