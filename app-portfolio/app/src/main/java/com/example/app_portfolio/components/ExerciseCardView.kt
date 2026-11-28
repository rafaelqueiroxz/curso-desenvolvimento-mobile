package com.example.app_portfolio.components

import android.content.Context
import android.util.AttributeSet
import android.view.LayoutInflater
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import com.example.app_portfolio.R

class ExerciseCardView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0
) : CardView(context, attrs, defStyleAttr) {

    private val tvTitle: TextView
    private val tvSubtitle: TextView
    private val imgIcon: ImageView
    private val cvIconBackground: CardView

    init {
        radius = 20f * resources.displayMetrics.density
        cardElevation = 5f * resources.displayMetrics.density
        isClickable = true
        isFocusable = true

        val ta = context.obtainStyledAttributes(intArrayOf(android.R.attr.selectableItemBackground))
        foreground = ta.getDrawable(0)
        ta.recycle()

        LayoutInflater.from(context).inflate(R.layout.view_exercise_card, this, true)

        tvTitle = findViewById(R.id.tvTitle)
        tvSubtitle = findViewById(R.id.tvSubtitle)
        imgIcon = findViewById(R.id.imgIcon)
        cvIconBackground = findViewById(R.id.cvIconBackground)

        attrs?.let {
            val typedArray = context.obtainStyledAttributes(it, R.styleable.ExerciseCardView, 0, 0)
            val title = typedArray.getString(R.styleable.ExerciseCardView_cardTitle)
            val subtitle = typedArray.getString(R.styleable.ExerciseCardView_cardSubtitle)
            val iconRes = typedArray.getResourceId(R.styleable.ExerciseCardView_cardIcon, -1)
            val iconBgColor = typedArray.getColor(R.styleable.ExerciseCardView_cardIconBackgroundColor, -1)

            if (!title.isNullOrEmpty()) tvTitle.text = title
            if (!subtitle.isNullOrEmpty()) tvSubtitle.text = subtitle
            if (iconRes != -1) imgIcon.setImageResource(iconRes)
            if (iconBgColor != -1) cvIconBackground.setCardBackgroundColor(iconBgColor)

            typedArray.recycle()
        }
    }

    fun setTitle(title: String) {
        tvTitle.text = title
    }

    fun setSubtitle(subtitle: String) {
        tvSubtitle.text = subtitle
    }

    fun setIcon(resId: Int) {
        imgIcon.setImageResource(resId)
    }

    fun setIconBackgroundColor(color: Int) {
        cvIconBackground.setCardBackgroundColor(color)
    }
}
