package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CaretUp: ImageVector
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
                moveTo(212.24f, 164.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineTo(128f, 88.49f)
                lineTo(52.24f, 164.24f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(80f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                lineToRelative(80f, 80f)
                arcTo(6f, 6f, 0f, false, true, 212.24f, 164.24f)
                close()
            }
        }.build()
        return _CaretUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp: ImageVector? = null
