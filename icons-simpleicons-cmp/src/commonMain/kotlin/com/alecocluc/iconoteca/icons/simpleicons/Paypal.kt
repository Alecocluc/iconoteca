package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Paypal: ImageVector
    get() {
        if (_Paypal != null) {
            return _Paypal!!
        }
        _Paypal = ImageVector.Builder(
            name = "Paypal",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.607f, 4.653f)
                horizontalLineTo(8.941f)
                lineTo(6.645f, 19.251f)
                horizontalLineTo(1.82f)
                lineTo(4.862f, 0f)
                horizontalLineToRelative(7.995f)
                curveToRelative(3.754f, 0f, 6.375f, 2.294f, 6.473f, 5.513f)
                curveToRelative(-0.648f, -0.478f, -2.105f, -0.86f, -3.722f, -0.86f)
                moveToRelative(6.57f, 5.546f)
                curveToRelative(0f, 3.41f, -3.01f, 6.853f, -6.958f, 6.853f)
                horizontalLineToRelative(-2.493f)
                lineTo(11.595f, 24f)
                horizontalLineTo(6.74f)
                lineToRelative(1.845f, -11.538f)
                horizontalLineToRelative(3.592f)
                curveToRelative(4.208f, 0f, 7.346f, -3.634f, 7.153f, -6.949f)
                arcToRelative(5.24f, 5.24f, 0f, false, true, 2.848f, 4.686f)
                moveTo(9.653f, 5.546f)
                horizontalLineToRelative(6.408f)
                curveToRelative(0.907f, 0f, 1.942f, 0.222f, 2.363f, 0.541f)
                curveToRelative(-0.195f, 2.741f, -2.655f, 5.483f, -6.441f, 5.483f)
                horizontalLineTo(8.714f)
                close()
            }
        }.build()
        return _Paypal!!
    }

@Suppress("ObjectPropertyName")
private var _Paypal: ImageVector? = null
