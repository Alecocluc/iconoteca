package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Microbit: ImageVector
    get() {
        if (_Microbit != null) {
            return _Microbit!!
        }
        _Microbit = ImageVector.Builder(
            name = "Microbit",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.857f, 5.143f)
                arcTo(6.865f, 6.865f, 0f, false, false, 0f, 12f)
                arcToRelative(6.864f, 6.864f, 0f, false, false, 6.857f, 6.857f)
                horizontalLineToRelative(10.287f)
                arcTo(6.863f, 6.863f, 0f, false, false, 24f, 12f)
                curveToRelative(0f, -3.781f, -3.075f, -6.857f, -6.856f, -6.857f)
                close()
                moveToRelative(0f, 2.744f)
                horizontalLineToRelative(10.287f)
                arcTo(4.117f, 4.117f, 0f, false, true, 21.257f, 12f)
                arcToRelative(4.119f, 4.119f, 0f, false, true, -4.113f, 4.116f)
                horizontalLineTo(6.857f)
                arcTo(4.12f, 4.12f, 0f, false, true, 2.743f, 12f)
                arcToRelative(4.118f, 4.118f, 0f, false, true, 4.114f, -4.113f)
                close()
                moveToRelative(10.168f, 2.729f)
                arcToRelative(1.385f, 1.385f, 0f, true, false, 0.003f, 2.77f)
                arcToRelative(1.385f, 1.385f, 0f, false, false, -0.003f, -2.77f)
                close()
                moveToRelative(-10.166f, 0f)
                arcToRelative(1.385f, 1.385f, 0f, true, false, -0.003f, 2.771f)
                arcToRelative(1.385f, 1.385f, 0f, false, false, 0.003f, -2.77f)
                close()
            }
        }.build()
        return _Microbit!!
    }

@Suppress("ObjectPropertyName")
private var _Microbit: ImageVector? = null
