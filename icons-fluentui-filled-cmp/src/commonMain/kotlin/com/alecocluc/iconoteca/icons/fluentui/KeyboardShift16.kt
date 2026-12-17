package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardShift16: ImageVector
    get() {
        if (_KeyboardShift16 != null) {
            return _KeyboardShift16!!
        }
        _KeyboardShift16 = ImageVector.Builder(
            name = "KeyboardShift16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.18f, 1.57f)
                arcToRelative(1.51f, 1.51f, 0f, false, false, -2.36f, 0f)
                lineToRelative(-4.6f, 5.8f)
                arcTo(1f, 1f, 0f, false, false, 3f, 9f)
                horizontalLineToRelative(1.98f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1.01f)
                horizontalLineToRelative(4.02f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, false, 0.8f, -1.63f)
                lineToRelative(-4.6f, -5.8f)
                close()
            }
        }.build()
        return _KeyboardShift16!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShift16: ImageVector? = null
