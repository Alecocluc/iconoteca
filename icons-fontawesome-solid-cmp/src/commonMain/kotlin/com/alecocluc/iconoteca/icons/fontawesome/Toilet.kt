package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 0f)
                curveTo(10.7f, 0f, 0f, 10.7f, 0f, 24f)
                reflectiveCurveTo(10.7f, 48f, 24f, 48f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, 148.9f)
                curveToRelative(-1.9f, 1.4f, -3.8f, 2.9f, -5.6f, 4.4f)
                curveToRelative(-15.5f, 13.2f, -26.4f, 31.6f, -26.4f, 54.6f)
                curveToRelative(0f, 46.9f, 14.3f, 84.1f, 37f, 112.5f)
                curveToRelative(14.2f, 17.7f, 31.1f, 31.3f, 48.5f, 41.8f)
                lineTo(65.6f, 469.9f)
                curveToRelative(-3.3f, 9.8f, -1.6f, 20.5f, 4.4f, 28.8f)
                reflectiveCurveTo(85.7f, 512f, 96f, 512f)
                lineToRelative(256f, 0f)
                curveToRelative(10.3f, 0f, 19.9f, -4.9f, 26f, -13.3f)
                reflectiveCurveToRelative(7.7f, -19.1f, 4.4f, -28.8f)
                lineToRelative(-19.8f, -59.5f)
                curveToRelative(17.4f, -10.5f, 34.3f, -24.1f, 48.5f, -41.8f)
                curveToRelative(22.7f, -28.4f, 37f, -65.5f, 37f, -112.5f)
                curveToRelative(0f, -23.1f, -10.9f, -41.5f, -26.4f, -54.6f)
                curveToRelative(-1.8f, -1.5f, -3.7f, -3f, -5.6f, -4.4f)
                lineToRelative(0f, -148.9f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveTo(437.3f, 0f, 424f, 0f)
                lineTo(24f, 0f)
                close()
                moveTo(96f, 80f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                reflectiveCurveToRelative(-7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                close()
                moveTo(224f, 288f)
                curveToRelative(-88.4f, 0f, -160f, -14.3f, -160f, -32f)
                reflectiveCurveToRelative(71.6f, -32f, 160f, -32f)
                reflectiveCurveToRelative(160f, 14.3f, 160f, 32f)
                reflectiveCurveToRelative(-71.6f, 32f, -160f, 32f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
