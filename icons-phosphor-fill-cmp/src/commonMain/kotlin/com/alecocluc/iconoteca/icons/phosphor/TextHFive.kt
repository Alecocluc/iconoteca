package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.TextHFive: ImageVector
    get() {
        if (_TextHFive != null) {
            return _TextHFive!!
        }
        _TextHFive = ImageVector.Builder(
            name = "TextHFive",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(128f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(128f)
                horizontalLineTo(72f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineToRelative(40f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(40f, -40f)
                arcToRelative(32f, 32f, 0f, true, true, -21.34f, 55.85f)
                arcToRelative(8f, 8f, 0f, false, true, 10.67f, -11.92f)
                arcToRelative(16f, 16f, 0f, true, false, 0f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.17f, -7.61f)
                lineToRelative(8f, -38f)
                arcTo(8f, 8f, 0f, false, true, 160f, 88f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(166.49f)
                lineTo(163f, 120.37f)
                arcTo(34.08f, 34.08f, 0f, false, true, 168f, 120f)
                close()
            }
        }.build()
        return _TextHFive!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFive: ImageVector? = null
