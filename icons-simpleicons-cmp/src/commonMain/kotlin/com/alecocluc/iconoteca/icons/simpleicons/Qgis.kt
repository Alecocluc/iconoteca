package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Qgis: ImageVector
    get() {
        if (_Qgis != null) {
            return _Qgis!!
        }
        _Qgis = ImageVector.Builder(
            name = "Qgis",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.879f, 13.006f)
                verticalLineToRelative(3.65f)
                lineToRelative(-3.004f, -3.048f)
                verticalLineToRelative(-3.495f)
                horizontalLineToRelative(3.582f)
                lineToRelative(2.852f, 2.893f)
                horizontalLineToRelative(-3.43f)
                close()
                moveToRelative(10.886f, 7.606f)
                verticalLineTo(24f)
                horizontalLineToRelative(-3.654f)
                lineToRelative(-5.73f, -5.9f)
                verticalLineToRelative(-3.55f)
                horizontalLineToRelative(3.354f)
                lineToRelative(6.03f, 6.062f)
                close()
                moveToRelative(-10.828f, -1.448f)
                lineToRelative(3.372f, 3.371f)
                curveToRelative(-1.309f, 0.442f, -2.557f, 0.726f, -4.325f, 0.726f)
                curveTo(5.136f, 23.26f, 0f, 18.243f, 0f, 11.565f)
                curveTo(0f, 4.92f, 5.136f, 0f, 11.984f, 0f)
                curveTo(18.864f, 0f, 24f, 4.952f, 24f, 11.565f)
                curveToRelative(0f, 2.12f, -0.523f, 4.076f, -1.457f, 5.759f)
                lineToRelative(-3.625f, -3.725f)
                arcToRelative(8.393f, 8.393f, 0f, false, false, 0.24f, -2.005f)
                curveToRelative(0f, -4.291f, -3.148f, -7.527f, -7.1f, -7.527f)
                curveToRelative(-3.954f, 0f, -7.248f, 3.236f, -7.248f, 7.527f)
                reflectiveCurveToRelative(3.33f, 7.6f, 7.247f, 7.6f)
                curveToRelative(0.548f, 0f, 0.661f, 0.017f, 0.88f, -0.03f)
                close()
            }
        }.build()
        return _Qgis!!
    }

@Suppress("ObjectPropertyName")
private var _Qgis: ImageVector? = null
