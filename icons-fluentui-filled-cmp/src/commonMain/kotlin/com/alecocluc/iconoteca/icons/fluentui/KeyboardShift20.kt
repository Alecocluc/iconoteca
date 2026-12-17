package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardShift20: ImageVector
    get() {
        if (_KeyboardShift20 != null) {
            return _KeyboardShift20!!
        }
        _KeyboardShift20 = ImageVector.Builder(
            name = "KeyboardShift20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.14f, 2.53f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.28f, 0f)
                lineToRelative(-6.62f, 7.8f)
                arcTo(1f, 1f, 0f, false, false, 3f, 11.98f)
                horizontalLineToRelative(3f)
                verticalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-5.02f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 0.76f, -1.65f)
                lineToRelative(-6.62f, -7.8f)
                close()
            }
        }.build()
        return _KeyboardShift20!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShift20: ImageVector? = null
