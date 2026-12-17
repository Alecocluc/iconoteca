package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vonage: ImageVector
    get() {
        if (_Vonage != null) {
            return _Vonage!!
        }
        _Vonage = ImageVector.Builder(
            name = "Vonage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.279f, 11.617f)
                lineToRelative(-4.54f, -10.07f)
                horizontalLineTo(0f)
                lineToRelative(6.797f, 15.296f)
                arcToRelative(0.084f, 0.084f, 0f, false, false, 0.153f, 0f)
                close()
                moveToRelative(9.898f, -10.07f)
                reflectiveCurveToRelative(-6.148f, 13.868f, -6.917f, 15.565f)
                curveToRelative(-1.838f, 4.056f, -3.2f, 5.07f, -4.588f, 5.289f)
                arcToRelative(0.026f, 0.026f, 0f, false, false, 0.004f, 0.052f)
                horizontalLineToRelative(4.34f)
                curveToRelative(1.911f, 0f, 3.219f, -1.285f, 5.06f, -5.341f)
                curveTo(17.72f, 15.694f, 24f, 1.547f, 24f, 1.547f)
                close()
            }
        }.build()
        return _Vonage!!
    }

@Suppress("ObjectPropertyName")
private var _Vonage: ImageVector? = null
