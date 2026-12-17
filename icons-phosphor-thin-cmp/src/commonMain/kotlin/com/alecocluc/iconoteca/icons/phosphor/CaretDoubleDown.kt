package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CaretDoubleDown: ImageVector
    get() {
        if (_CaretDoubleDown != null) {
            return _CaretDoubleDown!!
        }
        _CaretDoubleDown = ImageVector.Builder(
            name = "CaretDoubleDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 125.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-80f, 80f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-80f, -80f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, -5.66f)
                lineTo(128f, 202.34f)
                lineToRelative(77.17f, -77.17f)
                arcTo(4f, 4f, 0f, false, true, 210.83f, 125.17f)
                close()
                moveToRelative(-85.66f, 5.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(80f, -80f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(128f, 122.34f)
                lineTo(50.83f, 45.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
            }
        }.build()
        return _CaretDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleDown: ImageVector? = null
