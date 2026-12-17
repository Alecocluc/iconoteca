package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUp16: ImageVector
    get() {
        if (_ArrowUp16 != null) {
            return _ArrowUp16!!
        }
        _ArrowUp16 = ImageVector.Builder(
            name = "ArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(3.8f)
                lineToRelative(3.63f, 4.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.66f)
                lineToRelative(-4.5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0f)
                lineToRelative(-4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, 0.66f)
                lineTo(7.5f, 3.8f)
                verticalLineToRelative(9.7f)
                close()
            }
        }.build()
        return _ArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp16: ImageVector? = null
