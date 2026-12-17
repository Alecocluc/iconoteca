package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Storm: ImageVector
    get() {
        if (_Storm != null) {
            return _Storm!!
        }
        _Storm = ImageVector.Builder(
            name = "Storm",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(10f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(17.2f, 9f)
                curveTo(15.54f, 6.13f, 11.86f, 5.15f, 9f, 6.8f)
                curveToRelative(-2.67f, 1.54f, -3.7f, 4.84f, -2.5f, 7.6f)
                curveToRelative(0.09f, 0.2f, 0.19f, 0.4f, 0.3f, 0.6f)
                arcToRelative(6.012f, 6.012f, 0f, false, false, 8.2f, 2.2f)
                curveToRelative(2.67f, -1.54f, 3.7f, -4.84f, 2.5f, -7.6f)
                curveToRelative(-0.09f, -0.2f, -0.19f, -0.4f, -0.3f, -0.6f)
                close()
                moveTo(12f, 16f)
                curveToRelative(-2.21f, 0f, -4f, -1.79f, -4f, -4f)
                reflectiveCurveToRelative(1.79f, -4f, 4f, -4f)
                reflectiveCurveToRelative(4f, 1.79f, 4f, 4f)
                reflectiveCurveToRelative(-1.79f, 4f, -4f, 4f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18.93f, 8f)
                curveTo(16.72f, 4.18f, 11.82f, 2.87f, 8f, 5.07f)
                curveToRelative(-1.41f, 0.82f, -2.48f, 2f, -3.16f, 3.37f)
                curveToRelative(-0.13f, -2.2f, 0.22f, -4.4f, 1.02f, -6.44f)
                horizontalLineTo(3.74f)
                curveTo(2.2f, 6.49f, 2.52f, 11.58f, 5.07f, 16f)
                arcToRelative(7.96f, 7.96f, 0f, false, false, 4.86f, 3.72f)
                curveToRelative(1.98f, 0.53f, 4.16f, 0.31f, 6.07f, -0.79f)
                curveToRelative(1.41f, -0.82f, 2.48f, -2f, 3.16f, -3.37f)
                curveToRelative(0.13f, 2.2f, -0.21f, 4.4f, -1.01f, 6.44f)
                horizontalLineToRelative(2.11f)
                curveToRelative(1.53f, -4.49f, 1.22f, -9.58f, -1.33f, -14f)
                close()
                moveTo(15f, 17.2f)
                arcTo(6.012f, 6.012f, 0f, false, true, 6.8f, 15f)
                curveToRelative(-0.11f, -0.2f, -0.21f, -0.4f, -0.3f, -0.6f)
                curveToRelative(-1.2f, -2.76f, -0.17f, -6.06f, 2.5f, -7.6f)
                curveToRelative(2.86f, -1.65f, 6.54f, -0.67f, 8.2f, 2.2f)
                curveToRelative(0.11f, 0.2f, 0.21f, 0.4f, 0.3f, 0.6f)
                curveToRelative(1.2f, 2.76f, 0.17f, 6.06f, -2.5f, 7.6f)
                close()
            }
        }.build()
        return _Storm!!
    }

@Suppress("ObjectPropertyName")
private var _Storm: ImageVector? = null
