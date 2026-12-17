package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.Nightlight: ImageVector
    get() {
        if (_Nightlight != null) {
            return _Nightlight!!
        }
        _Nightlight = ImageVector.Builder(
            name = "Nightlight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                curveToRelative(1.82f, 0f, 3.53f, 0.5f, 5f, 1.35f)
                curveToRelative(-2.99f, 1.73f, -5f, 4.95f, -5f, 8.65f)
                reflectiveCurveToRelative(2.01f, 6.92f, 5f, 8.65f)
                arcTo(9.973f, 9.973f, 0f, false, true, 14f, 22f)
                curveTo(8.48f, 22f, 4f, 17.52f, 4f, 12f)
                reflectiveCurveTo(8.48f, 2f, 14f, 2f)
                close()
            }
        }.build()
        return _Nightlight!!
    }

@Suppress("ObjectPropertyName")
private var _Nightlight: ImageVector? = null
