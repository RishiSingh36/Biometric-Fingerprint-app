package com.example.myfingerprintapp

import android.content.Intent
import androidx.biometric.BiometricPrompt // ✅ Works on API 23+

import android.os.Bundle


import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.biometric.BiometricManager
import androidx.core.content.ContextCompat

import java.util.concurrent.Executor


class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
    val loginFingerprintButton: Button=findViewById(R.id.loginFingerprintButton)
        val biometricManager= BiometricManager.from(this)
        when(biometricManager.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG))
        {
            BiometricManager.BIOMETRIC_SUCCESS ->{
                loginFingerprintButton.setOnClickListener {
                    authenticateUser()
                }
            }
            BiometricManager.BIOMETRIC_ERROR_NO_HARDWARE,
                BiometricManager.BIOMETRIC_ERROR_HW_UNAVAILABLE,
                BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED->{
                Toast.makeText(this
                ,"Biometric Authentication not available",Toast.LENGTH_LONG).show()
                }
        }
    }
    private fun authenticateUser()
    {
        val executor: Executor= ContextCompat.getMainExecutor(this)
        val biometricPrompt = BiometricPrompt(this, executor,
            object : BiometricPrompt.AuthenticationCallback() {
                override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                    super.onAuthenticationSucceeded(result)
                    Toast.makeText(applicationContext,"Fingerprint Matched,Login Succed", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(applicationContext, HomeScreen::class.java))
                    finish()

                }

                override fun onAuthenticationFailed() {
                    super.onAuthenticationFailed()
                    Toast.makeText(applicationContext,"Fingerprint Not Matched ,Login failed",
                        Toast.LENGTH_SHORT).show()
                }

                override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                    super.onAuthenticationError(errorCode, errString)
                    Toast.makeText(applicationContext,"Error:$errString",
                        Toast.LENGTH_SHORT).show()
                }
            })
        val promptInfo= BiometricPrompt.PromptInfo.Builder()
            .setTitle("Biometric Authentication")
            .setSubtitle("use fingerprint to access the app")
            .setNegativeButtonText("cancel")
            .build()
        biometricPrompt.authenticate(promptInfo)
    }
}