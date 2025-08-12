package GridLayout

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.example.advance_android_cse227.R

class GridItemAdapter(
    private val context: Context,
    private var dataSource: List<GridItem>
) : BaseAdapter() {

    private val inflater: LayoutInflater =
        context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater

    override fun getCount(): Int {
        return dataSource.size
    }

    override fun getItem(position: Int): Any {
        return dataSource[position]
    }

    override fun getItemId(position: Int): Long {
        return dataSource[position].id.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            view = inflater.inflate(R.layout.grid_item_layout, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val item = getItem(position) as GridItem

        viewHolder.titleTextView.text = item.title

        if (item.image != null) {
            viewHolder.itemImageView.setImageResource(item.image)
            viewHolder.itemImageView.visibility = View.VISIBLE
        } else {

            viewHolder.itemImageView.visibility = View.GONE
            // or
        }

        return view
    }

    private class ViewHolder(view: View) {
        val titleTextView: TextView = view.findViewById(R.id.itemTextView)
        val itemImageView: ImageView = view.findViewById(R.id.itemImageView) // Initialize ImageView
    }

    fun updateData(newData: List<GridItem>) {
        dataSource = newData
        notifyDataSetChanged() // This will trigger a re-population by the calling code
    }
}
