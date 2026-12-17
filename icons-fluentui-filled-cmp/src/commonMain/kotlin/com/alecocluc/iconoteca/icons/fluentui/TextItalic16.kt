package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextItalic16: ImageVector
    get() {
        if (_TextItalic16 != null) {
            return _TextItalic16!!
        }
        _TextItalic16 = ImageVector.Builder(
            name = "TextItalic16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.8f, 2f)
                horizontalLineTo(7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9f)
                lineToRelative(-3.43f, 9f)
                horizontalLineTo(3.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(7.19f)
                lineToRelative(3.43f, -9f)
                horizontalLineToRelative(2.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _TextItalic16!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic16: ImageVector? = null
