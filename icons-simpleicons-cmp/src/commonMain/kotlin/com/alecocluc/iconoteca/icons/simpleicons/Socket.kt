package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Socket: ImageVector
    get() {
        if (_Socket != null) {
            return _Socket!!
        }
        _Socket = ImageVector.Builder(
            name = "Socket",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.93f, 11.171f)
                curveToRelative(0f, 5.92f, 3.778f, 10.957f, 9.063f, 12.829f)
                arcToRelative(13.652f, 13.652f, 0f, false, false, 6.513f, -4.89f)
                arcToRelative(13.497f, 13.497f, 0f, false, false, 2.564f, -7.939f)
                verticalLineTo(3.274f)
                lineTo(11.997f, 0f)
                lineTo(2.933f, 3.274f)
                verticalLineToRelative(7.897f)
                close()
                moveToRelative(7.491f, -6.09f)
                horizontalLineToRelative(4.208f)
                lineTo(13.34f, 9.47f)
                horizontalLineToRelative(2.292f)
                lineToRelative(-6.264f, 9.446f)
                lineToRelative(1.486f, -6.858f)
                horizontalLineTo(8.365f)
                close()
            }
        }.build()
        return _Socket!!
    }

@Suppress("ObjectPropertyName")
private var _Socket: ImageVector? = null
