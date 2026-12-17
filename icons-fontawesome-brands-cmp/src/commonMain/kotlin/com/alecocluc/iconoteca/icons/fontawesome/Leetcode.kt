package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Leetcode: ImageVector
    get() {
        if (_Leetcode != null) {
            return _Leetcode!!
        }
        _Leetcode = ImageVector.Builder(
            name = "Leetcode",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.4f, 9.3f)
                curveTo(246.5f, -2.5f, 265.1f, -3.2f, 277f, 7.9f)
                reflectiveCurveToRelative(12.5f, 29.8f, 1.4f, 41.6f)
                lineToRelative(-43f, 46f)
                curveToRelative(21.5f, 3.3f, 42.1f, 11.8f, 59.1f, 25.6f)
                lineToRelative(74.6f, 60.3f)
                curveToRelative(12.6f, 10.2f, 14.6f, 28.8f, 4.4f, 41.4f)
                reflectiveCurveToRelative(-28.7f, 14.6f, -41.4f, 4.4f)
                lineToRelative(-74.6f, -60.3f)
                curveToRelative(-26.2f, -21.1f, -71.9f, -18.2f, -94.5f, 5.9f)
                lineTo(81f, 261f)
                curveToRelative(-21.5f, 23f, -19.1f, 60f, 5.6f, 84.2f)
                lineToRelative(91.2f, 89.4f)
                curveToRelative(24.9f, 24f, 65.6f, 24f, 90.1f, -0.4f)
                lineToRelative(51.1f, -51f)
                curveToRelative(11.5f, -11.5f, 30.1f, -11.5f, 41.6f, 0.1f)
                reflectiveCurveToRelative(11.4f, 30.2f, -0.1f, 41.7f)
                lineToRelative(-51.1f, 51f)
                curveToRelative(-47.1f, 47.1f, -124f, 47.7f, -171.9f, 1.6f)
                lineToRelative(-92f, -90.2f)
                curveTo(-1.4f, 341.3f, -6f, 267.9f, 38f, 220.7f)
                lineTo(235.4f, 9.3f)
                close()
                moveTo(411.7f, 273.2f)
                curveToRelative(16.2f, 0f, 29.4f, 13.2f, 29.4f, 29.5f)
                reflectiveCurveToRelative(-13.2f, 29.5f, -29.4f, 29.5f)
                lineToRelative(-216.9f, 0f)
                curveToRelative(-16.2f, 0f, -29.4f, -13.2f, -29.4f, -29.5f)
                reflectiveCurveToRelative(13.2f, -29.5f, 29.4f, -29.5f)
                lineToRelative(216.9f, 0f)
                close()
            }
        }.build()
        return _Leetcode!!
    }

@Suppress("ObjectPropertyName")
private var _Leetcode: ImageVector? = null
