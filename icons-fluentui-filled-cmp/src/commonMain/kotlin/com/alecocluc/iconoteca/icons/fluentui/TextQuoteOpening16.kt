package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextQuoteOpening16: ImageVector
    get() {
        if (_TextQuoteOpening16 != null) {
            return _TextQuoteOpening16!!
        }
        _TextQuoteOpening16 = ImageVector.Builder(
            name = "TextQuoteOpening16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.35f, 4.85f)
                arcToRelative(7.31f, 7.31f, 0f, false, false, -2.24f, 4.36f)
                arcTo(2f, 2f, 0f, true, true, 3f, 11f)
                curveToRelative(0f, -2.6f, 0.53f, -4.74f, 2.65f, -6.86f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(7.31f, 7.31f, 0f, false, false, -2.24f, 4.36f)
                arcTo(2f, 2f, 0f, true, true, 9f, 11f)
                curveToRelative(0f, -2.6f, 0.53f, -4.74f, 2.65f, -6.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _TextQuoteOpening16!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening16: ImageVector? = null
