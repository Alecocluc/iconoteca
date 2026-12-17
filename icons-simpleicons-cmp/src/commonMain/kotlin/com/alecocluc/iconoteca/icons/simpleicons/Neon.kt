package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Neon: ImageVector
    get() {
        if (_Neon != null) {
            return _Neon!!
        }
        _Neon = ImageVector.Builder(
            name = "Neon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                verticalLineTo(24f)
                lineToRelative(-9.365f, -8.045f)
                verticalLineTo(24f)
                horizontalLineTo(0f)
                verticalLineTo(0f)
                close()
                moveTo(2.942f, 21.087f)
                horizontalLineToRelative(8.751f)
                verticalLineTo(9.563f)
                lineToRelative(9.365f, 8.204f)
                verticalLineTo(2.919f)
                lineTo(2.942f, 2.914f)
                close()
            }
        }.build()
        return _Neon!!
    }

@Suppress("ObjectPropertyName")
private var _Neon: ImageVector? = null
