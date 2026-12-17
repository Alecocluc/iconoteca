package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretCircleDoubleUp: ImageVector
    get() {
        if (_CaretCircleDoubleUp != null) {
            return _CaretCircleDoubleUp!!
        }
        _CaretCircleDoubleUp = ImageVector.Builder(
            name = "CaretCircleDoubleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveToRelative(-5.66f, 135.76f)
                arcTo(92f, 92f, 0f, true, true, 220f, 128f)
                arcTo(91.37f, 91.37f, 0f, false, true, 193.05f, 193.05f)
                close()
                moveToRelative(-30.22f, -27.88f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 141.66f)
                lineTo(98.83f, 170.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 85.66f)
                lineTo(98.83f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
            }
        }.build()
        return _CaretCircleDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleUp: ImageVector? = null
