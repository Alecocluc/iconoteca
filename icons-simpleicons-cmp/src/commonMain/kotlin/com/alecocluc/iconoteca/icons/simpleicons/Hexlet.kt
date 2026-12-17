package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Hexlet: ImageVector
    get() {
        if (_Hexlet != null) {
            return _Hexlet!!
        }
        _Hexlet = ImageVector.Builder(
            name = "Hexlet",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.732f, 7.099f)
                verticalLineToRelative(6.422f)
                horizontalLineTo(7.268f)
                verticalLineTo(7.099f)
                lineTo(4.563f, 6.085f)
                verticalLineTo(24f)
                horizontalLineToRelative(2.705f)
                verticalLineToRelative(-7.775f)
                horizontalLineToRelative(9.464f)
                verticalLineTo(24f)
                horizontalLineToRelative(2.705f)
                verticalLineTo(6.085f)
                lineToRelative(-2.705f, 1.014f)
                close()
                moveToRelative(3.043f, -4.057f)
                lineTo(12f, 0f)
                lineTo(4.225f, 3.042f)
                lineTo(12f, 5.746f)
                lineToRelative(7.775f, -2.704f)
                close()
            }
        }.build()
        return _Hexlet!!
    }

@Suppress("ObjectPropertyName")
private var _Hexlet: ImageVector? = null
