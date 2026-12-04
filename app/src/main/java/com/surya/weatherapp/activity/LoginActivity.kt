package com.surya.weatherapp.activity

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.databinding.DataBindingUtil
import com.surya.weatherapp.R
import com.surya.weatherapp.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    lateinit var binding: ActivityLoginBinding

    /*lateinit var lyEmail: TextInputLayout

    lateinit var textEmail: TextInputEditText

    lateinit var tvViewMsg: TextView

    lateinit var lyPass: TextInputLayout

    lateinit var textPassword : TextInputEditText

    lateinit var btnLogin : Button

    lateinit var tv_forgot : TextView*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = DataBindingUtil.setContentView(this, R.layout.activity_login)

        binding.tvSignup.setOnClickListener {
            val intent=Intent(this, RegistrationActivity::class.java)
            startActivity(intent)
        }
        val forgotpassword = findViewById<TextView>(R.id.tv_forgot)
        forgotpassword.setOnClickListener {
            val intent= Intent(this, ResetActivity::class.java)
            startActivity(intent)
        }

     /*   ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets

        }*/


        /*lyEmail = findViewById<TextInputLayout>(R.id.ly_mail)

        tvViewMsg = findViewById<TextView>(R.id.tv_msg)

        textEmail = findViewById<TextInputEditText>(R.id.et_text)

        lyPass = findViewById<TextInputLayout>(R.id.ly_pass)

        textPassword = findViewById<TextInputEditText>(R.id.et_password)

        btnLogin = findViewById<Button>(R.id.btn_login)
        tv_forgot = findViewById<TextView>(R.id.tv_forgot)*/



        binding.etText.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
            }

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {

            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                binding.lyMail.error = null

            }
        })

        binding.btnLogin.setOnClickListener {

            if(binding.etText.text.toString().isNullOrEmpty()){

               binding.lyMail.error = "Email Should not be empty"
               binding.lyMail.requestFocus()

                //textEmail.error = "Email Should not be empty"

                //Toast.makeText(this, "Email Should not be empty", Toast.LENGTH_SHORT).show()
            }else if(binding.etPassword.text.toString().isNullOrEmpty()){
                Toast.makeText(this, "Password Should not be empty", Toast.LENGTH_SHORT).show()
            }else{
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish()

            }

        }

    }

}