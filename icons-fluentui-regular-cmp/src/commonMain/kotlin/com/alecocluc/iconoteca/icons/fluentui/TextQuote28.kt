package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuote28: ImageVector
    get() {
        if (_TextQuote28 != null) {
            return _TextQuote28!!
        }
        _TextQuote28 = ImageVector.Builder(
            name = "TextQuote28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.75f, 5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                arcToRelative(16.4f, 16.4f, 0f, false, true, -5.03f, 11.87f)
                arcToRelative(7.14f, 7.14f, 0f, false, true, -0.25f, 0.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -1.17f)
                lineToRelative(0.04f, -0.03f)
                arcToRelative(6.03f, 6.03f, 0f, false, false, 0.67f, -0.64f)
                arcToRelative(14.83f, 14.83f, 0f, false, false, 3.67f, -7.02f)
                arcTo(3.75f, 3.75f, 0f, true, true, 8.75f, 5f)
                close()
                moveToRelative(10.5f, 0f)
                arcTo(3.75f, 3.75f, 0f, false, true, 23f, 8.75f)
                arcToRelative(16.4f, 16.4f, 0f, false, true, -5.03f, 11.87f)
                arcToRelative(7.31f, 7.31f, 0f, false, true, -0.25f, 0.21f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -1.17f)
                lineToRelative(0.04f, -0.03f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, 0.67f, -0.64f)
                arcToRelative(14.83f, 14.83f, 0f, false, false, 3.67f, -7.02f)
                arcTo(3.75f, 3.75f, 0f, true, true, 19.25f, 5f)
                close()
                moveTo(8.75f, 6.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveToRelative(10.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
            }
        }.build()
        return _TextQuote28!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuote28: ImageVector? = null
