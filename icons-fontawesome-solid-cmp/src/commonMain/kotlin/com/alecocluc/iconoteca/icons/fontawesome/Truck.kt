package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Truck: ImageVector
    get() {
        if (_Truck != null) {
            return _Truck!!
        }
        _Truck = ImageVector.Builder(
            name = "Truck",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(288f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 32f)
                lineToRelative(50.7f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(557.3f, 192f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(576f, 384f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-3.3f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                lineToRelative(-102.6f, 0f)
                curveToRelative(-10.4f, 36.9f, -44.4f, 64f, -84.7f, 64f)
                reflectiveCurveToRelative(-74.2f, -27.1f, -84.7f, -64f)
                lineTo(64f, 448f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                close()
                moveTo(512f, 288f)
                lineToRelative(0f, -50.7f)
                lineToRelative(-45.3f, -45.3f)
                lineToRelative(-50.7f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(96f, 0f)
                close()
                moveTo(192f, 424f)
                arcToRelative(40f, 40f, 0f, true, false, -80f, 0f)
                arcToRelative(40f, 40f, 0f, true, false, 80f, 0f)
                close()
                moveToRelative(232f, 40f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, -80f)
                arcToRelative(40f, 40f, 0f, true, false, 0f, 80f)
                close()
            }
        }.build()
        return _Truck!!
    }

@Suppress("ObjectPropertyName")
private var _Truck: ImageVector? = null
