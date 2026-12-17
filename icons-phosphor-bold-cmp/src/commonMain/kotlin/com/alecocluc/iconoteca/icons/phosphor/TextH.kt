package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextH: ImageVector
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
                moveTo(212f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(140f)
                horizontalLineTo(68f)
                verticalLineToRelative(60f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(60f)
                horizontalLineTo(188f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _TextH!!
    }

@Suppress("ObjectPropertyName")
private var _TextH: ImageVector? = null
