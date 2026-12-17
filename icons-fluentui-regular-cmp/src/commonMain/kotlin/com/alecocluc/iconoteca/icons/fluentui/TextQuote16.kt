package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuote16: ImageVector
    get() {
        if (_TextQuote16 != null) {
            return _TextQuote16!!
        }
        _TextQuote16 = ImageVector.Builder(
            name = "TextQuote16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.89f, 2.8f)
                arcToRelative(7.31f, 7.31f, 0f, false, true, -2.24f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                curveTo(12.47f, 9.73f, 13f, 7.6f, 13f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -1.11f, 1.8f)
                close()
                moveTo(5f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                close()
                moveToRelative(0.89f, 2.8f)
                arcToRelative(7.31f, 7.31f, 0f, false, true, -2.24f, 4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                curveTo(6.47f, 9.73f, 7f, 7.6f, 7f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, -1.11f, 1.8f)
                close()
            }
        }.build()
        return _TextQuote16!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuote16: ImageVector? = null
