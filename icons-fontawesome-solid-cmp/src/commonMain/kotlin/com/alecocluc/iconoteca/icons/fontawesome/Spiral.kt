package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Spiral: ImageVector
    get() {
        if (_Spiral != null) {
            return _Spiral!!
        }
        _Spiral = ImageVector.Builder(
            name = "Spiral",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(115.5f, 7.4f)
                curveToRelative(13.6f, -11.3f, 33.8f, -9.5f, 45.1f, 4.1f)
                reflectiveCurveToRelative(9.5f, 33.8f, -4.1f, 45.1f)
                curveTo(100.2f, 103.5f, 64f, 175.2f, 64f, 256f)
                curveTo(64f, 362f, 150f, 448f, 256f, 448f)
                reflectiveCurveToRelative(192f, -86f, 192f, -192f)
                curveToRelative(0f, -75.1f, -60.9f, -136f, -136f, -136f)
                reflectiveCurveTo(176f, 180.9f, 176f, 256f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                reflectiveCurveToRelative(80f, -35.8f, 80f, -80f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                curveToRelative(0f, -48.6f, 39.4f, -88f, 88f, -88f)
                reflectiveCurveToRelative(88f, 39.4f, 88f, 88f)
                curveToRelative(0f, 79.5f, -64.5f, 144f, -144f, 144f)
                reflectiveCurveTo(112f, 335.5f, 112f, 256f)
                curveToRelative(0f, -110.5f, 89.5f, -200f, 200f, -200f)
                reflectiveCurveToRelative(200f, 89.5f, 200f, 200f)
                curveToRelative(0f, 141.4f, -114.6f, 256f, -256f, 256f)
                reflectiveCurveTo(0f, 397.4f, 0f, 256f)
                curveTo(0f, 155.8f, 45f, 66.1f, 115.5f, 7.4f)
                close()
            }
        }.build()
        return _Spiral!!
    }

@Suppress("ObjectPropertyName")
private var _Spiral: ImageVector? = null
