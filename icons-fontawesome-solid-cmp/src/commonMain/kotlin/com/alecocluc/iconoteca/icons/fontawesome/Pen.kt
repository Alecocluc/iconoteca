package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352.9f, 21.2f)
                lineTo(308f, 66.1f)
                lineTo(445.9f, 204f)
                lineTo(490.8f, 159.1f)
                curveTo(504.4f, 145.6f, 512f, 127.2f, 512f, 108f)
                reflectiveCurveToRelative(-7.6f, -37.6f, -21.2f, -51.1f)
                lineTo(455.1f, 21.2f)
                curveTo(441.6f, 7.6f, 423.2f, 0f, 404f, 0f)
                reflectiveCurveToRelative(-37.6f, 7.6f, -51.1f, 21.2f)
                close()
                moveTo(274.1f, 100f)
                lineTo(58.9f, 315.1f)
                curveToRelative(-10.7f, 10.7f, -18.5f, 24.1f, -22.6f, 38.7f)
                lineTo(0.9f, 481.6f)
                curveToRelative(-2.3f, 8.3f, 0f, 17.3f, 6.2f, 23.4f)
                reflectiveCurveToRelative(15.1f, 8.5f, 23.4f, 6.2f)
                lineToRelative(127.8f, -35.5f)
                curveToRelative(14.6f, -4.1f, 27.9f, -11.8f, 38.7f, -22.6f)
                lineTo(412f, 237.9f)
                lineTo(274.1f, 100f)
                close()
            }
        }.build()
        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null
