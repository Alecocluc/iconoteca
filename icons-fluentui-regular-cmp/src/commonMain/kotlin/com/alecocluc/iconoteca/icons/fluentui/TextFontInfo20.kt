package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextFontInfo20: ImageVector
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
                moveTo(7.96f, 3.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.94f, -0.02f)
                lineTo(4.29f, 11f)
                horizontalLineToRelative(-0.02f)
                verticalLineToRelative(0.05f)
                lineToRelative(-1.24f, 3.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.94f, 0.36f)
                lineTo(4.98f, 12f)
                horizontalLineToRelative(3.23f)
                curveToRelative(0.1f, -0.35f, 0.23f, -0.68f, 0.39f, -1f)
                horizontalLineTo(5.36f)
                lineToRelative(2.1f, -5.54f)
                lineToRelative(1.65f, 4.73f)
                curveToRelative(0.23f, -0.3f, 0.48f, -0.58f, 0.77f, -0.83f)
                lineTo(7.96f, 3.84f)
                close()
                moveToRelative(5.54f, 7.04f)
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
