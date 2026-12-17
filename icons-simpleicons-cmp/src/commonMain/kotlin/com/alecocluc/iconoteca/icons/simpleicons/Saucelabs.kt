package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Saucelabs: ImageVector
    get() {
        if (_Saucelabs != null) {
            return _Saucelabs!!
        }
        _Saucelabs = ImageVector.Builder(
            name = "Saucelabs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.4337f, 7.344f)
                curveToRelative(-0.5641f, -0.7664f, -1.469f, -1.2197f, -2.4343f, -1.2197f)
                horizontalLineTo(13.999f)
                lineTo(11.9993f, 12f)
                horizontalLineToRelative(4.8377f)
                lineToRelative(-1.9998f, 5.8755f)
                horizontalLineTo(9.9995f)
                lineToRelative(-1.9997f, 5.8755f)
                horizontalLineToRelative(9.0001f)
                curveToRelative(1.2912f, 0f, 2.438f, -0.8086f, 2.8466f, -2.0088f)
                lineTo(23.846f, 9.9922f)
                curveToRelative(0.3049f, -0.8957f, 0.1518f, -1.8807f, -0.4123f, -2.647f)
                close()
                moveToRelative(-13.434f, 4.655f)
                horizontalLineTo(7.1618f)
                lineToRelative(1.9997f, -5.8756f)
                horizontalLineToRelative(4.8378f)
                lineToRelative(2.001f, -5.8743f)
                horizontalLineTo(7f)
                curveToRelative(-1.2912f, 0f, -2.438f, 0.8086f, -2.8466f, 2.0089f)
                lineTo(0.154f, 14.0079f)
                curveToRelative(-0.3049f, 0.8956f, -0.1518f, 1.8807f, 0.4123f, 2.647f)
                curveToRelative(0.5641f, 0.7663f, 1.469f, 1.2196f, 2.4343f, 1.2196f)
                horizontalLineToRelative(7.0004f)
                lineToRelative(1.9998f, -5.8755f)
                horizontalLineTo(10.001f)
                close()
            }
        }.build()
        return _Saucelabs!!
    }

@Suppress("ObjectPropertyName")
private var _Saucelabs: ImageVector? = null
