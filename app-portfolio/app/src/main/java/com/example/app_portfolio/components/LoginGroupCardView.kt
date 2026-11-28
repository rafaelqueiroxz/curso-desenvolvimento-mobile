package com.example.app_portfolio.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.example.app_portfolio.R

class LoginGroupCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : CardView(context, attrs, defStyleAttr) {

    private val cvEmail: LoginInputCardView
    private val cvSenha: LoginInputCardView
    private val cbLembrarAcesso: CheckBox
    private val tvEsqueceuSenha: TextView
    private val btnEntrar: Button

    val emailText: String
        get() = cvEmail.text.trim()

    val passwordText: String
        get() = cvSenha.text.trim()

    init {
        radius = 20f * resources.displayMetrics.density
        cardElevation = 5f * resources.displayMetrics.density
        setCardBackgroundColor(0xFFFFFFFF.toInt())

        LayoutInflater.from(context).inflate(R.layout.view_login_group, this, true)

        cvEmail = findViewById(R.id.cvEmail)
        cvSenha = findViewById(R.id.cvSenha)
        cbLembrarAcesso = findViewById(R.id.cbLembrarAcesso)
        tvEsqueceuSenha = findViewById(R.id.tvEsqueceuSenha)
        btnEntrar = findViewById(R.id.btnEntrar)
    }

    fun setOnLoginClickListener(listener: () -> Unit) {
        btnEntrar.setOnClickListener { listener() }
    }

    fun setOnForgotPasswordClickListener(listener: () -> Unit) {
        tvEsqueceuSenha.setOnClickListener { listener() }
    }
}
