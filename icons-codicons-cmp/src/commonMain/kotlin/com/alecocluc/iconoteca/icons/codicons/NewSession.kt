package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.NewSession: ImageVector
    get() {
        if (_NewSession != null) {
            return _NewSession!!
        }
        _NewSession = ImageVector.Builder(
            name = "NewSession",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 6.76601f)
                lineTo(15f, 5.76601f)
                verticalLineTo(12f)
                curveTo(15f, 13.654f, 13.654f, 15f, 12f, 15f)
                horizontalLineTo(4f)
                curveTo(2.346f, 15f, 1f, 13.654f, 1f, 12f)
                verticalLineTo(4.00001f)
                curveTo(1f, 2.34601f, 2.346f, 1.00001f, 4f, 1.00001f)
                horizontalLineTo(10.233f)
                lineTo(9.233f, 2.00001f)
                horizontalLineTo(4f)
                curveTo(2.897f, 2.00001f, 2f, 2.89701f, 2f, 4.00001f)
                verticalLineTo(12f)
                curveTo(2f, 13.103f, 2.897f, 14f, 4f, 14f)
                horizontalLineTo(12f)
                curveTo(13.103f, 14f, 14f, 13.103f, 14f, 12f)
                verticalLineTo(6.76601f)
                close()
                moveTo(15.453f, 0.547012f)
                horizontalLineTo(15.452f)
                curveTo(14.722f, -0.182988f, 13.538f, -0.182988f, 12.807f, 0.547012f)
                lineTo(7.978f, 5.37601f)
                curveTo(7.696f, 5.65801f, 7.497f, 6.01001f, 7.4f, 6.39701f)
                lineTo(7.026f, 7.89501f)
                curveTo(6.863f, 8.54601f, 7.453f, 9.13601f, 8.105f, 8.97401f)
                lineTo(9.603f, 8.59901f)
                curveTo(9.989f, 8.50201f, 10.342f, 8.30301f, 10.624f, 8.02101f)
                lineTo(15.453f, 3.19201f)
                curveTo(16.183f, 2.46201f, 16.183f, 1.27801f, 15.453f, 0.547012f)
                close()
            }
        }.build()
        return _NewSession!!
    }

@Suppress("ObjectPropertyName")
private var _NewSession: ImageVector? = null
