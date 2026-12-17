package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretDoubleDown: ImageVector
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
                moveTo(212.24f, 123.76f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-80f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-80f, -80f)
                arcToRelative(6f, 6f, 0f, true, true, 8.48f, -8.48f)
                lineTo(128f, 199.51f)
                lineToRelative(75.76f, -75.75f)
                arcTo(6f, 6f, 0f, false, true, 212.24f, 123.76f)
                close()
                moveToRelative(-88.48f, 8.48f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(80f, -80f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                lineTo(128f, 119.51f)
                lineTo(52.24f, 43.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                close()
            }
        }.build()
        return _CaretDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleDown: ImageVector? = null
