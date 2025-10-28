package com.icc.practica7.ui.theme

import android.content.Context
import android.util.AttributeSet
import android.view.HapticFeedbackConstants
import android.view.animation.ScaleAnimation
import androidx.appcompat.widget.AppCompatButton
import androidx.core.content.ContextCompat
import com.icc.practica7.R

class AnimatedButton @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = R.attr.animatedButtonStyle
) : AppCompatButton(context, attrs, defStyleAttr) {

    private var normalColor: Int = ContextCompat.getColor(context, R.color.teal_700)
    private var pressedColor: Int = ContextCompat.getColor(context, R.color.teal_200)
    private var roundness: Float = 40f

    init {
        val a = context.obtainStyledAttributes(attrs, R.styleable.AnimatedButton, defStyleAttr, 0)
        normalColor = a.getColor(R.styleable.AnimatedButton_normalColor, normalColor)
        pressedColor = a.getColor(R.styleable.AnimatedButton_pressedColor, pressedColor)
        roundness = a.getDimension(R.styleable.AnimatedButton_cornerRadius, 40f)
        a.recycle()

        background = ContextCompat.getDrawable(context, R.drawable.bg_animated_button)
        setBackgroundColor(normalColor)
        contentDescription = text

        setOnClickListener {
            startPressAnimation()
        }
    }

    private fun startPressAnimation() {
        val anim = ScaleAnimation(
            1f, 0.9f, 1f, 0.9f,
            (width / 2).toFloat(), (height / 2).toFloat()
        )
        anim.duration = 100
        anim.fillAfter = false
        startAnimation(anim)
        performHapticFeedback(HapticFeedbackConstants.VIRTUAL_KEY)
    }
}