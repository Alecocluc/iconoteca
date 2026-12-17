package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Udemy: ImageVector
    get() {
        if (_Udemy != null) {
            return _Udemy!!
        }
        _Udemy = ImageVector.Builder(
            name = "Udemy",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(5.81f, 3.573f)
                verticalLineToRelative(3.574f)
                lineToRelative(6.189f, -3.574f)
                lineToRelative(6.191f, 3.574f)
                verticalLineTo(3.573f)
                close()
                moveTo(5.81f, 10.148f)
                verticalLineToRelative(8.144f)
                curveToRelative(0f, 1.85f, 0.589f, 3.243f, 1.741f, 4.234f)
                reflectiveCurveTo(10.177f, 24f, 11.973f, 24f)
                reflectiveCurveToRelative(3.269f, -0.482f, 4.448f, -1.474f)
                curveToRelative(1.179f, -0.991f, 1.768f, -2.439f, 1.768f, -4.314f)
                verticalLineToRelative(-8.064f)
                horizontalLineToRelative(-3.242f)
                verticalLineToRelative(7.85f)
                curveToRelative(0f, 2.036f, -1.509f, 3.055f, -2.948f, 3.055f)
                curveToRelative(-1.428f, 0f, -2.947f, -0.991f, -2.947f, -3.027f)
                verticalLineToRelative(-7.878f)
                close()
            }
        }.build()
        return _Udemy!!
    }

@Suppress("ObjectPropertyName")
private var _Udemy: ImageVector? = null
