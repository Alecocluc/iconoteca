package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Wifi2Bar: ImageVector
    get() {
        if (_Wifi2Bar != null) {
            return _Wifi2Bar!!
        }
        _Wifi2Bar = ImageVector.Builder(
            name = "Wifi2Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 16f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-6.62f, -1.63f)
                curveToRelative(-0.63f, -0.63f, -0.59f, -1.71f, 0.13f, -2.24f)
                curveTo(7.33f, 10.79f, 9.57f, 10f, 12f, 10f)
                curveToRelative(2.43f, 0f, 4.67f, 0.79f, 6.49f, 2.13f)
                curveToRelative(0.72f, 0.53f, 0.76f, 1.6f, 0.13f, 2.24f)
                curveToRelative(-0.53f, 0.54f, -1.37f, 0.57f, -1.98f, 0.12f)
                arcTo(7.925f, 7.925f, 0f, false, false, 12f, 13f)
                curveToRelative(-1.73f, 0f, -3.33f, 0.55f, -4.64f, 1.49f)
                curveToRelative(-0.61f, 0.44f, -1.45f, 0.41f, -1.98f, -0.12f)
                close()
            }
        }.build()
        return _Wifi2Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi2Bar: ImageVector? = null
