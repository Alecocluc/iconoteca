package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Cloud: ImageVector
    get() {
        if (_Cloud != null) {
            return _Cloud!!
        }
        _Cloud = ImageVector.Builder(
            name = "Cloud",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 192f)
                curveToRelative(0f, -88.4f, 71.6f, -160f, 160f, -160f)
                curveToRelative(47.1f, 0f, 89.4f, 20.4f, 118.7f, 52.7f)
                curveToRelative(10.6f, -3.1f, 21.8f, -4.7f, 33.3f, -4.7f)
                curveToRelative(66.3f, 0f, 120f, 53.7f, 120f, 120f)
                curveToRelative(0f, 13.2f, -2.1f, 25.9f, -6.1f, 37.8f)
                curveToRelative(41.6f, 21.1f, 70.1f, 64.3f, 70.1f, 114.2f)
                curveToRelative(0f, 70.7f, -57.3f, 128f, -128f, 128f)
                lineToRelative(-304f, 0f)
                curveToRelative(-79.5f, 0f, -144f, -64.5f, -144f, -144f)
                curveToRelative(0f, -56.8f, 32.9f, -105.9f, 80.7f, -129.4f)
                curveToRelative(-0.4f, -4.8f, -0.7f, -9.7f, -0.7f, -14.6f)
                close()
                moveTo(240f, 80f)
                curveToRelative(-61.9f, 0f, -112f, 50.1f, -112f, 112f)
                curveToRelative(0f, 8.4f, 0.9f, 16.6f, 2.7f, 24.5f)
                curveToRelative(2.7f, 12.1f, -4.3f, 24.3f, -16.1f, 28.1f)
                curveToRelative(-38.7f, 12.4f, -66.6f, 48.7f, -66.6f, 91.4f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(304f, 0f)
                curveToRelative(44.2f, 0f, 80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -37.4f, -25.7f, -68.9f, -60.5f, -77.6f)
                curveToRelative(-7.5f, -1.9f, -13.6f, -7.2f, -16.5f, -14.3f)
                reflectiveCurveToRelative(-2.1f, -15.2f, 2f, -21.7f)
                curveToRelative(7f, -11.1f, 11f, -24.2f, 11f, -38.3f)
                curveToRelative(0f, -39.8f, -32.2f, -72f, -72f, -72f)
                curveToRelative(-11.1f, 0f, -21.5f, 2.5f, -30.8f, 6.9f)
                curveToRelative(-10.5f, 5f, -23.1f, 1.7f, -29.8f, -7.8f)
                curveToRelative(-20.3f, -28.6f, -53.7f, -47.1f, -91.3f, -47.1f)
                close()
            }
        }.build()
        return _Cloud!!
    }

@Suppress("ObjectPropertyName")
private var _Cloud: ImageVector? = null
