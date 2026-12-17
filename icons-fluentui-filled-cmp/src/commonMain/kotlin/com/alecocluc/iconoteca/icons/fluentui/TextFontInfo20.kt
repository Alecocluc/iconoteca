package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontInfo20: ImageVector
    get() {
        if (_TextFontInfo20 != null) {
            return _TextFontInfo20!!
        }
        _TextFontInfo20 = ImageVector.Builder(
            name = "TextFontInfo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.2f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, -0.02f)
                lineTo(2.8f, 14.23f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.4f, 0.54f)
                lineToRelative(0.86f, -2.27f)
                horizontalLineTo(8.1f)
                curveToRelative(0.1f, -0.53f, 0.27f, -1.03f, 0.51f, -1.5f)
                horizontalLineTo(5.63f)
                lineToRelative(1.82f, -4.8f)
                lineToRelative(1.48f, 4.24f)
                curveToRelative(0.32f, -0.47f, 0.7f, -0.9f, 1.15f, -1.25f)
                lineTo(8.2f, 3.75f)
                close()
                moveToRelative(5.3f, 7.13f)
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
        return _TextFontInfo20!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontInfo20: ImageVector? = null
