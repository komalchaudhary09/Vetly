package com.example.veterinary.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.veterinary.model.UserModel
import com.example.veterinary.repository.UserRepo

class UserViewModel(val repo: UserRepo): ViewModel() {
    fun login(
        email: String, password: String,
        callback: (Boolean, String) -> Unit
    ) {

    }

    fun register(
        email: String, password: String,
        callback: (Boolean, String, String) -> Unit
    ) {
        repo.register(email, password, callback)

    }
    //for user id there are two Sting

    fun deleteAccount(
        userId: String,
        callback: (Boolean, String) -> Unit
    ) {

        repo.deleteAccount(userId, callback)

    }

    fun forgetPassword(
        email: String,
        callback: (Boolean, String) -> Unit
    ) {
        repo.forgetPassword(email, callback)

    }

    fun editProfile(
        userId: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.editProfile(userId, model, callback)

    }

    private val _user = MutableLiveData<UserModel?>()
    val user: MutableLiveData<UserModel?>
        get() = _user

    private val _allUsers = MutableLiveData<List<UserModel>?>()
    val allUsers: MutableLiveData<List<UserModel>?>
        get() = _allUsers

    fun getUserById(
        userId: String,
    ) {
        repo.getUserById(userId) { success, msg, data ->
            if (success) {
                _user.postValue(data)
            }

        }

    }

    fun getAllUser(callback: (Boolean, String, List<UserModel>?) -> Unit) {
        repo.getAllUser { success, msg, data ->
            if (success) {
                _allUsers.postValue(data)
            }

        }

    }


    fun addUserToDatabase(
        userId: String, model: UserModel,
        callback: (Boolean, String) -> Unit
    ) {
        repo.addUserToDatabase(userId, model,callback )


    }

}
