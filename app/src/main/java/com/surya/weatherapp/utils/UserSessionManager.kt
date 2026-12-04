package com.surya.weatherapp.utils

import android.content.Context
import android.content.SharedPreferences

class UserSessionManager(context: Context) {

    private val sharedPreferences: SharedPreferences = context.getSharedPreferences("WEATHER_APP", Context.MODE_PRIVATE)

    private val editor: SharedPreferences.Editor = sharedPreferences.edit()


    companion object {
        private const val KEY_USER_FULL_NAME = "USER_FULL_NAME"
        private const val KEY_USER_AGE = "USER_AGE"
        private const val KEY_EMAIL = "USER_EMAIL"
    }

    fun saveDate(name: String, age: Int, email: String){
        editor.putString(KEY_USER_FULL_NAME, name)
        editor.putInt(KEY_USER_AGE, age)
        editor.putString(KEY_EMAIL, email)
        editor.apply()
    }

    fun logoutUser() {
        // Clear user data when the user logs out
        editor.clear()
        editor.apply()
    }

    fun isUserLoggedIn(): Boolean {
        // Check if the user is logged in based on some criteria (e.g., user ID)
        return sharedPreferences.contains(KEY_USER_FULL_NAME)
    }

    fun getName(): String? {
        return sharedPreferences.getString(KEY_USER_FULL_NAME, null)
    }

    fun getAge(): Int {
        return sharedPreferences.getInt(KEY_USER_AGE, 0)
    }

    fun getEmail(): String? {
        return sharedPreferences.getString(KEY_EMAIL, null)
    }

    //if single date save
   /* fun saveDateName(name: String) {
        editor.putString(KEY_USER_FULL_NAME, name)
        editor.apply()
    }*/

}

/*
class UserSessionManager(context: Context) {

    private val sharedPreferences: SharedPreferences =
        context.getSharedPreferences("SURYAM_PROJECT_SESSION_MANAGER", Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = sharedPreferences.edit()


    companion object {

        private const val KEY_USER_ID = "USER_ID"
        private const val KEY_USER_FULL_NAME = "USER_FULL_NAME"
        private const val KEY_USER_NAME = "USER_NAME"
        private const val KEY_DESIGNATION = "DESIGNATION"

    }



    fun isUserLoggedIn(): Boolean {
        // Check if the user is logged in based on some criteria (e.g., user ID)
        return sharedPreferences.contains(KEY_USER_ID)
    }

    fun loginUser(userId: String, userFullName: String,
                  userName: String, desiganation: String, ) {
        // Save user data when the user logs in
        editor.putString(KEY_USER_ID, userId)
        editor.putString(KEY_USER_FULL_NAME, userFullName)
        editor.putString(KEY_USER_NAME, userName)
        editor.putString(KEY_DESIGNATION, desiganation)

        editor.apply()
    }

    fun logoutUser() {
        // Clear user data when the user logs out
        editor.clear()
        editor.apply()
    }


    fun getUserId(): String? {
        // Retrieve user ID from SharedPreferences
        return sharedPreferences.getString(KEY_USER_ID, null)
    }



    fun getUserFullName(): String? {
        // Retrieve user full name from SharedPreferences
        return sharedPreferences.getString(KEY_USER_FULL_NAME, null)
    }

    fun getUserName(): String? {
        // Retrieve user name from SharedPreferences
        return sharedPreferences.getString(KEY_USER_NAME, null)
    }

    fun getUserDesiganation(): String? {
        // Retrieve user desiganation from SharedPreferences
        return sharedPreferences.getString(KEY_DESIGNATION, null)
    }

}*/
