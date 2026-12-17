package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextItalic24: ImageVector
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
                moveTo(18.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.48f)
                lineToRelative(-4.93f, 13f)
                horizontalLineToRelative(3.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.48f)
                lineToRelative(4.93f, -13f)
                horizontalLineToRelative(-3.41f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _TextItalic24!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic24: ImageVector? = null
