package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.LessThan: ImageVector
    get() {
        if (_LessThan != null) {
            return _LessThan!!
        }
        _LessThan = ImageVector.Builder(
            name = "LessThan",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(477.1f, 50.6f)
                curveToRelative(7.4f, 16f, 0.4f, 35.1f, -15.6f, 42.5f)
                lineTo(108.4f, 256f)
                lineTo(461.4f, 419f)
                curveToRelative(16f, 7.4f, 23f, 26.4f, 15.6f, 42.5f)
                reflectiveCurveToRelative(-26.4f, 23f, -42.5f, 15.6f)
                lineToRelative(-416f, -192f)
                curveTo(7.3f, 279.8f, 0f, 268.5f, 0f, 256f)
                reflectiveCurveTo(7.3f, 232.2f, 18.6f, 227f)
                lineToRelative(416f, -192f)
                curveToRelative(16f, -7.4f, 35.1f, -0.4f, 42.5f, 15.6f)
                close()
            }
        }.build()
        return _LessThan!!
    }

@Suppress("ObjectPropertyName")
private var _LessThan: ImageVector? = null
