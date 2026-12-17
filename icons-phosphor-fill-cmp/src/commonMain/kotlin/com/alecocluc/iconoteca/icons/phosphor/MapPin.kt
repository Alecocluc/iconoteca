package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.MapPin: ImageVector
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
                moveTo(128f, 16f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                curveToRelative(0f, 75.3f, 80f, 132.17f, 83.41f, 134.55f)
                arcToRelative(8f, 8f, 0f, false, false, 9.18f, 0f)
                curveTo(136f, 236.17f, 216f, 179.3f, 216f, 104f)
                arcTo(88.1f, 88.1f, 0f, false, false, 128f, 16f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 72f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
