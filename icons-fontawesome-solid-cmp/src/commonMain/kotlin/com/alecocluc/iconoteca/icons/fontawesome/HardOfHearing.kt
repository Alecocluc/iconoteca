package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HardOfHearing: ImageVector
    get() {
        if (_HardOfHearing != null) {
            return _HardOfHearing!!
        }
        _HardOfHearing = ImageVector.Builder(
            name = "HardOfHearing",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502.6f, 54.6f)
                lineToRelative(-40f, 40f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(40f, -40f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                close()
                moveToRelative(-320f, 320f)
                lineToRelative(-128f, 128f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(128f, -128f)
                curveToRelative(12.5f, -12.5f, 32.8f, -12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, 32.8f, 0f, 45.3f)
                close()
                moveTo(240f, 128f)
                curveToRelative(-57.6f, 0f, -105.1f, 43.6f, -111.3f, 99.5f)
                curveToRelative(-1.9f, 17.6f, -17.8f, 30.2f, -35.3f, 28.3f)
                reflectiveCurveToRelative(-30.2f, -17.8f, -28.3f, -35.3f)
                curveToRelative(9.7f, -88f, 84.3f, -156.5f, 174.9f, -156.5f)
                curveToRelative(97.2f, 0f, 176f, 78.8f, 176f, 176f)
                curveToRelative(0f, 46f, -17.7f, 87.9f, -46.6f, 119.3f)
                curveToRelative(-12f, 13f, -17.4f, 24.8f, -17.4f, 34.7f)
                lineToRelative(0f, 6.1f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -6.1f)
                curveToRelative(0f, -32.9f, 17.4f, -59.6f, 34.4f, -78f)
                curveToRelative(18.4f, -20f, 29.6f, -46.6f, 29.6f, -75.9f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                close()
                moveToRelative(0f, 80f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -44.2f, 35.8f, -80f, 80f, -80f)
                reflectiveCurveToRelative(80f, 35.8f, 80f, 80f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
            }
        }.build()
        return _HardOfHearing!!
    }

@Suppress("ObjectPropertyName")
private var _HardOfHearing: ImageVector? = null
