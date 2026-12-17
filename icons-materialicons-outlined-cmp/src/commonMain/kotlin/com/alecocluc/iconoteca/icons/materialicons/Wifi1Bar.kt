package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Wifi1Bar: ImageVector
    get() {
        if (_Wifi1Bar != null) {
            return _Wifi1Bar!!
        }
        _Wifi1Bar = ImageVector.Builder(
            name = "Wifi1Bar",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.53f, 17.46f)
                lineTo(12f, 21f)
                lineToRelative(-3.53f, -3.54f)
                curveToRelative(0.9f, -0.9f, 2.15f, -1.46f, 3.53f, -1.46f)
                reflectiveCurveToRelative(2.63f, 0.56f, 3.53f, 1.46f)
                close()
            }
        }.build()
        return _Wifi1Bar!!
    }

@Suppress("ObjectPropertyName")
private var _Wifi1Bar: ImageVector? = null
