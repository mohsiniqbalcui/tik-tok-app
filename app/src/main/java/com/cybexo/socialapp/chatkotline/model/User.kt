package com.cybexo.socialapp.chatkotline.model

data class  User(val name: String,
                val bio: String,
                val profilePicturePath: String?,
                val registrationTokens: MutableList<String>) {
    constructor(): this("", "", "", mutableListOf()) }