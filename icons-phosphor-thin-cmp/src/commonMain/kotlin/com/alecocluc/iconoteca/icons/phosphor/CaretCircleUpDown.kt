package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretCircleUpDown: ImageVector
    get() {
        if (_CaretCircleUpDown != null) {
            return _CaretCircleUpDown!!
        }
        _CaretCircleUpDown = ImageVector.Builder(
            name = "CaretCircleUpDown",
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
                moveToRelative(34.83f, -118.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 77.66f)
                lineTo(98.83f, 106.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(128f, 178.34f)
                lineToRelative(29.17f, -29.17f)
                arcTo(4f, 4f, 0f, false, true, 162.83f, 149.17f)
                close()
            }
        }.build()
        return _CaretCircleUpDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleUpDown: ImageVector? = null
