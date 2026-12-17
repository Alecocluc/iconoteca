package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Voidlinux: ImageVector
    get() {
        if (_Voidlinux != null) {
            return _Voidlinux!!
        }
        _Voidlinux = ImageVector.Builder(
            name = "Voidlinux",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.818f, 12f)
                arcToRelative(3.82f, 3.82f, 0f, false, true, -3.82f, 3.82f)
                arcTo(3.82f, 3.82f, 0f, false, true, 8.178f, 12f)
                arcToRelative(3.82f, 3.82f, 0f, false, true, 3.82f, -3.82f)
                arcToRelative(3.82f, 3.82f, 0f, false, true, 3.82f, 3.82f)
                close()
                moveToRelative(3.179f, 9.73f)
                lineToRelative(-2.726f, -2.725f)
                arcTo(8.212f, 8.212f, 0f, false, true, 12f, 20.212f)
                arcTo(8.212f, 8.212f, 0f, false, true, 3.788f, 12f)
                arcToRelative(8.212f, 8.212f, 0f, false, true, 1.209f, -4.269f)
                lineToRelative(-2.73f, -2.73f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                curveToRelative(0f, 6.627f, 5.373f, 12f, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 6.997f, -2.27f)
                close()
                moveTo(12f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -6.997f, 2.27f)
                lineTo(7.73f, 4.994f)
                arcTo(8.212f, 8.212f, 0f, false, true, 12f, 3.788f)
                arcTo(8.212f, 8.212f, 0f, false, true, 20.212f, 12f)
                arcToRelative(8.212f, 8.212f, 0f, false, true, -1.209f, 4.269f)
                lineToRelative(2.73f, 2.73f)
                arcTo(12f, 12f, 0f, false, false, 24f, 12f)
                curveToRelative(0f, -6.627f, -5.373f, -12f, -12f, -12f)
                close()
            }
        }.build()
        return _Voidlinux!!
    }

@Suppress("ObjectPropertyName")
private var _Voidlinux: ImageVector? = null
