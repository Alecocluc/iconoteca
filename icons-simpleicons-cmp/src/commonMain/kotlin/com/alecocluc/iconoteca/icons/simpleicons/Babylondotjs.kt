package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Babylondotjs: ImageVector
    get() {
        if (_Babylondotjs != null) {
            return _Babylondotjs!!
        }
        _Babylondotjs = ImageVector.Builder(
            name = "Babylondotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                lineTo(1.607f, 6.002f)
                verticalLineToRelative(12f)
                lineTo(12f, 24f)
                lineToRelative(10.393f, -6f)
                verticalLineTo(6f)
                lineTo(19.14f, 4.123f)
                lineTo(16.01f, 5.93f)
                lineToRelative(3.252f, 1.879f)
                verticalLineToRelative(8.384f)
                lineTo(12f, 20.387f)
                lineToRelative(-7.264f, -4.194f)
                verticalLineTo(7.807f)
                lineToRelative(10.393f, -6f)
                close()
                moveToRelative(0f, 8.244f)
                lineToRelative(-3.254f, 1.879f)
                verticalLineToRelative(3.754f)
                horizontalLineToRelative(0.002f)
                verticalLineToRelative(0.004f)
                lineTo(12f, 15.758f)
                lineToRelative(3.252f, -1.877f)
                verticalLineToRelative(-3.76f)
                close()
            }
        }.build()
        return _Babylondotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Babylondotjs: ImageVector? = null
