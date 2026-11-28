package com.example.app_portfolio.components

import android.content.Context
import android.text.InputType
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.EditText
import android.widget.ImageView
import androidx.cardview.widget.CardView
import com.example.app_portfolio.R

class LoginInputCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : CardView(context, attrs, defStyleAttr) {

    private val imgInputIcon: ImageView
    private val etInput: EditText

    val text: String
        get() = etInput.text.toString()

    init {
        radius = 12f * resources.displayMetrics.density
        cardElevation = 0f
        setCardBackgroundColor(0xFFF4F4F4.toInt())

        LayoutInflater.from(context).inflate(R.layout.view_login_input, this, true)

        imgInputIcon = findViewById(R.id.imgInputIcon)
        etInput = findViewById(R.id.etInput)

        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.LoginInputCardView, 0, 0)
            val iconRes = typedArray.getResourceId(R.styleable.LoginInputCardView_cardIcon, -1)
            val hint = typedArray.getString(R.styleable.LoginInputCardView_cardHint)
            val inputTypeStr = typedArray.getString(R.styleable.LoginInputCardView_cardInputType)

            if (iconRes != -1) imgInputIcon.setImageResource(iconRes)
            if (!hint.isNullOrEmpty()) etInput.hint = hint
            
            etInput.inputType = when (inputTypeStr) {
                "textEmailAddress" -> InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
                "textPassword" -> InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                else -> InputType.TYPE_CLASS_TEXT
            }

            typedArray.recycle()
        }
    }

    fun setHint(hint: String) {
        etInput.hint = hint
    }

    fun setIcon(resId: Int) {
        imgInputIcon.setImageResource(resId)
    }

    fun setInputType(type: Int) {
        etInput.inputType = type
    }
}
