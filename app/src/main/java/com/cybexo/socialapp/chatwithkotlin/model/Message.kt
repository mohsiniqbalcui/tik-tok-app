package com.cybexo.socialapp.chatkotline.model

import java.util.*

/*in message constructor object is specified*/
object MessageType {
    const val TEXT = "TEXT"
    const val IMAGE = "IMAGE"
}

/*interface is declared to set the default message format in case of message e or in case of image */
interface Message {
    val time: Date
    val senderId: String
    val recipientId: String
    val senderName: String
    val type: String
}