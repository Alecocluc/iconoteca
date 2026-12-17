package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WheelchairMove: ImageVector
    get() {
        if (_WheelchairMove != null) {
            return _WheelchairMove!!
        }
        _WheelchairMove = ImageVector.Builder(
            name = "WheelchairMove",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(312f, 56f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveTo(205.4f, 124.1f)
                curveToRelative(-6.4f, -5.2f, -15.6f, -4.7f, -21.4f, 1.1f)
                lineToRelative(-33.4f, 33.4f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(138.8f, 80f)
                curveToRelative(29f, -29f, 75.2f, -31.4f, 107f, -5.5f)
                lineToRelative(81.3f, 66f)
                curveToRelative(21.4f, 17.4f, 23.8f, 49.2f, 5.2f, 69.5f)
                lineToRelative(-41.8f, 46f)
                lineToRelative(98f, 0f)
                curveToRelative(30.3f, 0f, 53f, 27.7f, 47.1f, 57.4f)
                lineTo(407.4f, 454.3f)
                curveToRelative(-3.5f, 17.3f, -20.3f, 28.6f, -37.7f, 25.1f)
                reflectiveCurveToRelative(-28.6f, -20.3f, -25.1f, -37.7f)
                lineTo(369f, 320f)
                lineTo(316.8f, 320f)
                curveToRelative(2.1f, 10.3f, 3.2f, 21f, 3.2f, 32f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                reflectiveCurveTo(0f, 440.4f, 0f, 352f)
                reflectiveCurveTo(71.6f, 192f, 160f, 192f)
                curveToRelative(6f, 0f, 11.9f, 0.3f, 17.8f, 1f)
                lineToRelative(50.4f, -50.4f)
                lineToRelative(-22.7f, -18.5f)
                close()
                moveTo(160f, 448f)
                arcToRelative(96f, 96f, 0f, true, false, 0f, -192f)
                arcToRelative(96f, 96f, 0f, true, false, 0f, 192f)
                close()
            }
        }.build()
        return _WheelchairMove!!
    }

@Suppress("ObjectPropertyName")
private var _WheelchairMove: ImageVector? = null
