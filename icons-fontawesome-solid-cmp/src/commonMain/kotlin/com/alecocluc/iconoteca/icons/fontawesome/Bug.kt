package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Bug: ImageVector
    get() {
        if (_Bug != null) {
            return _Bug!!
        }
        _Bug = ImageVector.Builder(
            name = "Bug",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 96f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                reflectiveCurveToRelative(96f, 43f, 96f, 96f)
                lineToRelative(0f, 3.6f)
                curveToRelative(0f, 15.7f, -12.7f, 28.4f, -28.4f, 28.4f)
                lineToRelative(-135.1f, 0f)
                curveToRelative(-15.7f, 0f, -28.4f, -12.7f, -28.4f, -28.4f)
                lineToRelative(0f, -3.6f)
                close()
                moveToRelative(345.6f, 12.8f)
                curveToRelative(10.6f, 14.1f, 7.7f, 34.2f, -6.4f, 44.8f)
                lineToRelative(-97.8f, 73.3f)
                curveToRelative(5.3f, 8.9f, 9.3f, 18.7f, 11.8f, 29.1f)
                lineToRelative(98.8f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 2.6f, -0.1f, 5.3f, -0.2f, 7.9f)
                lineToRelative(83.4f, 62.5f)
                curveToRelative(14.1f, 10.6f, 17f, 30.7f, 6.4f, 44.8f)
                reflectiveCurveToRelative(-30.7f, 17f, -44.8f, 6.4f)
                lineToRelative(-63.1f, -47.3f)
                curveToRelative(-23.2f, 44.2f, -66.5f, 76.2f, -117.7f, 83.9f)
                lineTo(312f, 280f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 230.2f)
                curveToRelative(-51.2f, -7.7f, -94.5f, -39.7f, -117.7f, -83.9f)
                lineTo(83.2f, 473.6f)
                curveToRelative(-14.1f, 10.6f, -34.2f, 7.7f, -44.8f, -6.4f)
                reflectiveCurveToRelative(-7.7f, -34.2f, 6.4f, -44.8f)
                lineToRelative(83.4f, -62.5f)
                curveToRelative(-0.1f, -2.6f, -0.2f, -5.2f, -0.2f, -7.9f)
                lineToRelative(0f, -32f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(98.8f, 0f)
                curveToRelative(2.5f, -10.4f, 6.5f, -20.2f, 11.8f, -29.1f)
                lineTo(44.8f, 153.6f)
                curveToRelative(-14.1f, -10.6f, -17f, -30.7f, -6.4f, -44.8f)
                reflectiveCurveToRelative(30.7f, -17f, 44.8f, -6.4f)
                lineTo(192f, 184f)
                curveToRelative(12.3f, -5.1f, 25.8f, -8f, 40f, -8f)
                lineToRelative(112f, 0f)
                curveToRelative(14.2f, 0f, 27.7f, 2.8f, 40f, 8f)
                lineToRelative(108.8f, -81.6f)
                curveToRelative(14.1f, -10.6f, 34.2f, -7.7f, 44.8f, 6.4f)
                close()
            }
        }.build()
        return _Bug!!
    }

@Suppress("ObjectPropertyName")
private var _Bug: ImageVector? = null
