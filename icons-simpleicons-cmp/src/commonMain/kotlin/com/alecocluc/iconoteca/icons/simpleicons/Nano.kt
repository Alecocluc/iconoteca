package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Nano: ImageVector
    get() {
        if (_Nano != null) {
            return _Nano!!
        }
        _Nano = ImageVector.Builder(
            name = "Nano",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(3.723f, 0f)
                lineToRelative(6.875f, 10.76f)
                horizontalLineTo(4.775f)
                verticalLineToRelative(1.365f)
                horizontalLineToRelative(5.881f)
                lineToRelative(-1.76f, 2.73f)
                horizontalLineToRelative(-4.12f)
                verticalLineToRelative(1.364f)
                horizontalLineToRelative(3.242f)
                lineTo(3.006f, 24f)
                horizontalLineToRelative(1.85f)
                lineToRelative(5.068f, -7.781f)
                horizontalLineToRelative(4.215f)
                lineTo(19.129f, 24f)
                horizontalLineToRelative(1.865f)
                lineToRelative(-4.941f, -7.781f)
                horizontalLineToRelative(3.232f)
                verticalLineToRelative(-1.364f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-1.732f, -2.73f)
                horizontalLineToRelative(5.832f)
                verticalLineTo(10.76f)
                horizontalLineToRelative(-5.803f)
                lineTo(20.45f, 0f)
                horizontalLineToRelative(-1.785f)
                lineToRelative(-6.588f, 10.107f)
                lineTo(5.627f, 0f)
                horizontalLineTo(3.723f)
                close()
                moveToRelative(8.324f, 12.959f)
                lineToRelative(1.217f, 1.896f)
                horizontalLineToRelative(-2.451f)
                lineToRelative(1.234f, -1.896f)
                close()
            }
        }.build()
        return _Nano!!
    }

@Suppress("ObjectPropertyName")
private var _Nano: ImageVector? = null
