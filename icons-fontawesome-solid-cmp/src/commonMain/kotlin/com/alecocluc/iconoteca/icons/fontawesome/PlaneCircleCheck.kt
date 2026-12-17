package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PlaneCircleCheck: ImageVector
    get() {
        if (_PlaneCircleCheck != null) {
            return _PlaneCircleCheck!!
        }
        _PlaneCircleCheck = ImageVector.Builder(
            name = "PlaneCircleCheck",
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
                moveTo(352f, 400f)
                arcToRelative(144f, 144f, 0f, true, true, 288f, 0f)
                arcToRelative(144f, 144f, 0f, true, true, -288f, 0f)
                close()
                moveToRelative(201.4f, -60.9f)
                curveToRelative(-7.1f, -5.2f, -17.2f, -3.6f, -22.4f, 3.5f)
                lineToRelative(-53f, 72.9f)
                lineToRelative(-26.8f, -26.8f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                reflectiveCurveToRelative(-6.2f, 16.4f, 0f, 22.6f)
                lineToRelative(40f, 40f)
                curveToRelative(3.3f, 3.3f, 7.9f, 5f, 12.6f, 4.6f)
                reflectiveCurveToRelative(8.9f, -2.8f, 11.7f, -6.5f)
                lineToRelative(64f, -88f)
                curveToRelative(5.2f, -7.1f, 3.6f, -17.2f, -3.5f, -22.3f)
                close()
            }
        }.build()
        return _PlaneCircleCheck!!
    }

@Suppress("ObjectPropertyName")
private var _PlaneCircleCheck: ImageVector? = null
