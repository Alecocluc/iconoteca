package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretCircleDoubleLeft: ImageVector
    get() {
        if (_CaretCircleDoubleLeft != null) {
            return _CaretCircleDoubleLeft!!
        }
        _CaretCircleDoubleLeft = ImageVector.Builder(
            name = "CaretCircleDoubleLeft",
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
                moveTo(170.83f, 98.83f)
                lineTo(141.66f, 128f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveToRelative(-56f, 0f)
                lineTo(85.66f, 128f)
                lineToRelative(29.17f, 29.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _CaretCircleDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleLeft: ImageVector? = null
