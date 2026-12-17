package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.KeyboardControlKey: ImageVector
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
                moveTo(5.71f, 12.71f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                lineTo(12f, 7.83f)
                lineToRelative(4.88f, 4.88f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, 1.41f, -1.41f)
                lineTo(12.7f, 5.71f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, -1.41f, 0f)
                lineTo(5.7f, 11.3f)
                curveToRelative(-0.38f, 0.38f, -0.38f, 1.02f, 0.01f, 1.41f)
                close()
            }
        }.build()
        return _KeyboardControlKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardControlKey: ImageVector? = null
