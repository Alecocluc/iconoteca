package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUndo24: ImageVector
    get() {
        if (_ArrowUndo24 != null) {
            return _ArrowUndo24!!
        }
        _ArrowUndo24 = ImageVector.Builder(
            name = "ArrowUndo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(6.9f, 6.68f)
                lineToRelative(2.74f, -2.73f)
                arcToRelative(6.66f, 6.66f, 0f, true, true, 9.42f, 9.42f)
                lineToRelative(-8.34f, 8.34f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, -1.42f)
                lineToRelative(8.34f, -8.33f)
                arcToRelative(4.66f, 4.66f, 0f, false, false, -6.42f, -6.76f)
                lineToRelative(-0.18f, 0.17f)
                lineTo(7.41f, 9f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -0.88f, 1f)
                horizontalLineTo(4.94f)
                lineToRelative(-0.1f, -0.01f)
                lineToRelative(-0.1f, -0.03f)
                lineToRelative(-0.14f, -0.04f)
                lineToRelative(-0.08f, -0.04f)
                lineToRelative(-0.1f, -0.07f)
                arcToRelative(1f, 1f, 0f, false, true, -0.13f, -0.1f)
                lineToRelative(-0.09f, -0.1f)
                lineToRelative(-0.07f, -0.12f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-0.04f, -0.1f)
                lineToRelative(-0.01f, -0.06f)
                lineToRelative(-0.02f, -0.08f)
                verticalLineToRelative(-0.06f)
                lineTo(4f, 10f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, -0.11f)
                verticalLineToRelative(4.7f)
                lineToRelative(3.64f, -3.64f)
                lineToRelative(-2.73f, 2.73f)
                close()
            }
        }.build()
        return _ArrowUndo24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUndo24: ImageVector? = null
