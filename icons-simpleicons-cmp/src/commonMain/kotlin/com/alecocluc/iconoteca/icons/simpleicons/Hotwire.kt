package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hotwire: ImageVector
    get() {
        if (_Hotwire != null) {
            return _Hotwire!!
        }
        _Hotwire = ImageVector.Builder(
            name = "Hotwire",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.764f, 6.917f)
                lineToRelative(-3.48f, 0.81f)
                lineTo(16.32f, 0f)
                lineTo(7.236f, 11.705f)
                lineToRelative(4.334f, -0.854f)
                lineToRelative(-4.087f, 7.982f)
                lineToRelative(2.364f, -0.532f)
                lineTo(7.456f, 24f)
                lineToRelative(7.51f, -8.111f)
                lineToRelative(-2.77f, 0.64f)
                lineToRelative(4.568f, -9.612f)
                close()
            }
        }.build()
        return _Hotwire!!
    }

@Suppress("ObjectPropertyName")
private var _Hotwire: ImageVector? = null
