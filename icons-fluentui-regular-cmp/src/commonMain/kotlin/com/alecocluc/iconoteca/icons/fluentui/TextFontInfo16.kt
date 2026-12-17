package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontInfo16: ImageVector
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
                moveTo(5.47f, 1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, 0f)
                lineToRelative(-3.5f, 9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.34f)
                lineTo(2.95f, 9f)
                horizontalLineToRelative(2.26f)
                curveToRelative(0.1f, -0.35f, 0.23f, -0.68f, 0.39f, -1f)
                horizontalLineTo(3.32f)
                lineTo(5f, 3.45f)
                lineToRelative(1.3f, 3.5f)
                curveToRelative(0.23f, -0.27f, 0.5f, -0.53f, 0.78f, -0.76f)
                lineTo(5.47f, 1.83f)
                close()
                moveToRelative(5.03f, 6.04f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(0f, 5.13f)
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
