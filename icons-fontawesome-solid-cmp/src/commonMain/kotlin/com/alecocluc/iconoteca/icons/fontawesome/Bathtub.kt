package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bathtub: ImageVector
    get() {
        if (_Bathtub != null) {
            return _Bathtub!!
        }
        _Bathtub = ImageVector.Builder(
            name = "Bathtub",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 77.3f)
                curveToRelative(0f, -7.3f, 5.9f, -13.3f, 13.3f, -13.3f)
                curveToRelative(3.5f, 0f, 6.9f, 1.4f, 9.4f, 3.9f)
                lineToRelative(14.9f, 14.9f)
                curveToRelative(-3.6f, 9.1f, -5.5f, 18.9f, -5.5f, 29.2f)
                curveToRelative(0f, 19.9f, 7.2f, 38f, 19.2f, 52f)
                curveToRelative(-5.3f, 9.2f, -4f, 21.1f, 3.8f, 29f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                lineTo(289f, 89f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                curveToRelative(-7.8f, -7.9f, -19.8f, -9.1f, -29f, -3.8f)
                curveToRelative(-14f, -12f, -32.1f, -19.2f, -52f, -19.2f)
                curveToRelative(-10.3f, 0f, -20.2f, 2f, -29.2f, 5.5f)
                lineTo(163.9f, 22.6f)
                curveTo(149.4f, 8.1f, 129.7f, 0f, 109.3f, 0f)
                curveTo(66.6f, 0f, 32f, 34.6f, 32f, 77.3f)
                lineTo(32f, 256f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 28.4f, 12.4f, 54f, 32f, 71.6f)
                lineTo(64f, 480f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -16f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -40.4f)
                curveToRelative(19.6f, -17.6f, 32f, -43.1f, 32f, -71.6f)
                lineToRelative(0f, -48f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineTo(96f, 256f)
                lineTo(96f, 77.3f)
                close()
            }
        }.build()
        return _Bathtub!!
    }

@Suppress("ObjectPropertyName")
private var _Bathtub: ImageVector? = null
