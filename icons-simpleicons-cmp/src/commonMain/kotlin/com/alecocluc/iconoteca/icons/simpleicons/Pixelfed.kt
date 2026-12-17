package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pixelfed: ImageVector
    get() {
        if (_Pixelfed != null) {
            return _Pixelfed!!
        }
        _Pixelfed = ImageVector.Builder(
            name = "Pixelfed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 24f)
                curveTo(5.3726f, 24f, 0f, 18.6274f, 0f, 12f)
                reflectiveCurveTo(5.3726f, 0f, 12f, 0f)
                reflectiveCurveToRelative(12f, 5.3726f, 12f, 12f)
                reflectiveCurveToRelative(-5.3726f, 12f, -12f, 12f)
                moveToRelative(-0.9526f, -9.3802f)
                horizontalLineToRelative(2.2014f)
                curveToRelative(2.0738f, 0f, 3.7549f, -1.6366f, 3.7549f, -3.6554f)
                reflectiveCurveTo(15.3226f, 7.309f, 13.2488f, 7.309f)
                horizontalLineToRelative(-3.1772f)
                curveToRelative(-1.1964f, 0f, -2.1663f, 0.9442f, -2.1663f, 2.1089f)
                verticalLineToRelative(8.208f)
                close()
            }
        }.build()
        return _Pixelfed!!
    }

@Suppress("ObjectPropertyName")
private var _Pixelfed: ImageVector? = null
