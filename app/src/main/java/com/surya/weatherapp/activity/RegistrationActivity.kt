package com.surya.weatherapp.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.surya.weatherapp.R
import com.surya.weatherapp.databinding.ActivityRegistrationBinding
import com.surya.weatherapp.utils.UserSessionManager


class RegistrationActivity : AppCompatActivity() {

    lateinit var binding: ActivityRegistrationBinding

    val sessionManager by lazy { UserSessionManager(this) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_registration)

        binding.ivBack.setOnClickListener {
            finish()
        }
        binding.TvLogin.setOnClickListener {
            val intent= Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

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
                 binding.etTA.requestFocus()
             } else if (binding.etTA.text.toString().isNullOrEmpty()) {
                 binding.lyName.error = "Age should not be empty"
                 binding.etTA.requestFocus()
             } else if (binding.edtEmail.text.toString().isNullOrEmpty()) {
                 binding.lyMail.error = "Mail should not be empty"
                 binding.lyMail.requestFocus()
             } else if (binding.etNp.text.toString().isNullOrEmpty()) {
                 binding.lyPass.error = "password should not be empty"
                 binding.lyPass.requestFocus()
             } else if (binding.etCF.text.toString().isNullOrEmpty()) {
                 binding.lyConfirmpassword.error = "password should not be empty"
                 binding.lyConfirmpassword.requestFocus()

             } else {
                 Log.d("RegistrationActivity", "Saved Data ${binding.etText.text.toString()} ${binding.etTA.text.toString()} ${binding.edtEmail.text.toString()}")

                 sessionManager.saveDate(name = binding.etText.text.toString(),
                     age = binding.etTA.text.toString().toInt(), email = binding.edtEmail.text.toString())

                 val intent = Intent(this, LoginActivity::class.java)
                 startActivity(intent)
                 finish()

             }

         }


    }

}