package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.LocationOff: ImageVector
    get() {
        if (_LocationOff != null) {
            return _LocationOff!!
        }
        _LocationOff = ImageVector.Builder(
            name = "LocationOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14.5f, 9f)
                curveToRelative(0f, 0.74f, -0.33f, 1.39f, -0.83f, 1.85f)
                lineToRelative(3.63f, 3.63f)
                curveToRelative(0.98f, -1.86f, 1.7f, -3.8f, 1.7f, -5.48f)
                curveToRelative(0f, -3.87f, -3.13f, -7f, -7f, -7f)
                arcToRelative(7f, 7f, 0f, false, false, -5.04f, 2.15f)
                lineToRelative(3.19f, 3.19f)
                curveToRelative(0.46f, -0.52f, 1.11f, -0.84f, 1.85f, -0.84f)
                close()
                moveToRelative(4.37f, 9.6f)
                lineToRelative(-4.63f, -4.63f)
                lineToRelative(-0.11f, -0.11f)
                lineTo(3.27f, 3f)
                lineTo(2f, 4.27f)
                lineToRelative(3.18f, 3.18f)
                curveTo(5.07f, 7.95f, 5f, 8.47f, 5f, 9f)
                curveToRelative(0f, 5.25f, 7f, 13f, 7f, 13f)
                reflectiveCurveToRelative(1.67f, -1.85f, 3.38f, -4.35f)
                lineTo(18.73f, 21f)
                lineTo(20f, 19.73f)
                lineToRelative(-3.63f, -3.63f)
                close()
            }
        }.build()
        return _LocationOff!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff: ImageVector? = null
