package com.surya.weatherapp

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import com.google.android.material.textfield.TextInputLayout
import com.surya.weatherapp.databinding.ActivityRegistrationBinding


class RegistrationActivity : AppCompatActivity() {

    lateinit var binding: ActivityRegistrationBinding



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this,R.layout.activity_registration)

        binding.etText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.lyName.error = null

            }

        })
        binding.etTA.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {

            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
              binding.lyTextage.error=null
            }
        })
        binding.edtEmail.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
               binding.lyMail.error=null
            }
        })
        binding.etNp.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {

            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.lyPass.error=null
            }
        })
        binding.etCF.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {

            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
               binding.lyConfirmpassword.error=null
            }
        })

         binding.btnSubmit.setOnClickListener {
             if (binding.etText.text.toString().isNullOrEmpty()) {
                 binding.lyName.error = "Name should not be empty"
                 binding.etText.requestFocus()}
             else if (binding.etTA.text.toString().isNullOrEmpty()) {
                 binding.lyName.error = "Age should not be empty"
                 binding.etTA.requestFocus()}
             else if (binding.etTA.text.toString().isNullOrEmpty()){
                 binding.lyMail.error = "Mail should not be empty"
                 binding.lyMail.requestFocus() }
             else if (binding.etTA.text.toString().isNullOrEmpty()){
                 binding.lyPass.error = "password should not be empty"
                 binding.lyPass.requestFocus() }
             else if (binding.etTA.text.toString().isNullOrEmpty()){
                 binding.lyConfirmpassword.error = "password should not be empty"
                 binding.lyConfirmpassword.requestFocus() }
             else if (binding.etTA.text.toString().isNullOrEmpty()){
                 binding.lyConfirmpassword.error = "password should not be empty"
                 binding.lyConfirmpassword.requestFocus() }






         }




            }


    }
}