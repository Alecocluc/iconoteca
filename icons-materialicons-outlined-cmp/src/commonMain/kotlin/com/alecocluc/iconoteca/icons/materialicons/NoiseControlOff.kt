package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NoiseControlOff: ImageVector
    get() {
        if (_NoiseControlOff != null) {
            return _NoiseControlOff!!
        }
        _NoiseControlOff = ImageVector.Builder(
            name = "NoiseControlOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                curveToRelative(1.44f, 0f, 2.79f, 0.38f, 3.95f, 1.05f)
                lineTo(17.4f, 3.6f)
                curveTo(15.85f, 2.59f, 13.99f, 2f, 12f, 2f)
                reflectiveCurveToRelative(-3.85f, 0.59f, -5.41f, 1.59f)
                lineToRelative(1.45f, 1.45f)
                arcTo(8.034f, 8.034f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(8f, 8f)
                curveToRelative(0f, 1.44f, -0.38f, 2.79f, -1.05f, 3.95f)
                lineToRelative(1.45f, 1.45f)
                curveToRelative(1.01f, -1.55f, 1.6f, -3.41f, 1.6f, -5.4f)
                reflectiveCurveToRelative(-0.59f, -3.85f, -1.59f, -5.41f)
                lineToRelative(-1.45f, 1.45f)
                arcTo(8.034f, 8.034f, 0f, false, true, 20f, 12f)
                close()
                moveToRelative(-8f, 8f)
                curveToRelative(-1.44f, 0f, -2.79f, -0.38f, -3.95f, -1.05f)
                lineTo(6.6f, 20.4f)
                curveTo(8.15f, 21.41f, 10.01f, 22f, 12f, 22f)
                reflectiveCurveToRelative(3.85f, -0.59f, 5.41f, -1.59f)
                lineToRelative(-1.45f, -1.45f)
                arcTo(8.034f, 8.034f, 0f, false, true, 12f, 20f)
                close()
                moveToRelative(-8f, -8f)
                curveToRelative(0f, -1.44f, 0.38f, -2.79f, 1.05f, -3.95f)
                lineTo(3.59f, 6.59f)
                curveTo(2.59f, 8.15f, 2f, 10.01f, 2f, 12f)
                reflectiveCurveToRelative(0.59f, 3.85f, 1.59f, 5.41f)
                lineToRelative(1.45f, -1.45f)
                arcTo(8.034f, 8.034f, 0f, false, true, 4f, 12f)
                close()
                moveToRelative(7.5f, -6f)
                curveTo(9.02f, 6f, 7f, 8.02f, 7f, 10.5f)
                curveToRelative(0f, 1.22f, 0.49f, 2.41f, 1.35f, 3.27f)
                lineToRelative(1.36f, 1.36f)
                curveToRelative(0.17f, 0.17f, 0.31f, 0.44f, 0.44f, 0.82f)
                arcTo(3.013f, 3.013f, 0f, false, false, 13f, 18f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.003f, 1.003f, 0f, false, true, -1.95f, 0.32f)
                curveToRelative(-0.15f, -0.44f, -0.4f, -1.08f, -0.93f, -1.61f)
                lineToRelative(-1.36f, -1.36f)
                curveTo(9.28f, 11.87f, 9f, 11.19f, 9f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 4.95f, -0.5f)
                horizontalLineToRelative(2.02f)
                curveToRelative(-0.25f, -2.25f, -2.16f, -4f, -4.47f, -4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _NoiseControlOff!!
    }

@Suppress("ObjectPropertyName")
private var _NoiseControlOff: ImageVector? = null
