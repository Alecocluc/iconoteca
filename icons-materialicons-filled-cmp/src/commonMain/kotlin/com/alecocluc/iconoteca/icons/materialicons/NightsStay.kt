package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.NightsStay: ImageVector
    get() {
        if (_NightsStay != null) {
            return _NightsStay!!
        }
        _NightsStay = ImageVector.Builder(
            name = "NightsStay",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.1f, 12.08f)
                curveToRelative(-2.33f, -4.51f, -0.5f, -8.48f, 0.53f, -10.07f)
                curveTo(6.27f, 2.2f, 1.98f, 6.59f, 1.98f, 12f)
                curveToRelative(0f, 0.14f, 0.02f, 0.28f, 0.02f, 0.42f)
                curveToRelative(0.62f, -0.27f, 1.29f, -0.42f, 2f, -0.42f)
                curveToRelative(1.66f, 0f, 3.18f, 0.83f, 4.1f, 2.15f)
                arcTo(4.01f, 4.01f, 0f, false, true, 11f, 18f)
                curveToRelative(0f, 1.52f, -0.87f, 2.83f, -2.12f, 3.51f)
                curveToRelative(0.98f, 0.32f, 2.03f, 0.5f, 3.11f, 0.5f)
                curveToRelative(3.5f, 0f, 6.58f, -1.8f, 8.37f, -4.52f)
                curveToRelative(-2.36f, 0.23f, -6.98f, -0.97f, -9.26f, -5.41f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 16f)
                horizontalLineToRelative(-0.18f)
                curveTo(6.4f, 14.84f, 5.3f, 14f, 4f, 14f)
                curveToRelative(-1.66f, 0f, -3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                horizontalLineToRelative(3f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
            }
        }.build()
        return _NightsStay!!
    }

@Suppress("ObjectPropertyName")
private var _NightsStay: ImageVector? = null
