package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PinOff32: ImageVector
    get() {
        if (_PinOff32 != null) {
            return _PinOff32!!
        }
        _PinOff32 = ImageVector.Builder(
            name = "PinOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.19f, 21.6f)
                lineToRelative(8.1f, 8.1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.4f)
                lineToRelative(8.1f, 8.11f)
                lineToRelative(-3.67f, 1.23f)
                arcToRelative(2f, 2f, 0f, false, false, -0.78f, 3.31f)
                lineToRelative(4.15f, 4.15f)
                lineTo(4f, 26.59f)
                verticalLineTo(28f)
                horizontalLineToRelative(1.41f)
                lineToRelative(6.09f, -6.09f)
                lineToRelative(4.15f, 4.15f)
                arcToRelative(2f, 2f, 0f, false, false, 3.31f, -0.78f)
                lineToRelative(1.23f, -3.68f)
                close()
                moveToRelative(7.53f, -5.34f)
                lineToRelative(-5.28f, 2.64f)
                lineToRelative(-9.34f, -9.34f)
                lineToRelative(2.64f, -5.28f)
                arcToRelative(4f, 4f, 0f, false, true, 6.41f, -1.04f)
                lineToRelative(6.61f, 6.61f)
                arcToRelative(4f, 4f, 0f, false, true, -1.04f, 6.4f)
                close()
            }
        }.build()
        return _PinOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff32: ImageVector? = null
