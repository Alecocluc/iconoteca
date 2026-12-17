package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.FaceTired: ImageVector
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
                moveTo(464f, 256f)
                arcToRelative(208f, 208f, 0f, true, false, -416f, 0f)
                arcToRelative(208f, 208f, 0f, true, false, 416f, 0f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
                moveToRelative(176.5f, 64.3f)
                curveTo(196.1f, 302.1f, 223.8f, 288f, 256f, 288f)
                reflectiveCurveToRelative(59.9f, 14.1f, 79.5f, 32.3f)
                curveToRelative(19f, 17.8f, 32.5f, 41.7f, 32.5f, 63.7f)
                curveToRelative(0f, 5.4f, -2.7f, 10.4f, -7.2f, 13.4f)
                reflectiveCurveToRelative(-10.2f, 3.4f, -15.2f, 1.3f)
                lineToRelative(-17.2f, -7.5f)
                curveToRelative(-22.8f, -10f, -47.5f, -15.1f, -72.4f, -15.1f)
                reflectiveCurveToRelative(-49.6f, 5.2f, -72.4f, 15.1f)
                lineToRelative(-17.2f, 7.5f)
                curveToRelative(-4.9f, 2.2f, -10.7f, 1.7f, -15.2f, -1.3f)
                reflectiveCurveToRelative(-7.2f, -8f, -7.2f, -13.4f)
                curveToRelative(0f, -22f, 13.5f, -45.9f, 32.5f, -63.7f)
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
