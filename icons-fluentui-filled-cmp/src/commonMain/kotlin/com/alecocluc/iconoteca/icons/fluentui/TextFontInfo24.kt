package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextFontInfo24: ImageVector
    get() {
        if (_TextFontInfo24 != null) {
            return _TextFontInfo24!!
        }
        _TextFontInfo24 = ImageVector.Builder(
            name = "TextFontInfo24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.51f, 1.75f)
                arcToRelative(1f, 1f, 0f, false, true, 0.93f, 0.67f)
                lineToRelative(3.16f, 8.88f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -1.54f, 1.65f)
                lineToRelative(-2.6f, -7.32f)
                lineTo(6.6f, 13f)
                horizontalLineToRelative(5.42f)
                curveToRelative(-0.39f, 0.6f, -0.68f, 1.28f, -0.85f, 2f)
                horizontalLineTo(5.83f)
                lineToRelative(-1.4f, 3.61f)
                arcToRelative(1f, 1f, 0f, false, true, -1.86f, -0.72f)
                lineToRelative(6f, -15.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.94f, -0.64f)
                close()
                moveTo(17f, 16f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(1.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(23f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
            }
        }.build()
        return _TextFontInfo24!!
    }

@Suppress("ObjectPropertyName")
private var _TextFontInfo24: ImageVector? = null
