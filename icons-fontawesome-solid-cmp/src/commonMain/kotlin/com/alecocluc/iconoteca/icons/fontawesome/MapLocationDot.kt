package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MapLocationDot: ImageVector
    get() {
        if (_MapLocationDot != null) {
            return _MapLocationDot!!
        }
        _MapLocationDot = ImageVector.Builder(
            name = "MapLocationDot",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(576f, 48f)
                curveToRelative(0f, -11.1f, -5.7f, -21.4f, -15.2f, -27.2f)
                reflectiveCurveToRelative(-21.2f, -6.4f, -31.1f, -1.4f)
                lineTo(413.5f, 77.5f)
                lineTo(234.1f, 17.6f)
                curveToRelative(-8.1f, -2.7f, -16.8f, -2.1f, -24.4f, 1.7f)
                lineToRelative(-128f, 64f)
                curveTo(70.8f, 88.8f, 64f, 99.9f, 64f, 112f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 11.1f, 5.7f, 21.4f, 15.2f, 27.2f)
                reflectiveCurveToRelative(21.2f, 6.4f, 31.1f, 1.4f)
                lineToRelative(116.1f, -58.1f)
                lineToRelative(173.3f, 57.8f)
                curveToRelative(-4.3f, -6.4f, -8.5f, -13.1f, -12.6f, -19.9f)
                curveToRelative(-11f, -18.3f, -21.9f, -39.3f, -30f, -61.8f)
                lineToRelative(-101.2f, -33.7f)
                lineToRelative(0f, -284.5f)
                lineToRelative(128f, 42.7f)
                lineToRelative(0f, 99.3f)
                curveToRelative(31f, -35.8f, 77f, -58.4f, 128f, -58.4f)
                curveToRelative(22.6f, 0f, 44.2f, 4.4f, 64f, 12.5f)
                lineTo(576f, 48f)
                close()
                moveTo(512f, 224f)
                curveToRelative(-66.3f, 0f, -120f, 52.8f, -120f, 117.9f)
                curveToRelative(0f, 68.9f, 64.1f, 150.4f, 98.6f, 189.3f)
                curveToRelative(11.6f, 13f, 31.3f, 13f, 42.9f, 0f)
                curveToRelative(34.5f, -38.9f, 98.6f, -120.4f, 98.6f, -189.3f)
                curveToRelative(0f, -65.1f, -53.7f, -117.9f, -120f, -117.9f)
                close()
                moveTo(472f, 344f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
            }
        }.build()
        return _MapLocationDot!!
    }

@Suppress("ObjectPropertyName")
private var _MapLocationDot: ImageVector? = null
