package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Xstate: ImageVector
    get() {
        if (_Xstate != null) {
            return _Xstate!!
        }
        _Xstate = ImageVector.Builder(
            name = "Xstate",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.891f, 0f)
                horizontalLineToRelative(6.023f)
                lineToRelative(-6.085f, 10.563f)
                curveToRelative(-1.853f, -3.305f, -1.822f, -7.32f, 0.062f, -10.563f)
                close()
                moveToRelative(6.055f, 23.999f)
                lineTo(8.078f, 0.001f)
                horizontalLineTo(2.055f)
                lineToRelative(6.919f, 12.015f)
                lineTo(2.055f, 24f)
                horizontalLineToRelative(6.023f)
                lineTo(12f, 17.236f)
                lineTo(15.892f, 24f)
                close()
            }
        }.build()
        return _Xstate!!
    }

@Suppress("ObjectPropertyName")
private var _Xstate: ImageVector? = null
