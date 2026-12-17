package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretCircleDoubleRight: ImageVector
    get() {
        if (_CaretCircleDoubleRight != null) {
            return _CaretCircleDoubleRight!!
        }
        _CaretCircleDoubleRight = ImageVector.Builder(
            name = "CaretCircleDoubleRight",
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
                moveToRelative(-70.22f, -67.88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(114.34f, 128f)
                lineTo(85.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(170.34f, 128f)
                lineTo(141.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _CaretCircleDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleRight: ImageVector? = null
