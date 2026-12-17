package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuoteOpening20: ImageVector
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
                moveTo(12.17f, 11.38f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 0.96f, -2.76f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 2.22f, -2.77f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.74f, 0.75f, -1.66f, 1.67f, -2.38f, 2.98f)
                arcTo(10.83f, 10.83f, 0f, false, false, 11f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1.17f, -2.12f)
                close()
                moveTo(12f, 13.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(-6.83f, -2.12f)
                arcToRelative(8.8f, 8.8f, 0f, false, true, 0.96f, -2.76f)
                arcToRelative(12.06f, 12.06f, 0f, false, true, 2.22f, -2.77f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                horizontalLineToRelative(-0.02f)
                curveToRelative(-0.74f, 0.75f, -1.66f, 1.67f, -2.38f, 2.98f)
                arcTo(10.83f, 10.83f, 0f, false, false, 4f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1.17f, -2.12f)
                close()
                moveTo(6.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _TextQuoteOpening20!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening20: ImageVector? = null
