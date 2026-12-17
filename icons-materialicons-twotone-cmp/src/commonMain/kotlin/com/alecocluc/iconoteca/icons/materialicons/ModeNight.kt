package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ModeNight: ImageVector
    get() {
        if (_ModeNight != null) {
            return _ModeNight!!
        }
        _ModeNight = ImageVector.Builder(
            name = "ModeNight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(9.5f, 4f)
                curveToRelative(-0.34f, 0f, -0.68f, 0.02f, -1.01f, 0.07f)
                curveTo(10.4f, 6.23f, 11.5f, 9.05f, 11.5f, 12f)
                reflectiveCurveToRelative(-1.1f, 5.77f, -3.01f, 7.93f)
                curveToRelative(0.33f, 0.05f, 0.67f, 0.07f, 1.01f, 0.07f)
                curveToRelative(4.41f, 0f, 8f, -3.59f, 8f, -8f)
                reflectiveCurveToRelative(-3.59f, -8f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                curveToRelative(-1.82f, 0f, -3.53f, 0.5f, -5f, 1.35f)
                curveToRelative(2.99f, 1.73f, 5f, 4.95f, 5f, 8.65f)
                reflectiveCurveToRelative(-2.01f, 6.92f, -5f, 8.65f)
                curveToRelative(1.47f, 0.85f, 3.18f, 1.35f, 5f, 1.35f)
                curveToRelative(5.52f, 0f, 10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(15.02f, 2f, 9.5f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-0.34f, 0f, -0.68f, -0.02f, -1.01f, -0.07f)
                curveToRelative(1.91f, -2.16f, 3.01f, -4.98f, 3.01f, -7.93f)
                reflectiveCurveToRelative(-1.1f, -5.77f, -3.01f, -7.93f)
                curveTo(8.82f, 4.02f, 9.16f, 4f, 9.5f, 4f)
                curveToRelative(4.41f, 0f, 8f, 3.59f, 8f, 8f)
                reflectiveCurveToRelative(-3.59f, 8f, -8f, 8f)
                close()
            }
        }.build()
        return _ModeNight!!
    }

@Suppress("ObjectPropertyName")
private var _ModeNight: ImageVector? = null
