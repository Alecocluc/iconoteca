package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.KeyboardOptionKey: ImageVector
    get() {
        if (_KeyboardOptionKey != null) {
            return _KeyboardOptionKey!!
        }
        _KeyboardOptionKey = ImageVector.Builder(
            name = "KeyboardOptionKey",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 5f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(9f, 5f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(4.85f)
                lineToRelative(6.92f, 12f)
                horizontalLineTo(21f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-5.07f)
                close()
            }
        }.build()
        return _KeyboardOptionKey!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardOptionKey: ImageVector? = null
