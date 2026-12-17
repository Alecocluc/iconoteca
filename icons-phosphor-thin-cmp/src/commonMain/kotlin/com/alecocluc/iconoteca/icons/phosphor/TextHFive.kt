package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHFive: ImageVector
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
                moveTo(244f, 180f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                arcToRelative(31.62f, 31.62f, 0f, false, true, -22.86f, -9.2f)
                arcToRelative(4f, 4f, 0f, false, true, 5.72f, -5.6f)
                arcTo(23.67f, 23.67f, 0f, false, false, 212f, 204f)
                arcToRelative(24f, 24f, 0f, false, false, 0f, -48f)
                arcToRelative(23.67f, 23.67f, 0f, false, false, -17.14f, 6.8f)
                arcToRelative(4f, 4f, 0f, false, true, -6.81f, -3.46f)
                lineToRelative(8f, -48f)
                arcTo(4f, 4f, 0f, false, true, 200f, 108f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(203.39f)
                lineToRelative(-5.87f, 35.21f)
                arcTo(33.26f, 33.26f, 0f, false, true, 212f, 148f)
                arcTo(32f, 32f, 0f, false, true, 244f, 180f)
                close()
                moveTo(144f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                horizontalLineTo(44f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(120f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 144f, 52f)
                close()
            }
        }.build()
        return _TextHFive!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFive: ImageVector? = null
