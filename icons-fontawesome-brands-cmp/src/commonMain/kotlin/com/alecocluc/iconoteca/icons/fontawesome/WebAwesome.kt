package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.WebAwesome: ImageVector
    get() {
        if (_WebAwesome != null) {
            return _WebAwesome!!
        }
        _WebAwesome = ImageVector.Builder(
            name = "WebAwesome",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372.2f, 52f)
                curveToRelative(0f, 20.9f, -12.4f, 39f, -30.2f, 47.2f)
                lineTo(448f, 192f)
                lineTo(552.4f, 171.1f)
                curveToRelative(-5.3f, -7.7f, -8.4f, -17.1f, -8.4f, -27.1f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 26f, -20.6f, 47.1f, -46.4f, 48f)
                lineTo(481f, 442.3f)
                curveToRelative(-10.3f, 23f, -33.2f, 37.7f, -58.4f, 37.7f)
                lineToRelative(-205.2f, 0f)
                curveToRelative(-25.2f, 0f, -48f, -14.8f, -58.4f, -37.7f)
                lineTo(46.4f, 192f)
                curveTo(20.6f, 191.1f, 0f, 170f, 0f, 144f)
                curveTo(0f, 117.5f, 21.5f, 96f, 48f, 96f)
                reflectiveCurveToRelative(48f, 21.5f, 48f, 48f)
                curveToRelative(0f, 10.1f, -3.1f, 19.4f, -8.4f, 27.1f)
                lineTo(192f, 192f)
                lineTo(298.1f, 99.1f)
                curveToRelative(-17.7f, -8.3f, -30f, -26.3f, -30f, -47.1f)
                curveToRelative(0f, -28.7f, 23.3f, -52f, 52f, -52f)
                reflectiveCurveToRelative(52f, 23.3f, 52f, 52f)
                lineToRelative(0.1f, 0f)
                close()
            }
        }.build()
        return _WebAwesome!!
    }

@Suppress("ObjectPropertyName")
private var _WebAwesome: ImageVector? = null
