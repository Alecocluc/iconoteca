package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StarHalfStroke: ImageVector
    get() {
        if (_StarHalfStroke != null) {
            return _StarHalfStroke!!
        }
        _StarHalfStroke = ImageVector.Builder(
            name = "StarHalfStroke",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288.1f, 353.6f)
                curveToRelative(10f, 0f, 19.9f, 2.3f, 29f, 7f)
                lineToRelative(74.4f, 37.9f)
                lineToRelative(-13f, -82.5f)
                curveToRelative(-3.2f, -20.2f, 3.5f, -40.7f, 17.9f, -55.2f)
                lineToRelative(59f, -59.1f)
                lineToRelative(-82.5f, -13.1f)
                curveToRelative(-20.2f, -3.2f, -37.7f, -15.9f, -47f, -34.1f)
                lineToRelative(-38f, -74.4f)
                lineToRelative(0f, 273.6f)
                close()
                moveTo(457.4f, 489f)
                curveToRelative(-7.3f, 5.3f, -17f, 6.1f, -25f, 2f)
                lineTo(288.1f, 417.6f)
                lineTo(143.8f, 491f)
                curveToRelative(-8f, 4.1f, -17.7f, 3.3f, -25f, -2f)
                reflectiveCurveToRelative(-11f, -14.2f, -9.6f, -23.2f)
                lineTo(134.4f, 305.9f)
                lineTo(20f, 191.4f)
                curveToRelative(-6.4f, -6.4f, -8.6f, -15.8f, -5.8f, -24.4f)
                reflectiveCurveToRelative(10.1f, -14.9f, 19.1f, -16.3f)
                lineToRelative(159.9f, -25.4f)
                lineToRelative(73.6f, -144.2f)
                curveToRelative(4.1f, -8f, 12.4f, -13.1f, 21.4f, -13.1f)
                reflectiveCurveToRelative(17.3f, 5.1f, 21.4f, 13.1f)
                lineTo(383f, 125.3f)
                lineTo(542.9f, 150.7f)
                curveToRelative(8.9f, 1.4f, 16.3f, 7.7f, 19.1f, 16.3f)
                reflectiveCurveToRelative(0.5f, 18f, -5.8f, 24.4f)
                lineTo(441.7f, 305.9f)
                lineTo(467f, 465.8f)
                curveToRelative(1.4f, 8.9f, -2.3f, 17.9f, -9.6f, 23.2f)
                close()
            }
        }.build()
        return _StarHalfStroke!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalfStroke: ImageVector? = null
