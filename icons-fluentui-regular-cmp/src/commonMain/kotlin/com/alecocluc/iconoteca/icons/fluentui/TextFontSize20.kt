package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSize20: ImageVector
    get() {
        if (_TextFontSize20 != null) {
            return _TextFontSize20!!
        }
        _TextFontSize20 = ImageVector.Builder(
            name = "TextFontSize20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 3.5f)
                curveToRelative(0.2f, 0f, 0.4f, 0.13f, 0.47f, 0.32f)
                lineToRelative(3f, 8f)
                verticalLineToRelative(0.02f)
                lineToRelative(1.5f, 3.98f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.94f, 0.36f)
                lineToRelative(-1.38f, -3.68f)
                horizontalLineToRelative(-5.3f)
                lineToRelative(-1.38f, 3.68f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.93f, 0f)
                lineTo(6.96f, 13.5f)
                horizontalLineTo(4.04f)
                lineToRelative(-1.08f, 2.69f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.92f, -0.38f)
                lineToRelative(1.2f, -2.98f)
                verticalLineToRelative(-0.03f)
                lineToRelative(1.8f, -4.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.92f, 0f)
                lineToRelative(1.8f, 4.5f)
                verticalLineToRelative(0.02f)
                lineToRelative(0.73f, 1.79f)
                lineToRelative(1.04f, -2.78f)
                verticalLineToRelative(-0.03f)
                lineToRelative(3f, -7.99f)
                arcTo(0.5f, 0.5f, 0f, false, true, 13f, 3.5f)
                close()
                moveToRelative(-2.28f, 8f)
                horizontalLineToRelative(4.56f)
                lineTo(13f, 5.42f)
                lineToRelative(-2.28f, 6.08f)
                close()
                moveToRelative(-4.16f, 1f)
                lineTo(5.5f, 9.85f)
                lineTo(4.44f, 12.5f)
                horizontalLineToRelative(2.12f)
                close()
            }
        }.build()
        return _TextFontSize20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSize20: ImageVector? = null
