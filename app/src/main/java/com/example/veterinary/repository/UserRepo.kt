package com.example.veterinary.repository

import com.example.veterinary.model.UserModel

interface UserRepo {
    fun login(email: String, password: String,
              callback:(Boolean, String) ->Unit)
    fun register (email: String, password: String,
                  callback: (Boolean, String, String) -> Unit)
    //for user id there are two Sting

    fun deleteAccount ( userId: String,
                        callback: (Boolean, String) -> Unit)
    fun forgetPassword (email: String,
                        callback: (Boolean, String) -> Unit)
    fun editProfile (userId: String, model: UserModel,
                     callback: (Boolean, String) -> Unit)
    fun getUserById (userId: String,
                     callback: (Boolean, String, UserModel?) -> Unit)
    fun getAllUser( callback: (Boolean, String ,List<UserModel>?) -> Unit)
    fun addUserToDatabase(userId: String, model: UserModel,
                          callback: (Boolean, String) -> Unit
    )
}