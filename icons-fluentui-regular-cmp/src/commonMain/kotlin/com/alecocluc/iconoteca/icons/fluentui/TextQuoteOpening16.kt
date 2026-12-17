package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuoteOpening16: ImageVector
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
                moveTo(5f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-0.89f, -2.8f)
                curveToRelative(0.24f, -1.59f, 0.86f, -2.96f, 2.24f, -4.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                curveTo(3.53f, 6.27f, 3f, 8.4f, 3f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 1.11f, -1.8f)
                close()
                moveTo(11f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveToRelative(-0.89f, -2.8f)
                curveToRelative(0.24f, -1.59f, 0.86f, -2.96f, 2.24f, -4.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                curveTo(9.53f, 6.27f, 9f, 8.4f, 9f, 11f)
                arcToRelative(2f, 2f, 0f, true, false, 1.11f, -1.8f)
                close()
            }
        }.build()
        return _TextQuoteOpening16!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening16: ImageVector? = null
