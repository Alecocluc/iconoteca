package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextItalic20: ImageVector
    get() {
        if (_TextItalic20 != null) {
            return _TextItalic20!!
        }
        _TextItalic20 = ImageVector.Builder(
            name = "TextItalic20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.23f)
                lineTo(8.59f, 15.5f)
                horizontalLineToRelative(2.66f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.23f)
                lineTo(11.41f, 4f)
                horizontalLineTo(8.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 8f, 3.25f)
                close()
            }
        }.build()
        return _TextItalic20!!
    }

@Suppress("ObjectPropertyName")
private var _TextItalic20: ImageVector? = null
