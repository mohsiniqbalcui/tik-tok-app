package com.cybexo.socialapp.chatkotline.recyclerview.item

import android.content.Context
import android.util.Log
import com.bumptech.glide.Glide
import com.cybexo.socialapp.R
import com.cybexo.socialapp.chatkotline.model.ImageMessage
import com.cybexo.socialapp.chatkotline.util.StorageUtil
import com.xwray.groupie.Item
import com.xwray.groupie.kotlinandroidextensions.ViewHolder
import kotlinx.android.synthetic.main.item_image_message.*


class ImageMessageItem(val message: ImageMessage, val context: Context) : MessageItem(message,context) {

    override fun bind(viewHolder: ViewHolder, position: Int) {
        super.bind(viewHolder, position)

        Log.d("DEBUG_KEY", message.imagePath)

        Glide.with(context).asBitmap()
                .load(StorageUtil.pathToReference(message.imagePath))
                .into(viewHolder.messageImageView)
    }

    override fun getLayout() = R.layout.item_image_message

    override fun isSameAs(other: Item<*>?): Boolean {
        if (other !is ImageMessageItem)
            return false
        if (this.message != other.message)
            return false
        return true
    }

    override fun equals(other: Any?): Boolean {
        return isSameAs(other as? ImageMessageItem)
    }

    override fun hashCode(): Int {
        var result = message.hashCode()
        result = 31 * result + context.hashCode()
        return result
    }
}