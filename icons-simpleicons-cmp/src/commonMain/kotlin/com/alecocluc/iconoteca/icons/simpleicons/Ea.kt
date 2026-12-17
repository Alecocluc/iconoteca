package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ea: ImageVector
    get() {
        if (_Ea != null) {
            return _Ea!!
        }
        _Ea = ImageVector.Builder(
            name = "Ea",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.635f, 6.162f)
                lineToRelative(-5.928f, 9.377f)
                horizontalLineTo(4.24f)
                lineToRelative(1.508f, -2.3f)
                horizontalLineToRelative(4.024f)
                lineToRelative(1.474f, -2.335f)
                horizontalLineTo(2.264f)
                lineTo(0.79f, 13.239f)
                horizontalLineToRelative(2.156f)
                lineTo(0f, 17.84f)
                horizontalLineToRelative(12.072f)
                lineToRelative(4.563f, -7.259f)
                lineToRelative(1.652f, 2.66f)
                horizontalLineToRelative(-1.401f)
                lineToRelative(-1.473f, 2.299f)
                horizontalLineToRelative(4.347f)
                lineToRelative(1.473f, 2.3f)
                horizontalLineTo(24f)
                close()
                moveToRelative(-11.461f, 0.107f)
                lineTo(3.7f, 8.604f)
                lineToRelative(9.52f, -0.035f)
                lineToRelative(1.474f, -2.3f)
                close()
            }
        }.build()
        return _Ea!!
    }

@Suppress("ObjectPropertyName")
private var _Ea: ImageVector? = null
