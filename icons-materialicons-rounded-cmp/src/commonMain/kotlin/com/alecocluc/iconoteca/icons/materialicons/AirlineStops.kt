package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AirlineStops: ImageVector
    get() {
        if (_AirlineStops != null) {
            return _AirlineStops!!
        }
        _AirlineStops = ImageVector.Builder(
            name = "AirlineStops",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 18f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(1f)
                curveToRelative(-0.47f, -4.21f, -3.89f, -7.55f, -8.12f, -7.96f)
                arcTo(0.98f, 0.98f, 0f, false, true, 2f, 8.05f)
                curveToRelative(0f, -0.59f, 0.52f, -1.06f, 1.11f, -1f)
                curveToRelative(3.92f, 0.39f, 7.26f, 2.82f, 8.89f, 6.25f)
                curveToRelative(1.13f, -2.43f, 2.99f, -4.25f, 4.78f, -5.52f)
                lineToRelative(-1.92f, -1.92f)
                curveToRelative(-0.32f, -0.32f, -0.1f, -0.86f, 0.35f, -0.86f)
                horizontalLineToRelative(5.29f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(5.29f)
                curveToRelative(0f, 0.45f, -0.54f, 0.67f, -0.85f, 0.35f)
                lineTo(18.21f, 9.2f)
                curveToRelative(-2.28f, 1.58f, -4.76f, 4.1f, -5.21f, 7.8f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                close()
            }
        }.build()
        return _AirlineStops!!
    }

@Suppress("ObjectPropertyName")
private var _AirlineStops: ImageVector? = null
