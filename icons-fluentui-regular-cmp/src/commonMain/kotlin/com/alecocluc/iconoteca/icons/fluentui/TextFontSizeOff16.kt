package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSizeOff16: ImageVector
    get() {
        if (_TextFontSizeOff16 != null) {
            return _TextFontSizeOff16!!
        }
        _TextFontSizeOff16 = ImageVector.Builder(
            name = "TextFontSizeOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.15f, 1.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(9.29f, 10f)
                horizontalLineToRelative(-0.98f)
                lineToRelative(-1.34f, 3.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0.02f)
                lineTo(5.34f, 12f)
                horizontalLineTo(2.66f)
                lineToRelative(-0.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.4f)
                lineToRelative(2.5f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0f)
                lineToRelative(2f, 4.82f)
                lineTo(7.8f, 8.5f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(10.5f, 2f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(3.73f, 10.25f)
                lineToRelative(-1.68f, -1.68f)
                lineToRelative(-0.32f, -0.9f)
                horizontalLineToRelative(-0.58f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(1.21f)
                lineTo(10.5f, 3.96f)
                lineTo(9.32f, 7.2f)
                lineToRelative(-0.78f, -0.78f)
                lineToRelative(1.5f, -4.1f)
                lineToRelative(0.02f, -0.06f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10.5f, 2f)
                close()
                moveToRelative(-7.42f, 9f)
                horizontalLineToRelative(1.84f)
                lineTo(4f, 8.8f)
                lineTo(3.08f, 11f)
                close()
            }
        }.build()
        return _TextFontSizeOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSizeOff16: ImageVector? = null
