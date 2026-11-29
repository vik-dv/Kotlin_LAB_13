package com.example.var_01

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.var_01.databinding.ItemImageBinding
import com.example.var_01.databinding.ItemSimpleBinding

class ListAdapter(
    private val items: MutableList<ListItem>,
    private val onLikeClick: (ListItem, Int) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        private const val TYPE_IMAGE = 0
        private const val TYPE_SIMPLE = 1
    }

    override fun getItemViewType(position: Int): Int = when (items[position]) {
        is ListItem.ImageItem -> TYPE_IMAGE
        is ListItem.SimpleItem -> TYPE_SIMPLE
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)
        return when (viewType) {
            TYPE_IMAGE -> ImageVH(ItemImageBinding.inflate(inflater, parent, false))
            else -> SimpleVH(ItemSimpleBinding.inflate(inflater, parent, false))
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = items[position]) {
            is ListItem.ImageItem -> (holder as ImageVH).bind(item, position)
            is ListItem.SimpleItem -> (holder as SimpleVH).bind(item, position)
        }
    }

    override fun getItemCount(): Int = items.size

    inner class ImageVH(private val b: ItemImageBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: ListItem.ImageItem, position: Int) {
            b.title.text = item.title
            b.image.setImageResource(item.imageRes)
            updateLike(b.like, item.liked)
            b.like.setOnClickListener {
                item.liked = !item.liked
                updateLike(b.like, item.liked)
                onLikeClick(item, position)
            }
        }
    }

    inner class SimpleVH(private val b: ItemSimpleBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: ListItem.SimpleItem, position: Int) {
            b.title.text = item.title
            b.subtitle.text = item.subtitle
            updateLike(b.like, item.liked)
            b.like.setOnClickListener {
                item.liked = !item.liked
                updateLike(b.like, item.liked)
                onLikeClick(item, position)
            }
        }
    }

    private fun updateLike(view: ImageView, liked: Boolean) {
        view.setImageResource(
            if (liked) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline
        )
        view.setColorFilter(
            ContextCompat.getColor(
                view.context,
                if (liked) R.color.like_red else R.color.like_gray
            )
        )
    }

    fun addItem(item: ListItem) {
        items.add(item)
        notifyItemInserted(items.size - 1)
    }
}