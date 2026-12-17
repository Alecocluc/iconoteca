package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hamsa: ImageVector
    get() {
        if (_Hamsa != null) {
            return _Hamsa!!
        }
        _Hamsa = ImageVector.Builder(
            name = "Hamsa",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.6f, 288f)
                lineTo(80f, 288f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineTo(96f, 72f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 132f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -164f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 164f)
                curveToRelative(0f, 11f, 9f, 20f, 20f, 20f)
                reflectiveCurveToRelative(20f, -9f, 20f, -20f)
                lineToRelative(0f, -132f)
                curveToRelative(0f, -22.1f, 17.9f, -40f, 40f, -40f)
                reflectiveCurveToRelative(40f, 17.9f, 40f, 40f)
                lineToRelative(0f, 200f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(45.4f, 0f)
                curveToRelative(19.1f, 0f, 34.6f, 15.5f, 34.6f, 34.6f)
                curveToRelative(0f, 8.6f, -3.2f, 16.9f, -9f, 23.3f)
                lineTo(416.6f, 441f)
                curveToRelative(-41.1f, 45.2f, -99.4f, 71f, -160.6f, 71f)
                reflectiveCurveTo(136.6f, 486.2f, 95.4f, 441f)
                lineTo(9f, 345.9f)
                curveToRelative(-5.8f, -6.4f, -9f, -14.7f, -9f, -23.3f)
                curveToRelative(0f, -19.1f, 15.5f, -34.6f, 34.6f, -34.6f)
                close()
                moveTo(256f, 288f)
                curveToRelative(-38.4f, 0f, -76.8f, 35.8f, -90.6f, 50.2f)
                curveToRelative(-3.6f, 3.7f, -5.4f, 8.7f, -5.4f, 13.8f)
                reflectiveCurveToRelative(1.8f, 10.1f, 5.4f, 13.8f)
                curveTo(179.2f, 380.2f, 217.6f, 416f, 256f, 416f)
                reflectiveCurveToRelative(76.8f, -35.8f, 90.6f, -50.2f)
                curveToRelative(3.6f, -3.7f, 5.4f, -8.7f, 5.4f, -13.8f)
                reflectiveCurveToRelative(-1.8f, -10.1f, -5.4f, -13.8f)
                curveTo(332.8f, 323.8f, 294.4f, 288f, 256f, 288f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, 64f)
                arcToRelative(32f, 32f, 0f, true, true, 0f, -64f)
                close()
            }
        }.build()
        return _Hamsa!!
    }

@Suppress("ObjectPropertyName")
private var _Hamsa: ImageVector? = null
