package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowUp: ImageVector
    get() {
        if (_ArrowUp != null) {
            return _ArrowUp!!
        }
        _ArrowUp = ImageVector.Builder(
            name = "ArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.83f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(132f, 49.66f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(49.66f)
                lineTo(58.83f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(72f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(72f, 72f)
                arcTo(4f, 4f, 0f, false, true, 202.83f, 114.83f)
                close()
            }
        }.build()
        return _ArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp: ImageVector? = null
