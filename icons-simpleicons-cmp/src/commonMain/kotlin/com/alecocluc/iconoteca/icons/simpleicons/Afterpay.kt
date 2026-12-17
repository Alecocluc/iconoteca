package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Afterpay: ImageVector
    get() {
        if (_Afterpay != null) {
            return _Afterpay!!
        }
        _Afterpay = ImageVector.Builder(
            name = "Afterpay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                curveToRelative(0f, 6.628f, 5.373f, 12f, 12f, 12f)
                curveToRelative(6.628f, 0f, 12f, -5.372f, 12f, -12f)
                curveToRelative(0f, -6.627f, -5.372f, -12f, -12f, -12f)
                close()
                moveToRelative(1.236f, 4.924f)
                arcToRelative(2.21f, 2.21f, 0f, false, true, 1.15f, 0.299f)
                lineToRelative(4.457f, 2.557f)
                curveToRelative(1.495f, 0.857f, 1.495f, 3.013f, 0f, 3.87f)
                lineToRelative(-4.457f, 2.558f)
                curveToRelative(-1.488f, 0.854f, -3.342f, -0.22f, -3.342f, -1.935f)
                verticalLineToRelative(-0.34f)
                arcToRelative(0.441f, 0.441f, 0f, false, false, -0.66f, -0.383f)
                lineTo(6.287f, 13.9f)
                arcToRelative(0.441f, 0.441f, 0f, false, false, 0f, 0.765f)
                lineToRelative(4.096f, 2.35f)
                arcToRelative(0.44f, 0.44f, 0f, false, false, 0.661f, -0.382f)
                verticalLineToRelative(-0.685f)
                curveToRelative(0f, -0.333f, 0.36f, -0.542f, 0.649f, -0.376f)
                lineToRelative(1.041f, 0.597f)
                arcToRelative(0.441f, 0.441f, 0f, false, true, 0.222f, 0.383f)
                verticalLineToRelative(0.29f)
                curveToRelative(0f, 1.715f, -1.854f, 2.789f, -3.342f, 1.935f)
                lineTo(5.157f, 16.22f)
                curveToRelative(-1.495f, -0.857f, -1.495f, -3.013f, 0f, -3.87f)
                lineToRelative(4.457f, -2.558f)
                curveToRelative(1.488f, -0.854f, 3.342f, 0.22f, 3.342f, 1.935f)
                verticalLineToRelative(0.34f)
                curveToRelative(0f, 0.34f, 0.366f, 0.551f, 0.66f, 0.383f)
                lineToRelative(4.097f, -2.35f)
                arcToRelative(0.441f, 0.441f, 0f, false, false, 0f, -0.765f)
                lineToRelative(-4.096f, -2.351f)
                arcToRelative(0.441f, 0.441f, 0f, false, false, -0.661f, 0.382f)
                verticalLineToRelative(0.685f)
                curveToRelative(0f, 0.333f, -0.36f, 0.541f, -0.649f, 0.375f)
                lineToRelative(-1.041f, -0.597f)
                arcToRelative(0.442f, 0.442f, 0f, false, true, -0.222f, -0.383f)
                verticalLineToRelative(-0.29f)
                curveToRelative(0f, -1.285f, 1.043f, -2.21f, 2.192f, -2.233f)
                close()
            }
        }.build()
        return _Afterpay!!
    }

@Suppress("ObjectPropertyName")
private var _Afterpay: ImageVector? = null
