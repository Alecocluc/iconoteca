package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardCapslock: ImageVector
    get() {
        if (_KeyboardCapslock != null) {
            return _KeyboardCapslock!!
        }
        _KeyboardCapslock = ImageVector.Builder(
            name = "KeyboardCapslock",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8.41f)
                lineTo(16.59f, 13f)
                lineTo(18f, 11.59f)
                lineToRelative(-6f, -6f)
                lineToRelative(-6f, 6f)
                lineTo(7.41f, 13f)
                lineTo(12f, 8.41f)
                close()
                moveTo(6f, 18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _KeyboardCapslock!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardCapslock: ImageVector? = null
