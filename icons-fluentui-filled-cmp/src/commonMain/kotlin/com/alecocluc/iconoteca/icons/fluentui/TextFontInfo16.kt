package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontInfo16: ImageVector
    get() {
        if (_TextFontInfo16 != null) {
            return _TextFontInfo16!!
        }
        _TextFontInfo16 = ImageVector.Builder(
            name = "TextFontInfo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.7f, 1.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.4f, 0f)
                lineToRelative(-3.5f, 9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.4f, 0.52f)
                lineToRelative(0.93f, -2.51f)
                horizontalLineToRelative(2.01f)
                curveToRelative(0.13f, -0.53f, 0.33f, -1.04f, 0.6f, -1.5f)
                horizontalLineTo(3.68f)
                lineTo(5f, 4.17f)
                lineToRelative(1.11f, 3.01f)
                curveToRelative(0.33f, -0.43f, 0.73f, -0.82f, 1.18f, -1.14f)
                lineTo(5.7f, 1.74f)
                close()
                moveToRelative(4.8f, 6.14f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.24f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(0f, 5.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(0f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
            }
        }.build()
        return _TextFontInfo16!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontInfo16: ImageVector? = null
