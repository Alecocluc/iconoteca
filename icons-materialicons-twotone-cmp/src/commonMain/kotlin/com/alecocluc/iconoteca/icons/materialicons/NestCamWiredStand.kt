package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.NestCamWiredStand: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 17f)
                curveToRelative(-1.65f, 0f, -3f, 1.35f, -3f, 3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.65f, -1.35f, -3f, -3f, -3f)
                close()
                moveToRelative(4f, -14f)
                lineToRelative(-4.08f, 0.41f)
                curveTo(9.69f, 3.64f, 8f, 5.5f, 8f, 7.75f)
                reflectiveCurveToRelative(1.69f, 4.11f, 3.92f, 4.34f)
                lineToRelative(4.11f, 0.42f)
                lineTo(16f, 3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 1f)
                curveToRelative(-0.15f, 0f, 0.11f, -0.02f, -4.28f, 0.42f)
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
                curveToRelative(0.04f, 0f, 0.09f, 0.01f, 0.13f, 0.01f)
                curveToRelative(1.09f, 0f, 2f, -0.89f, 2f, -2f)
                verticalLineTo(3f)
                curveTo(18f, 1.89f, 17.09f, 1f, 16f, 1f)
                close()
                moveToRelative(-1f, 19f)
                verticalLineToRelative(1f)
                horizontalLineTo(9f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -1.65f, 1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                close()
                moveToRelative(-3.08f, -7.91f)
                curveTo(9.69f, 11.86f, 8f, 10f, 8f, 7.75f)
                reflectiveCurveToRelative(1.69f, -4.11f, 3.92f, -4.34f)
                lineTo(16f, 3f)
                lineToRelative(0.03f, 9.5f)
                lineToRelative(-4.11f, -0.41f)
                close()
            }
        }.build()
        return _NestCamWiredStand!!
    }

@Suppress("ObjectPropertyName")
private var _NestCamWiredStand: ImageVector? = null
