package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSize16: ImageVector
    get() {
        if (_TextFontSize16 != null) {
            return _TextFontSize16!!
        }
        _TextFontSize16 = ImageVector.Builder(
            name = "TextFontSize16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2f)
                curveToRelative(0.21f, 0f, 0.4f, 0.13f, 0.47f, 0.33f)
                lineToRelative(4f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, 0.34f)
                lineTo(12.7f, 10f)
                horizontalLineTo(8.3f)
                lineToRelative(-1.33f, 3.67f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0.02f)
                lineTo(5.34f, 12f)
                horizontalLineTo(2.66f)
                lineToRelative(-0.7f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, -0.4f)
                lineToRelative(2.5f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0f)
                lineToRelative(2f, 4.82f)
                lineToRelative(3.57f, -9.8f)
                lineToRelative(0.03f, -0.06f)
                arcTo(0.5f, 0.5f, 0f, false, true, 10.5f, 2f)
                close()
                moveToRelative(-7.42f, 9f)
                horizontalLineToRelative(1.84f)
                lineTo(4f, 8.8f)
                lineTo(3.08f, 11f)
                close()
                moveToRelative(5.59f, -2f)
                horizontalLineToRelative(3.66f)
                lineTo(10.5f, 3.96f)
                lineTo(8.67f, 9f)
                close()
            }
        }.build()
        return _TextFontSize16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize16: ImageVector? = null
