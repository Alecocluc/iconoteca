package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Nightlight: ImageVector
    get() {
        if (_Nightlight != null) {
            return _Nightlight!!
        }
        _Nightlight = ImageVector.Builder(
            name = "Nightlight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 12f)
                curveToRelative(0f, -4.41f, 3.59f, -8f, 8f, -8f)
                curveToRelative(0.34f, 0f, 0.68f, 0.02f, 1.01f, 0.07f)
                curveTo(13.1f, 6.23f, 12f, 9.05f, 12f, 12f)
                reflectiveCurveToRelative(1.1f, 5.77f, 3.01f, 7.93f)
                curveToRelative(-0.33f, 0.05f, -0.67f, 0.07f, -1.01f, 0.07f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                curveToRelative(0f, -3.7f, 2.01f, -6.92f, 5f, -8.65f)
                arcTo(9.973f, 9.973f, 0f, false, false, 14f, 2f)
                curveTo(8.48f, 2f, 4f, 6.48f, 4f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                curveToRelative(1.82f, 0f, 3.53f, -0.5f, 5f, -1.35f)
                curveToRelative(-2.99f, -1.73f, -5f, -4.95f, -5f, -8.65f)
                close()
                moveToRelative(1.01f, 7.93f)
                curveToRelative(-0.33f, 0.05f, -0.67f, 0.07f, -1.01f, 0.07f)
                curveToRelative(-4.41f, 0f, -8f, -3.59f, -8f, -8f)
                reflectiveCurveToRelative(3.59f, -8f, 8f, -8f)
                curveToRelative(0.34f, 0f, 0.68f, 0.02f, 1.01f, 0.07f)
                curveTo(13.1f, 6.23f, 12f, 9.05f, 12f, 12f)
                reflectiveCurveToRelative(1.1f, 5.77f, 3.01f, 7.93f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
