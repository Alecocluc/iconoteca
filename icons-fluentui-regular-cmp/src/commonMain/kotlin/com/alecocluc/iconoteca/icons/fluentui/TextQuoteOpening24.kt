package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextQuoteOpening24: ImageVector
    get() {
        if (_TextQuoteOpening24 != null) {
            return _TextQuoteOpening24!!
        }
        _TextQuoteOpening24 = ImageVector.Builder(
            name = "TextQuoteOpening24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 19f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                curveToRelative(0f, -2.93f, 1.07f, -5.38f, 2.11f, -7.08f)
                arcToRelative(15.79f, 15.79f, 0f, false, true, 2.11f, -2.7f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 1.09f)
                lineToRelative(-0.04f, 0.03f)
                arcToRelative(6.76f, 6.76f, 0f, false, false, -0.53f, 0.58f)
                arcToRelative(14.3f, 14.3f, 0f, false, false, -1.3f, 1.8f)
                curveToRelative(-0.6f, 0.95f, -1.17f, 2.14f, -1.53f, 3.51f)
                arcTo(2.99f, 2.99f, 0f, false, true, 19f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                curveToRelative(0f, -2.93f, 1.07f, -5.38f, 2.11f, -7.08f)
                arcToRelative(15.8f, 15.8f, 0f, false, true, 2.11f, -2.7f)
                lineToRelative(0.02f, -0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 1.09f)
                lineToRelative(-0.04f, 0.03f)
                arcToRelative(6.76f, 6.76f, 0f, false, false, -0.53f, 0.58f)
                arcToRelative(14.3f, 14.3f, 0f, false, false, -1.3f, 1.8f)
                curveToRelative(-0.6f, 0.95f, -1.17f, 2.14f, -1.53f, 3.51f)
                arcTo(2.99f, 2.99f, 0f, false, true, 11f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                close()
                moveToRelative(8f, -1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _TextQuoteOpening24!!
    }

@Suppress("ObjectPropertyName")
private var _TextQuoteOpening24: ImageVector? = null
