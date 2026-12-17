package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Shortcut: ImageVector
    get() {
        if (_Shortcut != null) {
            return _Shortcut!!
        }
        _Shortcut = ImageVector.Builder(
            name = "Shortcut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 11f)
                lineToRelative(-6f, -6f)
                verticalLineToRelative(5f)
                horizontalLineTo(8f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.65f, 1.35f, -3f, 3f, -3f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(5f)
                lineToRelative(6f, -6f)
                close()
            }
        }.build()
        return _Shortcut!!
    }

@Suppress("ObjectPropertyName")
private var _Shortcut: ImageVector? = null
