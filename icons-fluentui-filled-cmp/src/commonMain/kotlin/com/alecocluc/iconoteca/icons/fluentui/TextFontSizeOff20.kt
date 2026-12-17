package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontSizeOff20: ImageVector
    get() {
        if (_TextFontSizeOff20 != null) {
            return _TextFontSizeOff20!!
        }
        _TextFontSizeOff20 = ImageVector.Builder(
            name = "TextFontSizeOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.15f, 2.15f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-5.36f, -5.35f)
                horizontalLineToRelative(-1.2f)
                lineTo(9.2f, 16.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, 0.01f)
                lineTo(6.92f, 14f)
                horizontalLineTo(4.26f)
                lineToRelative(-0.8f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.42f, -0.5f)
                lineTo(4.8f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.41f, -0.02f)
                lineToRelative(2.28f, 5.9f)
                lineToRelative(1.26f, -3.43f)
                lineToRelative(-7.6f, -7.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13f, 3f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(4.25f, 12.25f)
                lineToRelative(0.03f, 0.12f)
                lineToRelative(-2.42f, -2.42f)
                lineToRelative(-0.33f, -0.95f)
                horizontalLineToRelative(-0.62f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(1.6f)
                lineToRelative(-1.74f, -5.02f)
                lineToRelative(-1.31f, 3.57f)
                lineToRelative(-1.17f, -1.17f)
                lineToRelative(1.8f, -4.89f)
                curveToRelative(0.1f, -0.3f, 0.39f, -0.5f, 0.7f, -0.49f)
                close()
                moveToRelative(-8.22f, 9.5f)
                horizontalLineToRelative(1.55f)
                lineToRelative(-0.8f, -2.1f)
                lineToRelative(-0.75f, 2.1f)
                close()
            }
        }.build()
        return _TextFontSizeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSizeOff20: ImageVector? = null
