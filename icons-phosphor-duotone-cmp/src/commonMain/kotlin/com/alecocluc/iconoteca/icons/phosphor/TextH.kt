package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TextH: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 56f)
                verticalLineTo(200f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 56f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(136f)
                horizontalLineTo(64f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(64f)
                horizontalLineTo(192f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _TextH!!
    }

@Suppress("ObjectPropertyName")
private var _TextH: ImageVector? = null
