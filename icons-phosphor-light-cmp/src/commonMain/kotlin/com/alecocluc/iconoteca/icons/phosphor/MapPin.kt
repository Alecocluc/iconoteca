package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MapPin: ImageVector
    get() {
        if (_MapPin != null) {
            return _MapPin!!
        }
        _MapPin = ImageVector.Builder(
            name = "MapPin",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 66f)
                arcToRelative(38f, 38f, 0f, true, false, 38f, 38f)
                arcTo(38f, 38f, 0f, false, false, 128f, 66f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, -26f)
                arcTo(26f, 26f, 0f, false, true, 128f, 130f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, -86f, 86f)
                curveToRelative(0f, 30.91f, 14.34f, 63.74f, 41.47f, 94.94f)
                arcToRelative(252.32f, 252.32f, 0f, false, false, 41.09f, 38f)
                arcToRelative(6f, 6f, 0f, false, false, 6.88f, 0f)
                arcToRelative(252.32f, 252.32f, 0f, false, false, 41.09f, -38f)
                curveToRelative(27.13f, -31.2f, 41.47f, -64f, 41.47f, -94.94f)
                arcTo(86.1f, 86.1f, 0f, false, false, 128f, 18f)
                close()
                moveToRelative(0f, 206.51f)
                curveTo(113f, 212.93f, 54f, 163.62f, 54f, 104f)
                arcToRelative(74f, 74f, 0f, false, true, 148f, 0f)
                curveTo(202f, 163.62f, 143f, 212.93f, 128f, 224.51f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
