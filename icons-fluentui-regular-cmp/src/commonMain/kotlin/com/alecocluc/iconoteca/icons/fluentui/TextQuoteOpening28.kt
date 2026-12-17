package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuoteOpening28: ImageVector
    get() {
        if (_TextQuoteOpening28 != null) {
            return _TextQuoteOpening28!!
        }
        _TextQuoteOpening28 = ImageVector.Builder(
            name = "TextQuoteOpening28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 23f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                arcToRelative(16.39f, 16.39f, 0f, false, true, 5.04f, -11.87f)
                lineToRelative(0.17f, -0.15f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.94f, 1.17f)
                lineToRelative(-0.04f, 0.03f)
                arcToRelative(6.01f, 6.01f, 0f, false, false, -0.66f, 0.64f)
                arcToRelative(14.83f, 14.83f, 0f, false, false, -3.67f, 7.02f)
                arcTo(3.75f, 3.75f, 0f, true, true, 19.25f, 23f)
                close()
                moveToRelative(-10.5f, 0f)
                arcTo(3.75f, 3.75f, 0f, false, true, 5f, 19.25f)
                arcToRelative(16.4f, 16.4f, 0f, false, true, 5.04f, -11.87f)
                lineToRelative(0.17f, -0.15f)
                lineToRelative(0.07f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.94f, 1.17f)
                lineToRelative(-0.04f, 0.03f)
                arcToRelative(6.01f, 6.01f, 0f, false, false, -0.66f, 0.64f)
                arcToRelative(14.83f, 14.83f, 0f, false, false, -3.67f, 7.02f)
                arcTo(3.75f, 3.75f, 0f, true, true, 8.75f, 23f)
                close()
                moveToRelative(10.5f, -1.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
                moveToRelative(-10.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, -4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                close()
            }
        }.build()
        return _TextQuoteOpening28!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening28: ImageVector? = null
