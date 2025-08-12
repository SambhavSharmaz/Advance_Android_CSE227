package com.example.advance_android_cse227

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import javax.sql.DataSource

class CustomListViewAdapter(private val context: Context, private val dataSource: List<CustomListViewItemData>) : BaseAdapter() {
    private val inflater : LayoutInflater = LayoutInflater.from(context)

    override fun getCount(): Int {
        return dataSource.size
    }

    override fun getItem(position: Int): Any {
        return dataSource[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val listitemeach = convertView ?: inflater.inflate(R.layout.activity_custom_list_view_adapter, parent, false)
        val imageResId = listitemeach.findViewById<ImageView>(R.id.imageResId)
        val name = listitemeach.findViewById<TextView>(R.id.name)
        val className = listitemeach.findViewById<TextView>(R.id.className)
        val address = listitemeach.findViewById<TextView>(R.id.address)

        val item = dataSource[position] as CustomListViewItemData
        imageResId.setImageResource(item.imageResId)
        name.text = item.name
        className.text = item.className
        address.text = item.address

        return listitemeach
    }
}
