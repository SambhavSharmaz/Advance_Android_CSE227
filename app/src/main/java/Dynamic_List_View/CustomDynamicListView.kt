//package Dynamic_List_View
//
//import android.os.Bundle
//import android.widget.Button
//import android.widget.EditText
//import android.widget.ImageView
//import android.widget.ListView
//import androidx.activity.enableEdgeToEdge
//import androidx.appcompat.app.AppCompatActivity
//import com.example.advance_android_cse227.R
//
//class CustomDynamicListView : AppCompatActivity() {
//
//    private lateinit var titleEditText: EditText
//    private lateinit var authorEditText: EditText
//    private lateinit var descriptionEditText: EditText
//    private lateinit var listImageView: ImageView
//    private lateinit var addBtn: Button
//    private lateinit var listView: ListView
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        setContentView(R.layout.activity_custom_dynamic_list_view)
//        enableEdgeToEdge()
//        titleEditText = findViewById(R.id.ListTitle)
//        authorEditText = findViewById(R.id.ListAuthor)
//        descriptionEditText = findViewById(R.id.ListDescription)
//        listImageView = findViewById(R.id.ListImage)
//        addBtn = findViewById(R.id.ListAddBtn)
//        listView = findViewById(R.id.ListsView)
//
//        addBtn.setOnClickListener {
//            val title = titleEditText.text.toString()
//            val author = authorEditText.text.toString()
//            val description = descriptionEditText.text.toString()
//            val imageResourceId = listImageView.tag as? Int
//            if (title.isNotEmpty() && author.isNotEmpty() && description.isNotEmpty() && imageResourceId != null) {
//                val book = Book(title, author, description, imageResourceId)
//                bookList.add(book)
//                bookAdapter.notifyDataSetChanged()
//                titleEditText.text.clear()
//                authorEditText.text.clear()
//                descriptionEditText.text.clear()
//            }
//        }
//    }
//}