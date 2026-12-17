package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneCircleExclamation: ImageVector
    get() {
        if (_PlaneCircleExclamation != null) {
            return _PlaneCircleExclamation!!
        }
        _PlaneCircleExclamation = ImageVector.Builder(
            name = "PlaneCircleExclamation",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 24f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                reflectiveCurveToRelative(56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 127.3f)
                lineToRelative(78f, 71.5f)
                curveToRelative(-69.3f, 29f, -118f, 97.4f, -118f, 177.2f)
                curveToRelative(0f, 49.3f, 18.6f, 94.3f, 49.1f, 128.3f)
                lineTo(288f, 512f)
                lineTo(179.9f, 539f)
                curveToRelative(-10.1f, 2.5f, -19.9f, -5.1f, -19.9f, -15.5f)
                lineToRelative(0f, -19.8f)
                curveToRelative(0f, -4.9f, 2.2f, -9.5f, 6f, -12.5f)
                lineToRelative(66f, -52.8f)
                lineToRelative(0f, -99.7f)
                lineToRelative(-162.9f, 54.3f)
                curveTo(58.7f, 396.4f, 48f, 388.7f, 48f, 377.8f)
                lineToRelative(0f, -43.7f)
                curveToRelative(0f, -9f, 3.8f, -17.5f, 10.4f, -23.6f)
                lineTo(232f, 151.3f)
                lineTo(232f, 24f)
                close()
                moveTo(496f, 256f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, 288f)
                arcToRelative(144f, 144f, 0f, true, true, 0f, -288f)
                close()
                moveToRelative(0f, 228f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                close()
                moveToRelative(0f, -180f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                reflectiveCurveToRelative(16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
            }
        }.build()
        return _PlaneCircleExclamation!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneCircleExclamation: ImageVector? = null
