package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontSize16: ImageVector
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
                moveTo(10.5f, 1.75f)
                curveToRelative(0.32f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(4f, 11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.5f)
                lineTo(12.6f, 10.5f)
                horizontalLineTo(8.4f)
                lineTo(7.2f, 13.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.03f)
                lineToRelative(-0.54f, -1.29f)
                horizontalLineTo(2.73f)
                lineToRelative(-0.54f, 1.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.38f, -0.58f)
                lineToRelative(2.5f, -6f)
                lineToRelative(0.05f, -0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.33f, 0.1f)
                lineToRelative(1.76f, 4.23f)
                lineToRelative(3.34f, -9.2f)
                curveToRelative(0.11f, -0.3f, 0.4f, -0.49f, 0.71f, -0.49f)
                close()
                moveTo(3.35f, 11f)
                horizontalLineToRelative(1.3f)
                lineTo(4f, 9.45f)
                lineTo(3.35f, 11f)
                close()
                moveToRelative(5.58f, -2f)
                horizontalLineToRelative(3.14f)
                lineTo(10.5f, 4.7f)
                lineTo(8.93f, 9f)
                close()
            }
        }.build()
        return _TextFontSize16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize16: ImageVector? = null
