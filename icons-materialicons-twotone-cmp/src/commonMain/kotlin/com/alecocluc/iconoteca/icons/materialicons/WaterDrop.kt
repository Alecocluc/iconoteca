package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.WaterDrop: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4.67f)
                curveToRelative(-4.05f, 3.7f, -6f, 6.79f, -6f, 9.14f)
                curveToRelative(0f, 3.63f, 2.65f, 6.2f, 6f, 6.2f)
                reflectiveCurveToRelative(6f, -2.57f, 6f, -6.2f)
                curveToRelative(0f, -2.35f, -1.95f, -5.45f, -6f, -9.14f)
                close()
                moveToRelative(0.28f, 14.32f)
                curveToRelative(-2.13f, 0.13f, -4.62f, -1.09f, -5.19f, -4.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.48f, -0.25f)
                curveToRelative(0.41f, 2.23f, 2.28f, 2.98f, 3.64f, 2.87f)
                curveToRelative(0.43f, -0.02f, 0.79f, 0.32f, 0.79f, 0.75f)
                curveToRelative(0f, 0.4f, -0.32f, 0.73f, -0.72f, 0.75f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveToRelative(-5.33f, 4.55f, -8f, 8.48f, -8f, 11.8f)
                curveToRelative(0f, 4.98f, 3.8f, 8.2f, 8f, 8.2f)
                reflectiveCurveToRelative(8f, -3.22f, 8f, -8.2f)
                curveToRelative(0f, -3.32f, -2.67f, -7.25f, -8f, -11.8f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-3.35f, 0f, -6f, -2.57f, -6f, -6.2f)
                curveToRelative(0f, -2.34f, 1.95f, -5.44f, 6f, -9.14f)
                curveToRelative(4.05f, 3.7f, 6f, 6.79f, 6f, 9.14f)
                curveToRelative(0f, 3.63f, -2.65f, 6.2f, -6f, 6.2f)
                close()
                moveToRelative(-4.17f, -6f)
                curveToRelative(0.37f, 0f, 0.67f, 0.26f, 0.74f, 0.62f)
                curveToRelative(0.41f, 2.22f, 2.28f, 2.98f, 3.64f, 2.87f)
                curveToRelative(0.43f, -0.02f, 0.79f, 0.32f, 0.79f, 0.75f)
                curveToRelative(0f, 0.4f, -0.32f, 0.73f, -0.72f, 0.75f)
                curveToRelative(-2.13f, 0.13f, -4.62f, -1.09f, -5.19f, -4.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.74f, -0.87f)
                close()
            }
        }.build()
        return _WaterDrop!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDrop: ImageVector? = null
