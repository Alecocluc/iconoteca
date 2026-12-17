package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckField: ImageVector
    get() {
        if (_TruckField != null) {
            return _TruckField!!
        }
        _TruckField = ImageVector.Builder(
            name = "TruckField",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(224f, 0f)
                curveToRelative(23.7f, 0f, 44.4f, 12.9f, 55.4f, 32f)
                lineToRelative(40.4f, 0f)
                curveToRelative(32.4f, 0f, 61.6f, 19.6f, 74f, 49.5f)
                lineToRelative(43.8f, 106.3f)
                lineToRelative(1.7f, 4.2f)
                lineToRelative(24.7f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-0.4f, 0f)
                curveToRelative(0.2f, 2.6f, 0.4f, 5.3f, 0.4f, 8f)
                curveToRelative(0f, 48.6f, -39.4f, 88f, -88f, 88f)
                reflectiveCurveToRelative(-88f, -39.4f, -88f, -88f)
                curveToRelative(0f, -2.7f, 0.1f, -5.4f, 0.4f, -8f)
                lineToRelative(-144.7f, 0f)
                curveToRelative(0.2f, 2.6f, 0.4f, 5.3f, 0.4f, 8f)
                curveToRelative(0f, 48.6f, -39.4f, 88f, -88f, 88f)
                reflectiveCurveToRelative(-88f, -39.4f, -88f, -88f)
                curveToRelative(0f, -3.6f, 0.2f, -7.1f, 0.6f, -10.5f)
                curveToRelative(-19f, -6.4f, -32.6f, -24.4f, -32.6f, -45.5f)
                lineToRelative(0f, -48f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -96f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(0f, -32f)
                close()
                moveToRelative(352f, 32f)
                lineToRelative(0f, 96f)
                lineToRelative(82.1f, 0f)
                lineToRelative(-35.4f, -86.1f)
                curveToRelative(-2.5f, -6f, -8.3f, -9.9f, -14.8f, -9.9f)
                lineTo(384f, 128f)
                close()
                moveTo(192f, 392f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                close()
                moveToRelative(280f, 40f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _TruckField!!
    }

@Suppress("ObjectPropertyName")
private var _TruckField: ImageVector? = null
