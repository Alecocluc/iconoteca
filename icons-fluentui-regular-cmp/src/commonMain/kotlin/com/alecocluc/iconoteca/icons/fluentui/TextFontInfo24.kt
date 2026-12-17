package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontInfo24: ImageVector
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
                moveTo(9.51f, 2f)
                curveToRelative(0.31f, 0f, 0.6f, 0.2f, 0.7f, 0.5f)
                lineToRelative(3.18f, 8.97f)
                curveToRelative(-0.44f, 0.35f, -0.83f, 0.76f, -1.16f, 1.22f)
                lineTo(9.47f, 4.91f)
                lineTo(6.34f, 13f)
                horizontalLineToRelative(5.68f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(5.75f)
                lineTo(4.2f, 18.52f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.4f, -0.54f)
                lineToRelative(6f, -15.5f)
                curveToRelative(0.11f, -0.3f, 0.4f, -0.48f, 0.71f, -0.48f)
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
