package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextQuoteOpening20: ImageVector
    get() {
        if (_TextQuoteOpening20 != null) {
            return _TextQuoteOpening20!!
        }
        _TextQuoteOpening20 = ImageVector.Builder(
            name = "TextQuoteOpening20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1.17f, -2.12f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 0.96f, -2.76f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 2.22f, -2.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.74f, 0.75f, -1.66f, 1.67f, -2.38f, 2.98f)
                arcTo(10.83f, 10.83f, 0f, false, false, 11f, 13.5f)
                close()
                moveToRelative(-5.83f, -2.12f)
                arcTo(2.5f, 2.5f, 0f, true, true, 4f, 13.5f)
                curveToRelative(0f, -2.33f, 0.52f, -4.04f, 1.25f, -5.37f)
                arcToRelative(12.97f, 12.97f, 0f, false, true, 2.38f, -2.97f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                curveToRelative(-0.75f, 0.76f, -1.58f, 1.59f, -2.22f, 2.77f)
                arcToRelative(8.8f, 8.8f, 0f, false, false, -0.96f, 2.76f)
                close()
            }
        }.build()
        return _TextQuoteOpening20!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening20: ImageVector? = null
