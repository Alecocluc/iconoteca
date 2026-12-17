package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowCircleUp: ImageVector
    get() {
        if (_ArrowCircleUp != null) {
            return _ArrowCircleUp!!
        }
        _ArrowCircleUp = ImageVector.Builder(
            name = "ArrowCircleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(92f, 92f, 0f, true, true, 92f, -92f)
                arcTo(92.1f, 92.1f, 0f, false, true, 128f, 220f)
                close()
                moveToRelative(34.83f, -102.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(132f, 97.66f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(97.66f)
                lineTo(98.83f, 122.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
            }
        }.build()
        return _ArrowCircleUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleUp: ImageVector? = null
