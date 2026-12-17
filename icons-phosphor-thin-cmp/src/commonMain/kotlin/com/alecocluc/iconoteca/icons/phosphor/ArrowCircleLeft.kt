package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowCircleLeft: ImageVector
    get() {
        if (_ArrowCircleLeft != null) {
            return _ArrowCircleLeft!!
        }
        _ArrowCircleLeft = ImageVector.Builder(
            name = "ArrowCircleLeft",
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
                moveToRelative(44f, -92f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(97.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(97.66f, 124f)
                horizontalLineTo(168f)
                arcTo(4f, 4f, 0f, false, true, 172f, 128f)
                close()
            }
        }.build()
        return _ArrowCircleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleLeft: ImageVector? = null
