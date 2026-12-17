package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MapPin: ImageVector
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
                moveTo(128f, 68f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 128f, 68f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 132f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(84.09f, 84.09f, 0f, false, false, -84f, 84f)
                curveToRelative(0f, 30.42f, 14.17f, 62.79f, 41f, 93.62f)
                arcToRelative(250f, 250f, 0f, false, false, 40.73f, 37.66f)
                arcToRelative(4f, 4f, 0f, false, false, 4.58f, 0f)
                arcTo(250f, 250f, 0f, false, false, 171f, 197.62f)
                curveToRelative(26.81f, -30.83f, 41f, -63.2f, 41f, -93.62f)
                arcTo(84.09f, 84.09f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(37.1f, 172.23f)
                arcTo(254.62f, 254.62f, 0f, false, true, 128f, 227f)
                arcToRelative(254.62f, 254.62f, 0f, false, true, -37.1f, -34.81f)
                curveTo(73.15f, 171.8f, 52f, 139.9f, 52f, 104f)
                arcToRelative(76f, 76f, 0f, false, true, 152f, 0f)
                curveTo(204f, 139.9f, 182.85f, 171.8f, 165.1f, 192.23f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
