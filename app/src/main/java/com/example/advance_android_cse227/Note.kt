package com.example.advance_android_cse227

import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.ServerTimestamp
import java.util.Date

data class Note(
    @DocumentId var id: String? = null,
    var title: String = "",
    var content: String = "",
    var userId: String? = null,
    @ServerTimestamp var timestamp: Date? = null
)