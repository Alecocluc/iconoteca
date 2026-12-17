package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MagnifyingGlassDollar: ImageVector
    get() {
        if (_MagnifyingGlassDollar != null) {
            return _MagnifyingGlassDollar!!
        }
        _MagnifyingGlassDollar = ImageVector.Builder(
            name = "MagnifyingGlassDollar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 208f)
                curveToRelative(0f, 45.9f, -14.9f, 88.3f, -40f, 122.7f)
                lineTo(502.6f, 457.4f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                reflectiveCurveToRelative(-32.8f, 12.5f, -45.3f, 0f)
                lineTo(330.7f, 376f)
                curveTo(296.3f, 401.1f, 253.9f, 416f, 208f, 416f)
                curveTo(93.1f, 416f, 0f, 322.9f, 0f, 208f)
                reflectiveCurveTo(93.1f, 0f, 208f, 0f)
                reflectiveCurveTo(416f, 93.1f, 416f, 208f)
                close()
                moveTo(212f, 96f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                lineToRelative(0f, 4f)
                curveToRelative(-28.8f, 0.3f, -52f, 23.7f, -52f, 52.5f)
                curveToRelative(0f, 25.7f, 18.5f, 47.6f, 43.9f, 51.8f)
                lineToRelative(41.7f, 7f)
                curveToRelative(6f, 1f, 10.4f, 6.2f, 10.4f, 12.3f)
                curveToRelative(0f, 6.9f, -5.6f, 12.5f, -12.5f, 12.5f)
                lineTo(168f, 256f)
                curveToRelative(-11f, 0f, -20f, 9f, -20f, 20f)
                reflectiveCurveToRelative(9f, 20f, 20f, 20f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 4f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -4.7f)
                curveToRelative(25f, -4.1f, 44f, -25.7f, 44f, -51.8f)
                curveToRelative(0f, -25.7f, -18.5f, -47.6f, -43.9f, -51.8f)
                lineToRelative(-41.7f, -7f)
                curveToRelative(-6f, -1f, -10.4f, -6.2f, -10.4f, -12.3f)
                curveToRelative(0f, -6.9f, 5.6f, -12.5f, 12.5f, -12.5f)
                lineToRelative(47.5f, 0f)
                curveToRelative(11f, 0f, 20f, -9f, 20f, -20f)
                reflectiveCurveToRelative(-9f, -20f, -20f, -20f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, -4f)
                curveToRelative(0f, -11f, -9f, -20f, -20f, -20f)
                close()
            }
        }.build()
        return _MagnifyingGlassDollar!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassDollar: ImageVector? = null
