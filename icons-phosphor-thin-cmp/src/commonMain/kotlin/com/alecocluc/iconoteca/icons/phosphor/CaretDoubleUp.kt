package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretDoubleUp: ImageVector
    get() {
        if (_CaretDoubleUp != null) {
            return _CaretDoubleUp!!
        }
        _CaretDoubleUp = ImageVector.Builder(
            name = "CaretDoubleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(128f, 133.66f)
                lineTo(50.83f, 210.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(80f, -80f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveToRelative(-160f, -74.34f)
                lineTo(128f, 53.66f)
                lineToRelative(77.17f, 77.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineToRelative(-80f, -80f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-80f, 80f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _CaretDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleUp: ImageVector? = null
