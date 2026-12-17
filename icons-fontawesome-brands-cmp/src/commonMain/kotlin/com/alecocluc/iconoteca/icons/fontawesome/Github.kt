package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Github: ImageVector
    get() {
        if (_Github != null) {
            return _Github!!
        }
        _Github = ImageVector.Builder(
            name = "Github",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.5f, 362.5f)
                curveToRelative(-66f, -8f, -112.5f, -55.5f, -112.5f, -117f)
                curveToRelative(0f, -25f, 9f, -52f, 24f, -70f)
                curveToRelative(-6.5f, -16.5f, -5.5f, -51.5f, 2f, -66f)
                curveToRelative(20f, -2.5f, 47f, 8f, 63f, 22.5f)
                curveToRelative(19f, -6f, 39f, -9f, 63.5f, -9f)
                reflectiveCurveToRelative(44.5f, 3f, 62.5f, 8.5f)
                curveToRelative(15.5f, -14f, 43f, -24.5f, 63f, -22f)
                curveToRelative(7f, 13.5f, 8f, 48.5f, 1.5f, 65.5f)
                curveToRelative(16f, 19f, 24.5f, 44.5f, 24.5f, 70.5f)
                curveToRelative(0f, 61.5f, -46.5f, 108f, -113.5f, 116.5f)
                curveToRelative(17f, 11f, 28.5f, 35f, 28.5f, 62.5f)
                lineToRelative(0f, 52f)
                curveTo(323f, 491.5f, 335.5f, 500f, 350.5f, 494f)
                curveTo(441f, 459.5f, 512f, 369f, 512f, 257f)
                curveTo(512f, 115.5f, 397f, 0f, 255.5f, 0f)
                reflectiveCurveTo(0f, 115.5f, 0f, 257f)
                curveToRelative(0f, 111f, 70.5f, 203f, 165.5f, 237.5f)
                curveToRelative(13.5f, 5f, 26.5f, -4f, 26.5f, -17.5f)
                lineToRelative(0f, -40f)
                curveToRelative(-7f, 3f, -16f, 5f, -24f, 5f)
                curveToRelative(-33f, 0f, -52.5f, -18f, -66.5f, -51.5f)
                curveToRelative(-5.5f, -13.5f, -11.5f, -21.5f, -23f, -23f)
                curveToRelative(-6f, -0.5f, -8f, -3f, -8f, -6f)
                curveToRelative(0f, -6f, 10f, -10.5f, 20f, -10.5f)
                curveToRelative(14.5f, 0f, 27f, 9f, 40f, 27.5f)
                curveToRelative(10f, 14.5f, 20.5f, 21f, 33f, 21f)
                reflectiveCurveToRelative(20.5f, -4.5f, 32f, -16f)
                curveToRelative(8.5f, -8.5f, 15f, -16f, 21f, -21f)
                close()
            }
        }.build()
        return _Github!!
    }

@Suppress("ObjectPropertyName")
private var _Github: ImageVector? = null
