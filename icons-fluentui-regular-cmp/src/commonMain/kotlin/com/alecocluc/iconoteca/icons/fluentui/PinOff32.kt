package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PinOff32: ImageVector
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
                lineToRelative(-1.23f, 3.68f)
                arcToRelative(2f, 2f, 0f, false, true, -3.31f, 0.78f)
                lineToRelative(-4.15f, -4.15f)
                lineTo(5.41f, 28f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1.41f)
                lineToRelative(6.09f, -6.09f)
                lineToRelative(-4.15f, -4.15f)
                arcToRelative(2f, 2f, 0f, false, true, 0.78f, -3.31f)
                lineToRelative(3.68f, -1.23f)
                lineToRelative(-8.1f, -8.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.42f)
                lineToRelative(26f, 26f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.42f)
                lineToRelative(-8.11f, -8.1f)
                close()
                moveToRelative(-1.58f, -1.58f)
                lineToRelative(-6.63f, -6.63f)
                lineToRelative(-4.63f, 1.55f)
                lineToRelative(9.71f, 9.7f)
                lineToRelative(1.55f, -4.62f)
                close()
                moveToRelative(8.22f, -5.55f)
                lineToRelative(-5.89f, 2.94f)
                lineToRelative(1.5f, 1.49f)
                lineToRelative(5.28f, -2.64f)
                arcToRelative(4f, 4f, 0f, false, false, 1.04f, -6.41f)
                lineToRelative(-6.6f, -6.61f)
                arcToRelative(4f, 4f, 0f, false, false, -6.42f, 1.04f)
                lineTo(13.1f, 9.56f)
                lineToRelative(1.5f, 1.5f)
                lineToRelative(2.93f, -5.89f)
                arcToRelative(2f, 2f, 0f, false, true, 3.2f, -0.52f)
                lineToRelative(6.62f, 6.61f)
                arcToRelative(2f, 2f, 0f, false, true, -0.52f, 3.2f)
                close()
            }
        }.build()
        return _PinOff32!!
    }

@Suppress("ObjectPropertyName")
private var _PinOff32: ImageVector? = null
