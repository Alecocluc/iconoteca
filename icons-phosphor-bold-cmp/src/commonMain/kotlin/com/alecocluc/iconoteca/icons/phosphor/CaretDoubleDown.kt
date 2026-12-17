package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretDoubleDown: ImageVector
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
                moveTo(216.49f, 119.51f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-80f, -80f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(128f, 191f)
                lineToRelative(71.51f, -71.52f)
                arcTo(12f, 12f, 0f, false, true, 216.49f, 119.51f)
                close()
                moveToRelative(-97f, 17f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(128f, 111f)
                lineTo(56.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                close()
            }
        }.build()
        return _CaretDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleDown: ImageVector? = null
