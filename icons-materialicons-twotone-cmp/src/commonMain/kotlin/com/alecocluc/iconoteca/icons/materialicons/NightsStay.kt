package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NightsStay: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(8.1f, 14.15f)
                arcTo(4.01f, 4.01f, 0f, false, true, 11f, 18f)
                curveToRelative(0f, 0.68f, -0.19f, 1.31f, -0.48f, 1.87f)
                arcToRelative(8f, 8f, 0f, false, false, 5.61f, -1.01f)
                curveToRelative(-2.62f, -0.92f, -5.23f, -2.82f, -6.8f, -5.86f)
                curveToRelative(-1.59f, -3.06f, -1.55f, -5.91f, -1.04f, -8.1f)
                arcToRelative(7.966f, 7.966f, 0f, false, false, -4.3f, 7.1f)
                horizontalLineToRelative(0.02f)
                curveToRelative(1.65f, 0f, 3.17f, 0.83f, 4.09f, 2.15f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.78f, 17.51f)
                curveToRelative(-2.47f, 0f, -6.57f, -1.33f, -8.68f, -5.43f)
                curveToRelative(-2.33f, -4.51f, -0.5f, -8.48f, 0.53f, -10.07f)
                curveTo(6.27f, 2.2f, 1.98f, 6.59f, 1.98f, 12f)
                curveToRelative(0f, 0.14f, 0.02f, 0.28f, 0.02f, 0.42f)
                curveToRelative(0.61f, -0.26f, 1.28f, -0.42f, 1.98f, -0.42f)
                curveToRelative(0f, -3.09f, 1.73f, -5.77f, 4.3f, -7.1f)
                curveToRelative(-0.5f, 2.19f, -0.54f, 5.04f, 1.04f, 8.1f)
                curveToRelative(1.57f, 3.04f, 4.18f, 4.95f, 6.8f, 5.86f)
                arcToRelative(8f, 8f, 0f, false, true, -5.61f, 1.01f)
                curveToRelative(-0.37f, 0.7f, -0.94f, 1.27f, -1.64f, 1.64f)
                curveToRelative(0.98f, 0.32f, 2.03f, 0.5f, 3.11f, 0.5f)
                curveToRelative(3.5f, 0f, 6.58f, -1.8f, 8.37f, -4.52f)
                curveToRelative(-0.17f, 0.01f, -0.37f, 0.02f, -0.57f, 0.02f)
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
