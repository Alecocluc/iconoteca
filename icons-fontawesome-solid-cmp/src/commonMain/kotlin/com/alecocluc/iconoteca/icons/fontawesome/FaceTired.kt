package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaceTired: ImageVector
    get() {
        if (_FaceTired != null) {
            return _FaceTired!!
        }
        _FaceTired = ImageVector.Builder(
            name = "FaceTired",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveTo(164.7f, 328.7f)
                curveToRelative(22f, -22f, 53.9f, -40.7f, 91.3f, -40.7f)
                reflectiveCurveToRelative(69.3f, 18.7f, 91.3f, 40.7f)
                curveToRelative(11.1f, 11.1f, 20.1f, 23.4f, 26.4f, 35.4f)
                curveToRelative(6.2f, 11.7f, 10.3f, 24.4f, 10.3f, 35.9f)
                curveToRelative(0f, 5.2f, -2.6f, 10.2f, -6.9f, 13.2f)
                reflectiveCurveToRelative(-9.8f, 3.7f, -14.7f, 1.8f)
                lineToRelative(-20.5f, -7.7f)
                curveToRelative(-26.9f, -10.1f, -55.5f, -15.3f, -84.3f, -15.3f)
                lineToRelative(-3.2f, 0f)
                curveToRelative(-28.8f, 0f, -57.3f, 5.2f, -84.3f, 15.3f)
                lineTo(149.6f, 415f)
                curveToRelative(-4.9f, 1.8f, -10.4f, 1.2f, -14.7f, -1.8f)
                reflectiveCurveTo(128f, 405.2f, 128f, 400f)
                curveToRelative(0f, -11.6f, 4.2f, -24.2f, 10.3f, -35.9f)
                curveToRelative(6.3f, -12f, 15.3f, -24.3f, 26.4f, -35.4f)
                close()
                moveTo(122.6f, 159.2f)
                curveToRelative(4.5f, -6.8f, 13.3f, -9.2f, 20.6f, -5.5f)
                lineToRelative(79.6f, 40f)
                curveToRelative(5.4f, 2.7f, 8.8f, 8.2f, 8.8f, 14.3f)
                reflectiveCurveToRelative(-3.4f, 11.6f, -8.8f, 14.3f)
                lineToRelative(-79.6f, 40f)
                curveToRelative(-7.3f, 3.6f, -16.1f, 1.3f, -20.6f, -5.5f)
                reflectiveCurveToRelative(-3.1f, -15.9f, 3.1f, -21.1f)
                lineTo(159f, 208f)
                lineTo(125.8f, 180.3f)
                curveToRelative(-6.2f, -5.2f, -7.6f, -14.3f, -3.1f, -21.1f)
                close()
                moveToRelative(263.6f, 21.1f)
                lineTo(353f, 208f)
                lineTo(386.2f, 235.7f)
                curveToRelative(6.2f, 5.2f, 7.6f, 14.3f, 3.1f, 21.1f)
                reflectiveCurveToRelative(-13.3f, 9.2f, -20.6f, 5.5f)
                lineToRelative(-79.6f, -40f)
                curveToRelative(-5.4f, -2.7f, -8.8f, -8.2f, -8.8f, -14.3f)
                reflectiveCurveToRelative(3.4f, -11.6f, 8.8f, -14.3f)
                lineToRelative(79.6f, -40f)
                curveToRelative(7.3f, -3.6f, 16.1f, -1.3f, 20.6f, 5.5f)
                reflectiveCurveToRelative(3.1f, 15.9f, -3.1f, 21.1f)
                close()
            }
        }.build()
        return _FaceTired!!
    }

@Suppress("ObjectPropertyName")
private var _FaceTired: ImageVector? = null
