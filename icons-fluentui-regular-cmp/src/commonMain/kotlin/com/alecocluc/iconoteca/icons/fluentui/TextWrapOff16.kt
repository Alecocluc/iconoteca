package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextWrapOff16: ImageVector
    get() {
        if (_TextWrapOff16 != null) {
            return _TextWrapOff16!!
        }
        _TextWrapOff16 = ImageVector.Builder(
            name = "TextWrapOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.15f, 14.85f)
                lineTo(11.29f, 12f)
                horizontalLineTo(9.71f)
                lineToRelative(0.64f, 0.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineTo(9.29f, 10f)
                lineToRelative(-2f, -2f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(3.8f)
                lineToRelative(-3f, -3f)
                horizontalLineToRelative(-0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.18f, -0.97f)
                lineTo(1.15f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(13f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                close()
                moveTo(10.12f, 8f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(3.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.27f, 4.65f)
                lineToRelative(-0.74f, -0.74f)
                arcTo(1.5f, 1.5f, 0f, false, false, 12.5f, 8f)
                horizontalLineToRelative(-2.38f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(-1f, -1f)
                horizontalLineToRelative(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6.12f)
                close()
                moveTo(6f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                close()
            }
        }.build()
        return _TextWrapOff16!!
    }

@Suppress("ObjectPropertyName")
private var _TextWrapOff16: ImageVector? = null
