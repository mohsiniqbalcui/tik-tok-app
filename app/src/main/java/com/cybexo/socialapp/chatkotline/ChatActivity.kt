package com.cybexo.socialapp.chatkotline

import android.app.Activity
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.cybexo.socialapp.R
import com.cybexo.socialapp.chatkotline.model.ImageMessage
import com.cybexo.socialapp.chatkotline.model.TextMessage
import com.cybexo.socialapp.chatkotline.util.FirestoreUtil
import com.cybexo.socialapp.chatkotline.util.StorageUtil
import com.cybexo.socialapp.constants.Constants
import com.cybexo.socialapp.utils.Utils
import com.google.firebase.firestore.ListenerRegistration
import com.xwray.groupie.GroupAdapter
import com.xwray.groupie.Section
import com.xwray.groupie.kotlinandroidextensions.Item
import com.xwray.groupie.kotlinandroidextensions.ViewHolder
import kotlinx.android.synthetic.main.activity_chat.*
import java.io.ByteArrayOutputStream
import java.util.*

private const val RC_SELECT_IMAGE = 2

class ChatActivity : AppCompatActivity() {

    private lateinit var currentChannelId: String



    private lateinit var otherUserId: String
    private lateinit var otherUserName: String
    private lateinit var currentUserID: String
    private lateinit var currentUserName: String

    private lateinit var messagesListenerRegistration: ListenerRegistration
    private var shouldInitRecyclerView = true
    private lateinit var messagesSection: Section

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_chat)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = intent.getStringExtra(AppConstants.USER_NAME)

        otherUserId = intent.getStringExtra(AppConstants.USER_ID).toString()
        otherUserName = intent.getStringExtra(AppConstants.USER_NAME).toString()
        currentUserID = intent.getStringExtra(Constants.USERID).toString()
        currentUserName = intent.getStringExtra(Constants.USERNAME).toString()

        Utils.showToast(applicationContext,"other user id "+otherUserId)
        Utils.showToast(applicationContext,"currentUserID" +currentUserID)

        if (currentUserID>otherUserId){
            currentChannelId = currentUserID+"_"+otherUserId
        }else if (otherUserId>currentUserID){
            currentChannelId = otherUserId+"_"+currentUserID
        }else{
            currentChannelId = currentUserID+"_"+otherUserId
        }

        messagesListenerRegistration = FirestoreUtil.addChatMessagesListener(currentChannelId, this, this::updateRecyclerView)

            imageView_send.setOnClickListener {
                if (editText_message.text.toString()!=""){
                val messageToSend =
                        TextMessage(editText_message.text.toString(), Calendar.getInstance().time,
                                currentUserID,
                                otherUserId, currentUserName)

                editText_message.setText("")
                FirestoreUtil.sendMessage(messageToSend, currentChannelId)
                recycler_view_messages.smoothScrollToPosition(recycler_view_messages.bottom)

            }
                }

        fab_send_image.setOnClickListener {
            val intent = Intent().apply {
                type = "image/*"
                action = Intent.ACTION_GET_CONTENT
                putExtra(Intent.EXTRA_MIME_TYPES, arrayOf("image/jpeg", "image/png"))
            }
            startActivityForResult(Intent.createChooser(intent, "Select Image"), RC_SELECT_IMAGE)
        }

    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == RC_SELECT_IMAGE && resultCode == Activity.RESULT_OK &&
                data != null && data.data != null) {

            val selectedImagePath = data.data
            var selectedImageBmp = BitmapFactory.decodeResource(resources, R.drawable.common_full_open_on_phone)

            try {
                selectedImagePath?.let {
                    if(Build.VERSION.SDK_INT < 28) {
                         selectedImageBmp = MediaStore.Images.Media.getBitmap(
                            this.contentResolver,
                            selectedImagePath
                        )
                    } else {
                        val source = ImageDecoder.createSource(this.contentResolver, selectedImagePath)
                         selectedImageBmp = ImageDecoder.decodeBitmap(source)
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

            val outputStream = ByteArrayOutputStream()

            selectedImageBmp.compress(Bitmap.CompressFormat.JPEG, 90, outputStream)
            val selectedImageBytes = outputStream.toByteArray()

            StorageUtil.uploadMessageImage(selectedImageBytes) { imagePath ->
                val messageToSend = ImageMessage(imagePath, Calendar.getInstance().time,
                        currentUserID, otherUserId, currentUserName)
                FirestoreUtil.sendMessage(messageToSend, currentChannelId)
            }
        }
    }

    private fun updateRecyclerView(messages: List<Item>) {
        fun init() {
            recycler_view_messages.apply {
                layoutManager = LinearLayoutManager(this@ChatActivity)
                adapter = GroupAdapter<ViewHolder>().apply {
                    messagesSection = Section(messages)
                    this.add(messagesSection)
                }
            }
            shouldInitRecyclerView = false
        }

        fun updateItems() = messagesSection.update(messages)
        if (shouldInitRecyclerView)
            init()
        else{
            updateItems()
            recycler_view_messages.scrollToPosition((recycler_view_messages.adapter?.itemCount ?: - 1) )
        }
        recycler_view_messages.smoothScrollToPosition(recycler_view_messages.bottom)

    }
}
