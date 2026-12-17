package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.WaterDrop: ImageVector
    get() {
        if (_WaterDrop != null) {
            return _WaterDrop!!
        }
        _WaterDrop = ImageVector.Builder(
            name = "WaterDrop",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-5.33f, 4.55f, -8f, 8.48f, -8f, 11.8f)
                curveToRelative(0f, 4.98f, 3.8f, 8.2f, 8f, 8.2f)
                reflectiveCurveToRelative(8f, -3.22f, 8f, -8.2f)
                curveToRelative(0f, -3.32f, -2.67f, -7.25f, -8f, -11.8f)
                close()
                moveToRelative(1f, 16.91f)
                curveToRelative(-0.32f, 0.06f, -0.65f, 0.09f, -1f, 0.09f)
                curveToRelative(-2.69f, 0f, -4.88f, -1.94f, -5f, -5f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.08f, 2.07f, 1.5f, 3.5f, 3.5f, 3.5f)
                curveToRelative(0.35f, 0f, 0.69f, -0.04f, 1f, -0.13f)
                verticalLineToRelative(1.54f)
                close()
            }
        }.build()
        return _WaterDrop!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDrop: ImageVector? = null
