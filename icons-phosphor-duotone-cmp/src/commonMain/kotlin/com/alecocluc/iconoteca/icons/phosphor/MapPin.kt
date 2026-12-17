package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MapPin: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 24f)
                arcToRelative(80f, 80f, 0f, false, false, -80f, 80f)
                curveToRelative(0f, 72f, 80f, 128f, 80f, 128f)
                reflectiveCurveToRelative(80f, -56f, 80f, -128f)
                arcTo(80f, 80f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 128f, 136f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 64f)
                arcToRelative(40f, 40f, 0f, true, false, 40f, 40f)
                arcTo(40f, 40f, 0f, false, false, 128f, 64f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 128f, 128f)
                close()
                moveToRelative(0f, -112f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, -88f, 88f)
                curveToRelative(0f, 31.4f, 14.51f, 64.68f, 42f, 96.25f)
                arcToRelative(254.19f, 254.19f, 0f, false, false, 41.45f, 38.3f)
                arcToRelative(8f, 8f, 0f, false, false, 9.18f, 0f)
                arcTo(254.19f, 254.19f, 0f, false, false, 174f, 200.25f)
                curveToRelative(27.45f, -31.57f, 42f, -64.85f, 42f, -96.25f)
                arcTo(88.1f, 88.1f, 0f, false, false, 128f, 16f)
                close()
                moveToRelative(0f, 206f)
                curveToRelative(-16.53f, -13f, -72f, -60.75f, -72f, -118f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                curveTo(200f, 161.23f, 144.53f, 209f, 128f, 222f)
                close()
            }
        }.build()
        return _MapPin!!
    }

@Suppress("ObjectPropertyName")
private var _MapPin: ImageVector? = null
