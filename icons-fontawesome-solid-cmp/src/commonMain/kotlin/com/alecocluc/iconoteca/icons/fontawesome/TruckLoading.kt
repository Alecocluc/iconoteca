package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TruckLoading: ImageVector
    get() {
        if (_TruckLoading != null) {
            return _TruckLoading!!
        }
        _TruckLoading = ImageVector.Builder(
            name = "TruckLoading",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 32f)
                curveToRelative(-44.2f, 0f, -80f, 35.8f, -80f, 80f)
                lineToRelative(0f, 248.2f)
                lineToRelative(-297.2f, 89.2f)
                curveTo(5.9f, 454.4f, -3.7f, 472.3f, 1.4f, 489.2f)
                reflectiveCurveToRelative(22.9f, 26.5f, 39.8f, 21.5f)
                lineToRelative(315.5f, -94.6f)
                lineToRelative(43.7f, 0f)
                curveToRelative(-0.2f, 2.6f, -0.4f, 5.3f, -0.4f, 8f)
                curveToRelative(0f, 48.6f, 39.4f, 88f, 88f, 88f)
                reflectiveCurveToRelative(88f, -39.4f, 88f, -88f)
                lineToRelative(0f, -392f)
                lineToRelative(-176f, 0f)
                close()
                moveTo(528f, 424f)
                curveToRelative(0f, 22.1f, -17.9f, 40f, -40f, 40f)
                reflectiveCurveToRelative(-40f, -17.9f, -40f, -40f)
                reflectiveCurveToRelative(17.9f, -40f, 40f, -40f)
                curveToRelative(22.1f, 0f, 39.9f, 17.9f, 40f, 39.9f)
                lineToRelative(0f, 0.1f)
                close()
                moveTo(51.9f, 149.5f)
                curveTo(18.1f, 159.8f, -0.9f, 195.6f, 9.4f, 229.4f)
                lineToRelative(28.1f, 91.8f)
                curveTo(47.8f, 355f, 83.6f, 374f, 117.4f, 363.7f)
                lineToRelative(91.8f, -28.1f)
                curveToRelative(33.8f, -10.3f, 52.8f, -46.1f, 42.5f, -79.9f)
                lineToRelative(-28.1f, -91.8f)
                curveToRelative(-10.3f, -33.8f, -46.1f, -52.8f, -79.9f, -42.5f)
                lineTo(51.9f, 149.5f)
                close()
            }
        }.build()
        return _TruckLoading!!
    }

@Suppress("ObjectPropertyName")
private var _TruckLoading: ImageVector? = null
