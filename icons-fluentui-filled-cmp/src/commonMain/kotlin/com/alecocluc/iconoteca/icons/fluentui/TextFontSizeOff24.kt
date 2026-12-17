package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontSizeOff24: ImageVector
    get() {
        if (_TextFontSizeOff24 != null) {
            return _TextFontSizeOff24!!
        }
        _TextFontSizeOff24 = ImageVector.Builder(
            name = "TextFontSizeOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-6.28f, -6.28f)
                horizontalLineToRelative(-2.1f)
                lineToRelative(-1.4f, 3.84f)
                arcToRelative(1f, 1f, 0f, false, true, -1.87f, 0.02f)
                lineToRelative(-0.73f, -1.86f)
                horizontalLineTo(4.66f)
                lineToRelative(-0.73f, 1.86f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -0.72f)
                lineToRelative(3.5f, -9f)
                lineToRelative(0.06f, -0.14f)
                arcToRelative(1f, 1f, 0f, false, true, 1.8f, 0.14f)
                lineToRelative(2.54f, 6.53f)
                lineToRelative(1.38f, -3.76f)
                lineToRelative(-9.13f, -9.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(15.5f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, 0.66f)
                lineToRelative(5.5f, 15f)
                lineToRelative(0.04f, 0.13f)
                lineToRelative(-5.3f, -5.29f)
                horizontalLineToRelative(1.24f)
                lineTo(15.5f, 6.9f)
                lineToRelative(-1.45f, 3.97f)
                lineToRelative(-1.56f, -1.56f)
                lineToRelative(2.07f, -5.65f)
                lineToRelative(0.07f, -0.15f)
                arcTo(1f, 1f, 0f, false, true, 15.5f, 3f)
                close()
                moveTo(5.43f, 15.5f)
                horizontalLineToRelative(2.14f)
                lineTo(6.5f, 12.76f)
                lineTo(5.43f, 15.5f)
                close()
            }
        }.build()
        return _TextFontSizeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSizeOff24: ImageVector? = null
