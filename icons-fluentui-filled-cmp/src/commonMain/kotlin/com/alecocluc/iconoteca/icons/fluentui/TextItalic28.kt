package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextItalic28: ImageVector
    get() {
        if (_TextItalic28 != null) {
            return _TextItalic28!!
        }
        _TextItalic28 = ImageVector.Builder(
            name = "TextItalic28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineToRelative(-3.8f)
                lineToRelative(-6.25f, 16.5f)
                horizontalLineTo(16f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.8f)
                lineTo(16.06f, 6f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(10f)
                close()
            }
        }.build()
        return _TextItalic28!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic28: ImageVector? = null
