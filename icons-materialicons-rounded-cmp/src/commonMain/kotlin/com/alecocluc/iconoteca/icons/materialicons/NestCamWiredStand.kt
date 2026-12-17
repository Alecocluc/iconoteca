package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.NestCamWiredStand: ImageVector
    get() {
        if (_NestCamWiredStand != null) {
            return _NestCamWiredStand!!
        }
        _NestCamWiredStand = ImageVector.Builder(
            name = "NestCamWiredStand",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.83f, 1.01f)
                lineToRelative(-4.11f, 0.42f)
                curveTo(8.47f, 1.75f, 6f, 4.48f, 6f, 7.75f)
                reflectiveCurveToRelative(2.47f, 6f, 5.72f, 6.33f)
                lineToRelative(1.9f, 0.19f)
                lineToRelative(-0.56f, 0.85f)
                curveToRelative(-0.35f, -0.08f, -0.7f, -0.12f, -1.06f, -0.12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                verticalLineToRelative(2f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(8f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -1.67f, -0.83f, -3.15f, -2.09f, -4.06f)
                lineToRelative(0.97f, -1.45f)
                curveToRelative(1.14f, 0.07f, 2.12f, -0.83f, 2.12f, -1.99f)
                verticalLineTo(3f)
                curveToRelative(0f, -1.17f, -1f, -2.09f, -2.17f, -1.99f)
                close()
            }
        }.build()
        return _NestCamWiredStand!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamWiredStand: ImageVector? = null
