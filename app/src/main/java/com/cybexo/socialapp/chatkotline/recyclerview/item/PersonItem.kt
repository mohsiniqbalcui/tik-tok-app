package com.resocoder.firemessage.recyclerview.item

import android.content.Context
import android.util.Log
import com.bumptech.glide.Glide
import com.cybexo.socialapp.R

import com.example.chatkotline.model.User
import com.example.chatkotline.util.StorageUtil
import com.xwray.groupie.kotlinandroidextensions.Item
import com.xwray.groupie.kotlinandroidextensions.ViewHolder
import kotlinx.android.synthetic.main.item_person.*


class PersonItem(
    val person: User,
    val userId: String,
    private val context: Context
) : Item() {
    /* view holder library that remove the need of viewholder class in koltline. java suoort also aviable */
    override fun bind(viewHolder: ViewHolder, position: Int) {
        viewHolder.textView_name.text = person.name
        viewHolder.textView_bio.text = person.bio
//custome designed kotline
        person.profilePicturePath?.let { Log.d("DEBUG_KEY", it) }

            Glide.with(context).asBitmap()
                .load(StorageUtil.pathToReference(person.profilePicturePath.toString()))
                .into(viewHolder.imageView_profile_picture)

    }

    override fun getLayout() = R.layout.item_person

}