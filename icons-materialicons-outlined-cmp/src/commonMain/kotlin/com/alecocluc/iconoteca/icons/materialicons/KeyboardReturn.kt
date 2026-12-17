package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardReturn: ImageVector
    get() {
        if (_KeyboardReturn != null) {
            return _KeyboardReturn!!
        }
        _KeyboardReturn = ImageVector.Builder(
            name = "KeyboardReturn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 7f)
                verticalLineToRelative(4f)
                horizontalLineTo(5.83f)
                lineToRelative(3.58f, -3.59f)
                lineTo(8f, 6f)
                lineToRelative(-6f, 6f)
                lineToRelative(6f, 6f)
                lineToRelative(1.41f, -1.41f)
                lineTo(5.83f, 13f)
                horizontalLineTo(21f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _KeyboardReturn!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardReturn: ImageVector? = null
