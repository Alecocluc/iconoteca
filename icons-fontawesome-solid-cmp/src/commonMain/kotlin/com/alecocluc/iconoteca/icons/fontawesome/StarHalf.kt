package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StarHalf: ImageVector
    get() {
        if (_StarHalf != null) {
            return _StarHalf!!
        }
        _StarHalf = ImageVector.Builder(
            name = "StarHalf",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(304.1f, 7.6f)
                curveToRelative(0f, -11.1f, -7.6f, -20.7f, -18.4f, -23.3f)
                reflectiveCurveToRelative(-21.9f, 2.5f, -27f, 12.4f)
                lineTo(193.1f, 125.3f)
                lineTo(33.2f, 150.7f)
                curveToRelative(-8.9f, 1.4f, -16.3f, 7.7f, -19.1f, 16.3f)
                reflectiveCurveToRelative(-0.5f, 18f, 5.8f, 24.4f)
                lineToRelative(114.4f, 114.5f)
                lineToRelative(-25.2f, 159.9f)
                curveToRelative(-1.4f, 8.9f, 2.3f, 17.9f, 9.6f, 23.2f)
                reflectiveCurveToRelative(16.9f, 6.1f, 25f, 2f)
                lineTo(291f, 416.1f)
                curveToRelative(8f, -4.1f, 13.1f, -12.4f, 13.1f, -21.4f)
                lineToRelative(0f, -387.1f)
                close()
            }
        }.build()
        return _StarHalf!!
    }

@Suppress("ObjectPropertyName")
private var _StarHalf: ImageVector? = null
