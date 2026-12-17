package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CompassDrafting: ImageVector
    get() {
        if (_CompassDrafting != null) {
            return _CompassDrafting!!
        }
        _CompassDrafting = ImageVector.Builder(
            name = "CompassDrafting",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(99.3f, 256.1f)
                lineToRelative(69.4f, -119.9f)
                curveToRelative(-5.6f, -12.2f, -8.8f, -25.8f, -8.8f, -40.2f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                curveToRelative(0f, 14.3f, -3.1f, 27.9f, -8.8f, 40.2f)
                lineToRelative(44.4f, 76.7f)
                curveToRelative(-23.1f, 26f, -53.7f, 45.1f, -88.4f, 53.8f)
                lineTo(256f, 191.9f)
                lineTo(187.9f, 309.5f)
                curveToRelative(21.5f, 6.8f, 44.3f, 10.5f, 68.1f, 10.5f)
                curveToRelative(70.7f, 0f, 133.8f, -32.7f, 174.9f, -84f)
                curveToRelative(11.1f, -13.8f, 31.2f, -16f, 45f, -5f)
                reflectiveCurveToRelative(16f, 31.2f, 5f, 45f)
                curveToRelative(-52.7f, 65.8f, -133.9f, 108f, -224.8f, 108f)
                curveToRelative(-35.4f, 0f, -69.4f, -6.4f, -100.7f, -18.1f)
                lineTo(98.7f, 463.7f)
                curveTo(94f, 471.8f, 87f, 478.4f, 78.6f, 482.6f)
                lineTo(23.2f, 510.3f)
                curveToRelative(-5f, 2.5f, -10.9f, 2.2f, -15.6f, -0.7f)
                reflectiveCurveTo(0f, 501.5f, 0f, 496f)
                lineToRelative(0f, -55.4f)
                curveToRelative(0f, -8.4f, 2.2f, -16.7f, 6.5f, -24.1f)
                lineToRelative(60f, -103.7f)
                curveToRelative(-12.8f, -11.2f, -24.6f, -23.5f, -35.3f, -36.8f)
                curveToRelative(-11.1f, -13.8f, -8.8f, -33.9f, 5f, -45f)
                reflectiveCurveToRelative(33.9f, -8.8f, 45f, 5f)
                curveToRelative(5.7f, 7.1f, 11.8f, 13.8f, 18.2f, 20.1f)
                close()
                moveTo(381.1f, 407.9f)
                curveToRelative(32.5f, -13f, 62.4f, -31f, 88.9f, -52.9f)
                lineToRelative(35.6f, 61.5f)
                curveToRelative(4.2f, 7.3f, 6.5f, 15.6f, 6.5f, 24.1f)
                lineToRelative(0f, 55.4f)
                curveToRelative(0f, 5.5f, -2.9f, 10.7f, -7.6f, 13.6f)
                reflectiveCurveToRelative(-10.6f, 3.2f, -15.6f, 0.7f)
                lineToRelative(-55.4f, -27.7f)
                curveToRelative(-8.4f, -4.2f, -15.4f, -10.8f, -20.1f, -18.9f)
                lineToRelative(-32.3f, -55.8f)
                close()
                moveTo(256f, 128f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _CompassDrafting!!
    }

@Suppress("ObjectPropertyName")
private var _CompassDrafting: ImageVector? = null
