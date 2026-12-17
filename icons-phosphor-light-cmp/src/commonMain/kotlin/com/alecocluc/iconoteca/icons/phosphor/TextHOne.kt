package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextHOne: ImageVector
    get() {
        if (_TextHOne != null) {
            return _TextHOne!!
        }
        _TextHOne = ImageVector.Builder(
            name = "TextHOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(123.21f)
                lineTo(203.33f, 133f)
                arcToRelative(6f, 6f, 0f, false, true, -6.66f, -10f)
                lineToRelative(24f, -16f)
                arcToRelative(6f, 6f, 0f, false, true, 9.33f, 5f)
                close()
                moveTo(144f, 50f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(54f)
                horizontalLineTo(46f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(122f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(54f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(56f)
                arcTo(6f, 6f, 0f, false, false, 144f, 50f)
                close()
            }
        }.build()
        return _TextHOne!!
    }

@Suppress("ObjectPropertyName")
private var _TextHOne: ImageVector? = null
