package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Pyup: ImageVector
    get() {
        if (_Pyup != null) {
            return _Pyup!!
        }
        _Pyup = ImageVector.Builder(
            name = "Pyup",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.608f, 6f)
                verticalLineToRelative(12f)
                lineToRelative(3.984f, 2.3f)
                verticalLineToRelative(-12f)
                lineTo(12f, 4.6f)
                lineToRelative(6.408f, 3.7f)
                verticalLineToRelative(7.4f)
                lineTo(12f, 19.4f)
                lineToRelative(-2.95f, -1.705f)
                verticalLineToRelative(4.602f)
                lineTo(12f, 24f)
                lineToRelative(10.392f, -6f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 8.593f)
                lineToRelative(-2.95f, 1.703f)
                verticalLineToRelative(3.408f)
                lineTo(12f, 15.407f)
                lineToRelative(2.95f, -1.703f)
                verticalLineToRelative(-3.408f)
                close()
            }
        }.build()
        return _Pyup!!
    }

@Suppress("ObjectPropertyName")
private var _Pyup: ImageVector? = null
