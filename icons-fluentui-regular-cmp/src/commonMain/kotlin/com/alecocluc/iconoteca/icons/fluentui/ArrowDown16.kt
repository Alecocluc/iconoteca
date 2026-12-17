package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowDown16: ImageVector
    get() {
        if (_ArrowDown16 != null) {
            return _ArrowDown16!!
        }
        _ArrowDown16 = ImageVector.Builder(
            name = "ArrowDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(9.7f)
                lineTo(3.87f, 8.17f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.74f, 0.66f)
                lineToRelative(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, 0f)
                lineToRelative(4.5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, -0.66f)
                lineTo(8.5f, 12.2f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDown16: ImageVector? = null
