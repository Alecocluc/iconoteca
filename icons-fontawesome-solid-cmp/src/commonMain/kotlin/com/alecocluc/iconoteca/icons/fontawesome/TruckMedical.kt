package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckMedical: ImageVector
    get() {
        if (_TruckMedical != null) {
            return _TruckMedical!!
        }
        _TruckMedical = ImageVector.Builder(
            name = "TruckMedical",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(3.3f, 0f)
                curveToRelative(10.4f, 36.9f, 44.4f, 64f, 84.7f, 64f)
                reflectiveCurveToRelative(74.2f, -27.1f, 84.7f, -64f)
                lineToRelative(102.6f, 0f)
                curveToRelative(10.4f, 36.9f, 44.4f, 64f, 84.7f, 64f)
                reflectiveCurveToRelative(74.2f, -27.1f, 84.7f, -64f)
                lineToRelative(3.3f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -146.7f)
                curveToRelative(0f, -17f, -6.7f, -33.3f, -18.7f, -45.3f)
                lineTo(512f, 146.7f)
                curveToRelative(-12f, -12f, -28.3f, -18.7f, -45.3f, -18.7f)
                lineToRelative(-50.7f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
                moveTo(512f, 237.3f)
                lineToRelative(0f, 50.7f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(50.7f, 0f)
                lineToRelative(45.3f, 45.3f)
                close()
                moveTo(152f, 384f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, 80f)
                arcToRelative(40f, 40f, 0f, true, true, 0f, -80f)
                close()
                moveToRelative(232f, 40f)
                arcToRelative(40f, 40f, 0f, true, true, 80f, 0f)
                arcToRelative(40f, 40f, 0f, true, true, -80f, 0f)
                close()
                moveTo(176f, 136f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 40f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _TruckMedical!!
    }

@Suppress("ObjectPropertyName")
private var _TruckMedical: ImageVector? = null
