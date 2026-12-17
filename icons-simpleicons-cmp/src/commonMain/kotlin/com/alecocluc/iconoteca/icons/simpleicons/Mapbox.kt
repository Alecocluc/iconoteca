package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mapbox: ImageVector
    get() {
        if (_Mapbox != null) {
            return _Mapbox!!
        }
        _Mapbox = ImageVector.Builder(
            name = "Mapbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.372f, 0f, 0f, 5.372f, 0f, 12f)
                reflectiveCurveToRelative(5.372f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.372f, 12f, -12f)
                reflectiveCurveTo(18.628f, 0f, 12f, 0f)
                close()
                moveToRelative(5.696f, 14.943f)
                curveToRelative(-4.103f, 4.103f, -11.433f, 2.794f, -11.433f, 2.794f)
                reflectiveCurveTo(4.94f, 10.421f, 9.057f, 6.304f)
                curveToRelative(2.281f, -2.281f, 6.061f, -2.187f, 8.45f, 0.189f)
                reflectiveCurveToRelative(2.471f, 6.168f, 0.189f, 8.45f)
                close()
                moveToRelative(-4.319f, -7.91f)
                lineToRelative(-1.174f, 2.416f)
                lineToRelative(-2.416f, 1.174f)
                lineToRelative(2.416f, 1.174f)
                lineToRelative(1.174f, 2.416f)
                lineToRelative(1.174f, -2.416f)
                lineToRelative(2.416f, -1.174f)
                lineToRelative(-2.416f, -1.174f)
                lineToRelative(-1.174f, -2.416f)
                close()
            }
        }.build()
        return _Mapbox!!
    }

@Suppress("ObjectPropertyName")
private var _Mapbox: ImageVector? = null
