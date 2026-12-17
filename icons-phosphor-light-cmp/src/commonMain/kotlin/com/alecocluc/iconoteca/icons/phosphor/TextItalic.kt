package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextItalic: ImageVector
    get() {
        if (_TextItalic != null) {
            return _TextItalic!!
        }
        _TextItalic = ImageVector.Builder(
            name = "TextItalic",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198f, 56f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(156.32f)
                lineToRelative(-44f, 132f)
                horizontalLineTo(144f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(99.68f)
                lineToRelative(44f, -132f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 198f, 56f)
                close()
            }
        }.build()
        return _TextItalic!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic: ImageVector? = null
