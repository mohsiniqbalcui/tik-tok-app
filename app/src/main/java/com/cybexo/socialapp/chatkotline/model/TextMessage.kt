package com.example.chatkotline.model

import com.example.chatkotline.model.Message
import com.example.chatkotline.model.MessageType
import java.util.*


data class TextMessage(val text: String,
                       override val time: Date,
                       override val senderId: String,
                       override val recipientId: String,
                       override val senderName: String,
                       override val type: String = MessageType.TEXT)
    : Message {
    constructor() : this("", Date(0), "", "", "")
}