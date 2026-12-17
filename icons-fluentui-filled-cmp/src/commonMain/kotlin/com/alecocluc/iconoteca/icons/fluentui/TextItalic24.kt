package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextItalic24: ImageVector
    get() {
        if (_TextItalic24 != null) {
            return _TextItalic24!!
        }
        _TextItalic24 = ImageVector.Builder(
            name = "TextItalic24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-3.56f)
                lineToRelative(-4.55f, 12f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.75f)
                lineTo(13.3f, 6f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(9f)
                close()
            }
        }.build()
        return _TextItalic24!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic24: ImageVector? = null
