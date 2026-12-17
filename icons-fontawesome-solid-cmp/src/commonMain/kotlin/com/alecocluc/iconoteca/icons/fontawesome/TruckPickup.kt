package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckPickup: ImageVector
    get() {
        if (_TruckPickup != null) {
            return _TruckPickup!!
        }
        _TruckPickup = ImageVector.Builder(
            name = "TruckPickup",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(363.8f, 96f)
                lineToRelative(57.6f, 96f)
                lineToRelative(-133.4f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(75.8f, 0f)
                close()
                moveTo(496f, 192f)
                lineTo(418.6f, 63.1f)
                curveTo(407.1f, 43.8f, 386.2f, 32f, 363.8f, 32f)
                lineTo(256f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 128f)
                lineToRelative(-144f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                lineToRelative(0f, 80f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(32.4f, 0f)
                curveToRelative(-0.2f, 2.6f, -0.4f, 5.3f, -0.4f, 8f)
                curveToRelative(0f, 48.6f, 39.4f, 88f, 88f, 88f)
                reflectiveCurveToRelative(88f, -39.4f, 88f, -88f)
                curveToRelative(0f, -2.7f, -0.1f, -5.4f, -0.4f, -8f)
                lineToRelative(160.7f, 0f)
                curveToRelative(-0.2f, 2.6f, -0.4f, 5.3f, -0.4f, 8f)
                curveToRelative(0f, 48.6f, 39.4f, 88f, 88f, 88f)
                reflectiveCurveToRelative(88f, -39.4f, 88f, -88f)
                curveToRelative(0f, -2.7f, -0.1f, -5.4f, -0.4f, -8f)
                lineToRelative(32.4f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -80f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(112f, 392f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
                moveToRelative(376f, -40f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
            }
        }.build()
        return _TruckPickup!!
    }

@Suppress("ObjectPropertyName")
private var _TruckPickup: ImageVector? = null
