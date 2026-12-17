package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Slash: ImageVector
    get() {
        if (_Slash != null) {
            return _Slash!!
        }
        _Slash = ImageVector.Builder(
            name = "Slash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, -25f)
                curveToRelative(9.4f, -9.4f, 24.6f, -9.4f, 33.9f, 0f)
                lineTo(569f, 503f)
                curveToRelative(9.4f, 9.4f, 9.4f, 24.6f, 0f, 33.9f)
                reflectiveCurveToRelative(-24.6f, 9.4f, -33.9f, 0f)
                lineTo(7f, 9f)
                curveTo(-2.3f, -0.4f, -2.3f, -15.6f, 7f, -25f)
                close()
            }
        }.build()
        return _Slash!!
    }

@Suppress("ObjectPropertyName")
private var _Slash: ImageVector? = null
