package MiniProj1

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView
import com.bumptech.glide.Glide
import com.example.advance_android_cse227.R

class GridViewAdapter(
    private val context: Context,
    private val playerList: List<DataModel>
) : BaseAdapter() {

    override fun getCount(): Int {
        return playerList.size
    }

    override fun getItem(position: Int): Any {
        return playerList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(position: Int, convertView: View?, parent: ViewGroup?): View {
        val view: View
        val viewHolder: ViewHolder

        if (convertView == null) {
            view = LayoutInflater.from(context).inflate(R.layout.grid_item_player, parent, false)
            viewHolder = ViewHolder(view)
            view.tag = viewHolder
        } else {
            view = convertView
            viewHolder = view.tag as ViewHolder
        }

        val player = getItem(position) as DataModel

        viewHolder.playerName.text = player.name
        viewHolder.playerNationality.text = player.nationality
        viewHolder.playerRating.text = "Rating: ${player.rating}"

        Glide.with(context)
            .load(player.image)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_close)
            .into(viewHolder.playerImage)

        return view
    }

    private class ViewHolder(view: View) {
        val playerImage: ImageView = view.findViewById(R.id.playerImageView)
        val playerName: TextView = view.findViewById(R.id.playerNameTextView)
        val playerNationality: TextView = view.findViewById(R.id.playerNationalityTextView)
        val playerRating: TextView = view.findViewById(R.id.playerRatingTextView)
    }
}
