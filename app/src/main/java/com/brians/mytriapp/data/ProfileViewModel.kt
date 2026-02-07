package com.brians.mytriapp.data

import android.net.Uri



import android.app.Application
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.brians.mytriapp.data.local.AppDatabase
import com.brians.mytriapp.models.UserProfile
import kotlinx.coroutines.launch

// here i use AndroidViewModel to get access to the application context for the DB
class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val _userProfile = mutableStateOf(UserProfile())
    val userProfile: State<UserProfile> = _userProfile

    init {
        loadUserData()
    }

    private fun loadUserData() {
        viewModelScope.launch {
            val savedUser = db.userDao().getUser()
            savedUser?.let {
//                where the data is update from Room data
                _userProfile.value = _userProfile.value.copy(
                    username = it.username,

                )
            }
        }
    }

    fun updateImage(uri: Uri?) {
        _userProfile.value = _userProfile.value.copy(imageUri = uri)
    }

    fun updateProfile(newName: String, newBio: String, newPhone: String) {
        _userProfile.value = _userProfile.value.copy(
            username = newName,
            bio = newBio,
            phoneNumber = newPhone
        )
    }
}
