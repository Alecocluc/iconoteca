package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSizeOff20: ImageVector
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
                horizontalLineToRelative(-1.44f)
                lineToRelative(-1.38f, 3.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0f)
                lineTo(6.96f, 13.5f)
                horizontalLineTo(4.04f)
                lineToRelative(-1.08f, 2.69f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.92f, -0.38f)
                lineToRelative(1.2f, -2.98f)
                verticalLineToRelative(-0.03f)
                lineToRelative(1.8f, -4.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0f)
                lineToRelative(1.8f, 4.5f)
                verticalLineToRelative(0.02f)
                lineToRelative(0.72f, 1.79f)
                lineToRelative(1.05f, -2.78f)
                verticalLineToRelative(-0.03f)
                lineToRelative(0.43f, -1.14f)
                lineToRelative(-7.81f, -7.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
                moveTo(13f, 3.5f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(3f, 8f)
                verticalLineToRelative(0.02f)
                lineToRelative(1.5f, 3.98f)
                verticalLineToRelative(0.03f)
                lineToRelative(-1.7f, -1.7f)
                lineToRelative(-0.62f, -1.65f)
                horizontalLineToRelative(-1.03f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(1.66f)
                lineTo(13f, 5.42f)
                lineTo(11.51f, 9.4f)
                lineToRelative(-0.77f, -0.78f)
                lineToRelative(1.8f, -4.79f)
                arcTo(0.5f, 0.5f, 0f, false, true, 13f, 3.5f)
                close()
                moveToRelative(-8.56f, 9f)
                horizontalLineToRelative(2.12f)
                lineTo(5.5f, 9.85f)
                lineTo(4.44f, 12.5f)
                close()
            }
        }.build()
        return _TextFontSizeOff20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSizeOff20: ImageVector? = null
