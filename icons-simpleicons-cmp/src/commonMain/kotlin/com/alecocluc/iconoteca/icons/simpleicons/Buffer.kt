package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Buffer: ImageVector
    get() {
        if (_Buffer != null) {
            return _Buffer!!
        }
        _Buffer = ImageVector.Builder(
            name = "Buffer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.371f, 5.476f)
                lineTo(11.943f, 0f)
                lineToRelative(10.686f, 5.476f)
                lineToRelative(-10.686f, 5.495f)
                close()
                moveToRelative(3.36f, 4.81f)
                lineToRelative(7.212f, 3.547f)
                lineToRelative(7.288f, -3.547f)
                lineToRelative(3.398f, 1.655f)
                lineToRelative(-10.686f, 5.202f)
                lineTo(1.371f, 11.94f)
                close()
                moveToRelative(0f, 6.171f)
                lineToRelative(7.212f, 3.911f)
                lineToRelative(7.288f, -3.91f)
                lineToRelative(3.398f, 1.815f)
                lineTo(11.943f, 24f)
                lineTo(1.371f, 18.273f)
                close()
            }
        }.build()
        return _Buffer!!
    }

@Suppress("ObjectPropertyName")
private var _Buffer: ImageVector? = null
