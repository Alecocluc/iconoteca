package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LocationOn: ImageVector
    get() {
        if (_LocationOn != null) {
            return _LocationOn!!
        }
        _LocationOn = ImageVector.Builder(
            name = "LocationOn",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-4.2f, 0f, -8f, 3.22f, -8f, 8.2f)
                curveToRelative(0f, 3.18f, 2.45f, 6.92f, 7.34f, 11.23f)
                curveToRelative(0.38f, 0.33f, 0.95f, 0.33f, 1.33f, 0f)
                curveTo(17.55f, 17.12f, 20f, 13.38f, 20f, 10.2f)
                curveTo(20f, 5.22f, 16.2f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 10f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
        }.build()
        return _LocationOn!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOn: ImageVector? = null
