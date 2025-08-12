package GridLayout

import android.os.Bundle
import android.widget.GridLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.advance_android_cse227.R


class CutomGridView : AppCompatActivity() {

    private lateinit var gridLayout: GridLayout
    private lateinit var adapter: GridItemAdapter
    private var userItems: MutableList<GridItem> = mutableListOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_custom_grid_view)

        gridLayout = findViewById(R.id.gridlayoutinlist)

        userItems.add(GridItem(1, "Item 1", R.drawable.img))
        userItems.add(GridItem(2, "Item 2", R.drawable.img_2))
        userItems.add(GridItem(3, "Item 3", R.drawable.ic_launcher_foreground))
        userItems.add(GridItem(4, "Item 4", R.drawable.img))
        userItems.add(GridItem(5, "Item 5", R.drawable.img_2))

        adapter = GridItemAdapter(this, userItems)

        populateGridLayout()

    }

    private fun populateGridLayout() {
        gridLayout.removeAllViews()
        val columnCount = gridLayout.columnCount

        for (i in 0 until adapter.count) {
            val itemView = adapter.getView(i, null, gridLayout)

            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = GridLayout.LayoutParams.WRAP_CONTENT // Or a fixed height
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f) // Distribute width equally

            }
            itemView.layoutParams = params
            gridLayout.addView(itemView)
        }
    }
}
