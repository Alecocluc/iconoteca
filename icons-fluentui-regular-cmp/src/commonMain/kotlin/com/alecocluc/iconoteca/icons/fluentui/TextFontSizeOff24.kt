package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontSizeOff24: ImageVector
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
                lineTo(13.94f, 15f)
                horizontalLineToRelative(-1.39f)
                lineToRelative(-1.58f, 4.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.35f, 0.45f)
                lineToRelative(-0.1f, 0.05f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.92f, -0.33f)
                lineToRelative(-0.05f, -0.1f)
                lineToRelative(-1f, -2.52f)
                horizontalLineToRelative(-4.1f)
                lineToRelative(-1f, 2.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.88f, 0.45f)
                lineToRelative(-0.1f, -0.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.45f, -0.87f)
                lineToRelative(0.03f, -0.1f)
                lineToRelative(3.76f, -9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.34f, -0.1f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(3.01f, 7.64f)
                lineToRelative(1.53f, -4.3f)
                lineToRelative(-9.52f, -9.53f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveTo(15.04f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.37f, -0.11f)
                lineToRelative(0.05f, 0.1f)
                lineToRelative(5.37f, 15.16f)
                lineToRelative(-2.46f, -2.47f)
                lineToRelative(-0.42f, -1.18f)
                horizontalLineToRelative(-0.77f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineToRelative(1.73f)
                lineTo(15.75f, 6f)
                lineToRelative(-1.72f, 4.84f)
                lineToRelative(-1.18f, -1.17f)
                lineToRelative(2.2f, -6.17f)
                close()
                moveToRelative(-10f, 12f)
                horizontalLineToRelative(2.92f)
                lineTo(6.5f, 11.8f)
                lineToRelative(-1.46f, 3.7f)
                close()
            }
        }.build()
        return _TextFontSizeOff24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontSizeOff24: ImageVector? = null
