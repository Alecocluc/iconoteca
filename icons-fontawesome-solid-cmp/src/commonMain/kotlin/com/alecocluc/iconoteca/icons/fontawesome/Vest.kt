package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Vest: ImageVector
    get() {
        if (_Vest != null) {
            return _Vest!!
        }
        _Vest = ImageVector.Builder(
            name = "Vest",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 464f)
                lineToRelative(0f, -170.1f)
                curveToRelative(0f, -3.9f, -0.5f, -7.8f, -1.4f, -11.6f)
                lineTo(144.4f, 65.4f)
                curveTo(162.1f, 77.2f, 188.2f, 88f, 224f, 88f)
                reflectiveCurveToRelative(61.9f, -10.8f, 79.6f, -22.6f)
                lineTo(249.4f, 282.3f)
                curveToRelative(-1f, 3.8f, -1.4f, 7.7f, -1.4f, 11.6f)
                lineTo(248f, 464f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(104f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -193.5f)
                curveToRelative(0f, -9.5f, -2.8f, -18.7f, -8.1f, -26.6f)
                lineToRelative(-47.9f, -71.8f)
                curveToRelative(-5.3f, -7.9f, -8.1f, -17.1f, -8.1f, -26.6f)
                lineTo(384f, 48f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-3.5f, 0f)
                curveToRelative(-0.3f, 0f, -0.6f, 0f, -1f, 0f)
                curveToRelative(-0.6f, 0f, -1.2f, 0f, -1.8f, 0f)
                curveToRelative(-18.8f, 0f, -34.1f, 9.7f, -44.1f, 18.8f)
                curveToRelative(-9.3f, 8.4f, -28.5f, 21.2f, -61.7f, 21.2f)
                reflectiveCurveToRelative(-52.4f, -12.8f, -61.7f, -21.2f)
                curveToRelative(-10f, -9.1f, -25.3f, -18.8f, -44.1f, -18.8f)
                curveToRelative(-0.6f, 0f, -1.2f, 0f, -1.8f, 0f)
                curveToRelative(-0.3f, 0f, -0.6f, 0f, -1f, 0f)
                lineTo(112f, 0f)
                curveTo(85.5f, 0f, 64f, 21.5f, 64f, 48f)
                lineToRelative(0f, 97.5f)
                curveToRelative(0f, 9.5f, -2.8f, 18.7f, -8.1f, 26.6f)
                lineTo(8.1f, 243.9f)
                curveTo(2.8f, 251.8f, 0f, 261.1f, 0f, 270.5f)
                lineTo(0f, 464f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(104f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                close()
            }
        }.build()
        return _Vest!!
    }

@Suppress("ObjectPropertyName")
private var _Vest: ImageVector? = null
