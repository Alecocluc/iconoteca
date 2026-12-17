package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Vueuse: ImageVector
    get() {
        if (_Vueuse != null) {
            return _Vueuse!!
        }
        _Vueuse = ImageVector.Builder(
            name = "Vueuse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0.876f, 0.001f)
                verticalLineToRelative(12.873f)
                curveTo(0.876f, 19.018f, 5.856f, 24f, 12f, 24f)
                reflectiveCurveToRelative(11.124f, -4.982f, 11.124f, -11.126f)
                verticalLineTo(0f)
                horizontalLineToRelative(-9.218f)
                verticalLineToRelative(12.874f)
                curveToRelative(0f, 2.543f, -3.812f, 2.543f, -3.812f, 0f)
                verticalLineTo(0f)
                close()
                moveToRelative(4.609f, 1.001f)
                horizontalLineToRelative(3.608f)
                verticalLineToRelative(11.872f)
                curveTo(9.089f, 14.555f, 10.354f, 15.79f, 12f, 15.79f)
                reflectiveCurveToRelative(2.911f, -1.236f, 2.907f, -2.916f)
                verticalLineTo(1.002f)
                horizontalLineToRelative(3.608f)
                verticalLineToRelative(11.872f)
                arcToRelative(6.515f, 6.515f, 0f, false, true, -13.03f, 0f)
                close()
            }
        }.build()
        return _Vueuse!!
    }

@Suppress("ObjectPropertyName")
private var _Vueuse: ImageVector? = null
