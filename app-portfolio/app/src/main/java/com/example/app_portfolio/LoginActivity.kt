package com.example.app_portfolio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricManager.Authenticators.BIOMETRIC_STRONG
import androidx.biometric.BiometricPrompt
import com.example.app_portfolio.components.LoginGroupCardView

class LoginActivity : AppCompatActivity() {

    private lateinit var cvLoginGroup: LoginGroupCardView
    private lateinit var btnBiometria: Button
    private val tipoAutenticacao = BIOMETRIC_STRONG

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        cvLoginGroup = findViewById(R.id.cvLoginGroup)
        btnBiometria = findViewById(R.id.btnBiometria)

        cvLoginGroup.setOnLoginClickListener {
            val email = cvLoginGroup.emailText
            val senha = cvLoginGroup.passwordText

            if (email == "emailcerto@email.com" && senha == "1234") {
                realizarLogin()
            } else {
                Toast.makeText(this, "Email ou senha inválidos!", Toast.LENGTH_SHORT).show()
            }
        }

        cvLoginGroup.setOnForgotPasswordClickListener {
            Toast.makeText(this, "Funcionalidade de recuperar senha", Toast.LENGTH_SHORT).show()
        }

        btnBiometria.setOnClickListener {
            verificarDisponibilidadeEAutenticar()
        }
    }

    private fun verificarDisponibilidadeEAltura() {}

    private fun verificarDisponibilidadeEAutenticar() {
        when (BiometricManager.from(this).canAuthenticate(tipoAutenticacao)) {
            BiometricManager.BIOMETRIC_SUCCESS -> exibirPromptBiometrico()
            BiometricManager.BIOMETRIC_ERROR_NONE_ENROLLED ->
                mostrarMensagem("Cadastre uma biometria nas configurações do seu aparelho.")
            else -> mostrarMensagem("Biometria indisponível neste aparelho.")
        }
    }

    private fun exibirPromptBiometrico() {
        val executor = ContextCompat.getMainExecutor(this)
        val callback = object : BiometricPrompt.AuthenticationCallback() {
            // ...
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                realizarLogin()
            }
            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                val canceladoPeloUsuario =
                    errorCode == BiometricPrompt.ERROR_NEGATIVE_BUTTON ||
                            errorCode == BiometricPrompt.ERROR_USER_CANCELED

                if (!canceladoPeloUsuario) mostrarMensagem(errString.toString())
            }
        }

        val informacoesDoPrompt = BiometricPrompt.PromptInfo.Builder()
            .setTitle("Confirme a sua identidade")
            .setSubtitle("Use a sua biometria para entrar")
            .setNegativeButtonText("Cancelar")
            .setAllowedAuthenticators(tipoAutenticacao)
            .build()

        BiometricPrompt(this, executor, callback).authenticate(informacoesDoPrompt)
    }

    private fun mostrarMensagem(texto: String) {
        Toast.makeText(this, texto, Toast.LENGTH_LONG).show()
    }

    private fun realizarLogin() {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
