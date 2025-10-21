package com.example.stateexample.ui.profile

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ProfileViewModel : ViewModel() {

    // États simples sans validation
    val firstName = mutableStateOf("")
    val lastName = mutableStateOf("")
    val age = mutableStateOf("")
    val profession = mutableStateOf("")

    // Méthode de réinitialisation simple
    fun resetProfile() {
        firstName.value = ""
        lastName.value = ""
        age.value = ""
        profession.value = ""
    }
}