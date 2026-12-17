package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SpatialTracking: ImageVector
    get() {
        if (_SpatialTracking != null) {
            return _SpatialTracking!!
        }
        _SpatialTracking = ImageVector.Builder(
            name = "SpatialTracking",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 13f)
                curveToRelative(2.21f, 0f, 4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                reflectiveCurveToRelative(-4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                close()
                moveToRelative(0f, -6f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                close()
                moveToRelative(6.39f, 8.56f)
                curveTo(14.71f, 14.7f, 12.53f, 14f, 10f, 14f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 2f, 18.22f)
                verticalLineTo(21f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(16f, 19f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -0.38f, 0.2f, -0.72f, 0.52f, -0.88f)
                curveTo(5.71f, 16.73f, 7.63f, 16f, 10f, 16f)
                curveToRelative(2.37f, 0f, 4.29f, 0.73f, 5.48f, 1.34f)
                curveToRelative(0.32f, 0.16f, 0.52f, 0.5f, 0.52f, 0.88f)
                verticalLineTo(19f)
                close()
                moveToRelative(4.05f, -16.59f)
                lineTo(18.64f, 1f)
                curveToRelative(-3.51f, 3.51f, -3.51f, 9.21f, 0f, 12.73f)
                lineToRelative(1.41f, -1.41f)
                curveToRelative(-2.73f, -2.74f, -2.73f, -7.18f, 0f, -9.91f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(22.88f, 5.24f)
                lineToRelative(-1.41f, -1.41f)
                arcToRelative(5.003f, 5.003f, 0f, false, false, 0f, 7.07f)
                lineToRelative(1.41f, -1.41f)
                arcToRelative(3.012f, 3.012f, 0f, false, true, 0f, -4.25f)
                close()
            }
        }.build()
        return _SpatialTracking!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialTracking: ImageVector? = null
