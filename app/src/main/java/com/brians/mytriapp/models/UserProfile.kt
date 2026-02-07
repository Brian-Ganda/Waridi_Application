package com.brians.mytriapp.models



import android.net.Uri

data class UserProfile(
    val username: String = "Brian Kitetu",
    val bio: String = "Building the future of tech, one app at a time.",
    val phoneNumber: String = "+254 712 345 678",
    val imageUri: Uri? = null
)