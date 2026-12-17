package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TextH: ImageVector
    get() {
        if (_TextH != null) {
            return _TextH!!
        }
        _TextH = ImageVector.Builder(
            name = "TextH",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 56f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(134f)
                horizontalLineTo(62f)
                verticalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(66f)
                horizontalLineTo(194f)
                verticalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _TextH!!
    }

@Suppress("ObjectPropertyName")
private var _TextH: ImageVector? = null
