package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.GreaterThan: ImageVector
    get() {
        if (_GreaterThan != null) {
            return _GreaterThan!!
        }
        _GreaterThan = ImageVector.Builder(
            name = "GreaterThan",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.9f, 50.6f)
                curveToRelative(-7.4f, 16f, -0.4f, 35.1f, 15.6f, 42.5f)
                lineTo(403.6f, 256f)
                lineTo(50.6f, 419f)
                curveToRelative(-16f, 7.4f, -23.1f, 26.4f, -15.6f, 42.5f)
                reflectiveCurveToRelative(26.4f, 23f, 42.5f, 15.6f)
                lineToRelative(416f, -192f)
                curveToRelative(11.3f, -5.2f, 18.6f, -16.6f, 18.6f, -29.1f)
                reflectiveCurveToRelative(-7.3f, -23.8f, -18.6f, -29.1f)
                lineTo(77.4f, 35f)
                curveToRelative(-16f, -7.4f, -35.1f, -0.4f, -42.5f, 15.6f)
                close()
            }
        }.build()
        return _GreaterThan!!
    }

@Suppress("ObjectPropertyName")
private var _GreaterThan: ImageVector? = null
