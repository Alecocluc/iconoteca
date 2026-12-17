package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretDoubleUp: ImageVector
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
                moveTo(212.24f, 203.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(128f, 136.49f)
                lineTo(52.24f, 212.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(80f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
                moveToRelative(-160f, -71.52f)
                lineTo(128f, 56.49f)
                lineToRelative(75.76f, 75.75f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.48f)
                lineToRelative(-80f, -80f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-80f, 80f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 8.48f)
                close()
            }
        }.build()
        return _CaretDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleUp: ImageVector? = null
