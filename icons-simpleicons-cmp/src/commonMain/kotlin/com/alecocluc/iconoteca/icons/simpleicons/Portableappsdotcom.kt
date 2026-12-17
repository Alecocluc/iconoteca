package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Portableappsdotcom: ImageVector
    get() {
        if (_Portableappsdotcom != null) {
            return _Portableappsdotcom!!
        }
        _Portableappsdotcom = ImageVector.Builder(
            name = "Portableappsdotcom",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(7.977f, 0f, 4.419f, 1.984f, 2.24f, 5.022f)
                curveToRelative(-1.816f, 4.295f, 0.987f, 7.619f, 4.001f, 7.532f)
                curveToRelative(2.925f, -0.084f, 5.264f, -1.365f, 7.04f, -3.4f)
                lineToRelative(-3.02f, -3.015f)
                horizontalLineToRelative(10.635f)
                lineToRelative(-0.037f, 10.577f)
                lineToRelative(-2.788f, -2.782f)
                curveToRelative(-2.739f, 2.974f, -5.493f, 5.443f, -9.741f, 5.208f)
                curveTo(3.168f, 18.855f, 0.553f, 14.7f, 0.09f, 10.558f)
                curveTo(0.033f, 11.032f, 0f, 11.512f, 0f, 12f)
                curveTo(0f, 18.63f, 5.37f, 24f, 12f, 24f)
                reflectiveCurveToRelative(12f, -5.371f, 12f, -12f)
                reflectiveCurveTo(18.625f, 0f, 12f, 0f)
                close()
            }
        }.build()
        return _Portableappsdotcom!!
    }

@Suppress("ObjectPropertyName")
private var _Portableappsdotcom: ImageVector? = null
