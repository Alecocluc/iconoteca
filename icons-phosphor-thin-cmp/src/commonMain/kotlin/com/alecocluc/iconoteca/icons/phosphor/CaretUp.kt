package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretUp: ImageVector
    get() {
        if (_CaretUp != null) {
            return _CaretUp!!
        }
        _CaretUp = ImageVector.Builder(
            name = "CaretUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 162.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(128f, 85.66f)
                lineTo(50.83f, 162.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(80f, -80f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(80f, 80f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 162.83f)
                close()
            }
        }.build()
        return _CaretUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp: ImageVector? = null
