package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsHorizontal: ImageVector
    get() {
        if (_ArrowsHorizontal != null) {
            return _ArrowsHorizontal!!
        }
        _ArrowsHorizontal = ImageVector.Builder(
            name = "ArrowsHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 130.83f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(222.34f, 132f)
                horizontalLineTo(33.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(33.66f, 124f)
                horizontalLineTo(222.34f)
                lineTo(197.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineToRelative(32f, 32f)
                arcTo(4f, 4f, 0f, false, true, 234.83f, 130.83f)
                close()
            }
        }.build()
        return _ArrowsHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsHorizontal: ImageVector? = null
