package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUndo32: ImageVector
    get() {
        if (_ArrowUndo32 != null) {
            return _ArrowUndo32!!
        }
        _ArrowUndo32 = ImageVector.Builder(
            name = "ArrowUndo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.37f, 7.04f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, -4.61f, -2.1f)
                arcToRelative(7f, 7f, 0f, false, false, -5f, 2.57f)
                lineTo(8.38f, 14f)
                horizontalLineTo(17f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(8.54f)
                lineToRelative(5.24f, -6.33f)
                lineToRelative(0.01f, -0.01f)
                arcToRelative(9f, 9f, 0f, false, true, 6.45f, -3.25f)
                arcToRelative(7.9f, 7.9f, 0f, false, true, 6.17f, 2.77f)
                arcToRelative(8.42f, 8.42f, 0f, false, true, -0.01f, 11.2f)
                lineToRelative(-5.58f, 5.83f)
                lineToRelative(-5.44f, 5.63f)
                lineToRelative(-0.32f, 0.32f)
                arcToRelative(1f, 1f, 0f, false, true, -1.43f, -1.4f)
                lineToRelative(0.31f, -0.31f)
                lineToRelative(5.43f, -5.62f)
                lineToRelative(5.56f, -5.82f)
                arcToRelative(6.42f, 6.42f, 0f, false, false, -0.02f, -8.5f)
                close()
            }
        }.build()
        return _ArrowUndo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo32: ImageVector? = null
