package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Flashforge: ImageVector
    get() {
        if (_Flashforge != null) {
            return _Flashforge!!
        }
        _Flashforge = ImageVector.Builder(
            name = "Flashforge",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(0.025f, 12f)
                lineToRelative(11.98f, -12f)
                lineToRelative(11.97f, 12f)
                lineToRelative(-11.97f, 12f)
                close()
                moveToRelative(14.544f, 2.672f)
                lineToRelative(-2.574f, 2.584f)
                verticalLineToRelative(5.916f)
                lineTo(23.177f, 11.97f)
                lineTo(11.995f, 0.76f)
                verticalLineToRelative(5.136f)
                lineTo(9.402f, 8.53f)
                verticalLineToRelative(6.123f)
                lineToRelative(5.157f, -5.196f)
                close()
            }
        }.build()
        return _Flashforge!!
    }

@Suppress("ObjectPropertyName")
private var _Flashforge: ImageVector? = null
