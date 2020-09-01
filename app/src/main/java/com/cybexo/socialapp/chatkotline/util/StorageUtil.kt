package com.cybexo.socialapp.chatkotline.util

import android.content.Intent
import com.cybexo.socialapp.constants.Constants
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.storage.FirebaseStorage
import com.google.firebase.storage.StorageReference

import java.util.*


object StorageUtil {
    private lateinit var currentUserID: String
    private lateinit var currentUserName: String

    private val storageInstance: FirebaseStorage by lazy { FirebaseStorage.getInstance() }
    private val currentUserRef: StorageReference get() = storageInstance.reference.child(FirebaseAuth.getInstance().currentUser?.uid ?:
            throw NullPointerException("UID is null."))


    fun uploadProfilePhoto(imageBytes: ByteArray, onSuccess: (imagePath: String) -> Unit)
    {

//        currentUserID = intent.getStringExtra(Constants.USERID).toString()
//        currentUserName = intent.getStringExtra(Constants.USERNAME).toString()

        val ref = currentUserRef.child("profilePictures/${UUID.nameUUIDFromBytes(imageBytes)}")
        ref.putBytes(imageBytes)
            .addOnSuccessListener {
                onSuccess(ref.path)
            }
    }

    fun uploadMessageImage(imageBytes: ByteArray, onSuccess: (imagePath: String) -> Unit) {
        val ref = currentUserRef.child("messages/${UUID.nameUUIDFromBytes(imageBytes)}")
        ref.putBytes(imageBytes)
            .addOnSuccessListener { onSuccess(ref.path)
            }
    }

    fun pathToReference(path: String) = storageInstance.getReference(path)

}
