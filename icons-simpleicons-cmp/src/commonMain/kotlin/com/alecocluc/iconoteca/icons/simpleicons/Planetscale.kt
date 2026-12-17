package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Planetscale: ImageVector
    get() {
        if (_Planetscale != null) {
            return _Planetscale!!
        }
        _Planetscale = ImageVector.Builder(
            name = "Planetscale",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 12f)
                curveTo(0f, 5.373f, 5.373f, 0f, 12f, 0f)
                curveToRelative(4.873f, 0f, 9.067f, 2.904f, 10.947f, 7.077f)
                lineToRelative(-15.87f, 15.87f)
                arcToRelative(11.981f, 11.981f, 0f, false, true, -1.935f, -1.099f)
                lineTo(14.99f, 12f)
                horizontalLineTo(12f)
                lineToRelative(-8.485f, 8.485f)
                arcTo(11.962f, 11.962f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(12.004f, 12f)
                lineTo(24f, 12.004f)
                curveTo(23.998f, 18.628f, 18.628f, 23.998f, 12.004f, 24f)
                close()
            }
        }.build()
        return _Planetscale!!
    }

@Suppress("ObjectPropertyName")
private var _Planetscale: ImageVector? = null
