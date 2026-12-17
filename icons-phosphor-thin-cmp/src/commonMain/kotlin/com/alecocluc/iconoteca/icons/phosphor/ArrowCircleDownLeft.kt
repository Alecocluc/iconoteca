package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowCircleDownLeft: ImageVector
    get() {
        if (_ArrowCircleDownLeft != null) {
            return _ArrowCircleDownLeft!!
        }
        _ArrowCircleDownLeft = ImageVector.Builder(
            name = "ArrowCircleDownLeft",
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
                moveTo(162.83f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineTo(105.66f, 156f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(38.34f)
                lineToRelative(57.17f, -57.17f)
                arcTo(4f, 4f, 0f, false, true, 162.83f, 93.17f)
                close()
            }
        }.build()
        return _ArrowCircleDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCircleDownLeft: ImageVector? = null
