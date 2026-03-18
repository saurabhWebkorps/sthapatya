package com.example.sthapatyaapp.viewmodel
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.*
import com.example.sthapatyaapp.models.AddressData
import com.example.sthapatyaapp.models.Data
import com.example.sthapatyaapp.repository.UserRepository

class ViewModel : ViewModel() {

    private val repository = UserRepository()

    var userList by mutableStateOf<List<Data>>(emptyList())
        private set

    var isLoading by mutableStateOf(false)
        private set

    init {
        fetchUsers()
    }

    private fun fetchUsers() {
        viewModelScope.launch {
            isLoading = true
            try {
                Log.e("userdata", "fetchUsers: called")
                userList = repository.getUsers().data
                Log.e("userdata", "fetchUsers: called 11 "+userList)
            } catch (e: Exception) {
                e.printStackTrace()
                Log.e("userdata", "fetchUsers: called "+e)
            }
            isLoading = false
        }
    }
}