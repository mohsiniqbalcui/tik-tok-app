package com.cybexo.socialapp.chatkotline.model


data class ChatChannel(val userIds: MutableList<String>) {
    constructor() : this(mutableListOf())
}