package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.V: ImageVector
    get() {
        if (_V != null) {
            return _V!!
        }
        _V = ImageVector.Builder(
            name = "V",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.7f, 34.5f)
                curveToRelative(16.3f, -6.8f, 35f, 0.9f, 41.8f, 17.2f)
                lineTo(192f, 364.8f)
                lineTo(322.5f, 51.7f)
                curveToRelative(6.8f, -16.3f, 25.5f, -24f, 41.8f, -17.2f)
                reflectiveCurveToRelative(24f, 25.5f, 17.2f, 41.8f)
                lineToRelative(-160f, 384f)
                curveToRelative(-5f, 11.9f, -16.6f, 19.7f, -29.5f, 19.7f)
                reflectiveCurveToRelative(-24.6f, -7.8f, -29.5f, -19.7f)
                lineTo(2.5f, 76.3f)
                curveToRelative(-6.8f, -16.3f, 0.9f, -35f, 17.2f, -41.8f)
                close()
            }
        }.build()
        return _V!!
    }

@Suppress("ObjectPropertyName")
private var _V: ImageVector? = null
