package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vuedotjs: ImageVector
    get() {
        if (_Vuedotjs != null) {
            return _Vuedotjs!!
        }
        _Vuedotjs = ImageVector.Builder(
            name = "Vuedotjs",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 1.61f)
                horizontalLineTo(14.06f)
                lineTo(12f, 5.16f)
                lineTo(9.94f, 1.61f)
                horizontalLineTo(0f)
                lineTo(12f, 22.39f)
                close()
                moveTo(12f, 14.08f)
                lineTo(5.16f, 2.23f)
                horizontalLineTo(9.59f)
                lineTo(12f, 6.41f)
                lineToRelative(2.41f, -4.18f)
                horizontalLineToRelative(4.43f)
                close()
            }
        }.build()
        return _Vuedotjs!!
    }

@Suppress("ObjectPropertyName")
private var _Vuedotjs: ImageVector? = null
