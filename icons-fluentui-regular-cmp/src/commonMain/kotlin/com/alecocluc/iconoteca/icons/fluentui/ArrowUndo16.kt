package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUndo16: ImageVector
    get() {
        if (_ArrowUndo16 != null) {
            return _ArrowUndo16!!
        }
        _ArrowUndo16 = ImageVector.Builder(
            name = "ArrowUndo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3.84f)
                lineToRelative(3.17f, -3.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(7.8f, 13.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(5.02f, -5.03f)
                arcToRelative(3f, 3f, 0f, true, false, -4.24f, -4.24f)
                lineTo(4.76f, 7f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(3.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, true, -0.6f, -0.6f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _ArrowUndo16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo16: ImageVector? = null
