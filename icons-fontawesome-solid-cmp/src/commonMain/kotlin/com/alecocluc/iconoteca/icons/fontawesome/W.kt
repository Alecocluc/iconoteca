package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.W: ImageVector
    get() {
        if (_W != null) {
            return _W!!
        }
        _W = ImageVector.Builder(
            name = "W",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.8f, 34f)
                curveToRelative(16.5f, -6.2f, 35f, 2.2f, 41.2f, 18.7f)
                lineTo(172.2f, 346.7f)
                lineTo(257.3f, 55f)
                curveToRelative(4f, -13.7f, 16.5f, -23f, 30.7f, -23f)
                reflectiveCurveToRelative(26.7f, 9.4f, 30.7f, 23f)
                lineTo(403.8f, 346.7f)
                lineTo(514f, 52.8f)
                curveToRelative(6.2f, -16.5f, 24.6f, -24.9f, 41.2f, -18.7f)
                reflectiveCurveTo(580.2f, 58.7f, 574f, 75.2f)
                lineToRelative(-144f, 384f)
                curveToRelative(-4.8f, 12.9f, -17.4f, 21.3f, -31.2f, 20.7f)
                reflectiveCurveToRelative(-25.7f, -9.8f, -29.5f, -23f)
                lineTo(288f, 178.3f)
                lineTo(206.7f, 457f)
                curveToRelative(-3.9f, 13.2f, -15.8f, 22.5f, -29.5f, 23f)
                reflectiveCurveToRelative(-26.3f, -7.8f, -31.2f, -20.7f)
                lineTo(2f, 75.2f)
                curveTo(-4.2f, 58.7f, 4.2f, 40.2f, 20.8f, 34f)
                close()
            }
        }.build()
        return _W!!
    }

@Suppress("ObjectPropertyName")
private var _W: ImageVector? = null
