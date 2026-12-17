package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.UtensilSpoon: ImageVector
    get() {
        if (_UtensilSpoon != null) {
            return _UtensilSpoon!!
        }
        _UtensilSpoon = ImageVector.Builder(
            name = "UtensilSpoon",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245.8f, 220.9f)
                curveToRelative(-14.5f, -17.6f, -21.8f, -39.2f, -21.8f, -60.8f)
                curveToRelative(0f, -80.2f, 96f, -160.2f, 192f, -160.2f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                curveToRelative(0f, 96f, -80f, 192f, -160.2f, 192f)
                curveToRelative(-21.6f, 0f, -43.2f, -7.3f, -60.8f, -21.8f)
                lineTo(54.6f, 502.6f)
                curveToRelative(-12.5f, 12.5f, -32.8f, 12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, -32.8f, 0f, -45.3f)
                lineTo(245.8f, 220.9f)
                close()
            }
        }.build()
        return _UtensilSpoon!!
    }

@Suppress("ObjectPropertyName")
private var _UtensilSpoon: ImageVector? = null
