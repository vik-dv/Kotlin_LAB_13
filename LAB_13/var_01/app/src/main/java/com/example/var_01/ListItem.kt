package com.example.var_01

sealed class ListItem {
    abstract val id: Long
    abstract val title: String
    abstract var liked: Boolean

    data class ImageItem(
        override val id: Long,
        override val title: String,
        val imageRes: Int,
        override var liked: Boolean = false
    ) : ListItem()

    data class SimpleItem(
        override val id: Long,
        override val title: String,
        val subtitle: String,
        override var liked: Boolean = false
    ) : ListItem()
}