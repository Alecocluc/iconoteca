package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardControlKey: ImageVector
    get() {
        if (_KeyboardControlKey != null) {
            return _KeyboardControlKey!!
        }
        _KeyboardControlKey = ImageVector.Builder(
            name = "KeyboardControlKey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(5f, 12f)
                lineToRelative(1.41f, 1.41f)
                lineTo(12f, 7.83f)
                lineToRelative(5.59f, 5.58f)
                lineTo(19f, 12f)
                lineToRelative(-7f, -7f)
                close()
            }
        }.build()
        return _KeyboardControlKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardControlKey: ImageVector? = null
