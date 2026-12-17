package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pinboard: ImageVector
    get() {
        if (_Pinboard != null) {
            return _Pinboard!!
        }
        _Pinboard = ImageVector.Builder(
            name = "Pinboard",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.352f, 14.585f)
                lineToRelative(-4.509f, 4.614f)
                lineToRelative(0.72f, -4.062f)
                lineTo(3.428f, 7.57f)
                lineTo(0f, 7.753f)
                lineTo(7.58f, 0f)
                verticalLineToRelative(2.953f)
                lineToRelative(7.214f, 6.646f)
                lineToRelative(4.513f, -1.105f)
                lineToRelative(-4.689f, 4.982f)
                lineTo(24f, 24f)
                lineToRelative(-10.648f, -9.415f)
                close()
            }
        }.build()
        return _Pinboard!!
    }

@Suppress("ObjectPropertyName")
private var _Pinboard: ImageVector? = null
