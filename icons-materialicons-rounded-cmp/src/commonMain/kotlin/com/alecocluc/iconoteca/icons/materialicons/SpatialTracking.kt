package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SpatialTracking: ImageVector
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
                moveTo(6f, 9f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, -8f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.39f, 15.56f)
                curveTo(14.71f, 14.7f, 12.53f, 14f, 10f, 14f)
                reflectiveCurveToRelative(-4.71f, 0.7f, -6.39f, 1.56f)
                arcTo(2.97f, 2.97f, 0f, false, false, 2f, 18.22f)
                verticalLineTo(21f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveToRelative(3f, -13.8f)
                curveToRelative(-0.43f, -0.43f, -1.14f, -0.39f, -1.51f, 0.09f)
                curveToRelative(-1.5f, 1.93f, -3.35f, 6.72f, 0f, 11.03f)
                curveToRelative(0.37f, 0.48f, 1.08f, 0.52f, 1.5f, 0.09f)
                curveToRelative(0.35f, -0.35f, 0.39f, -0.91f, 0.09f, -1.3f)
                curveToRelative(-1.17f, -1.5f, -2.64f, -5.23f, 0f, -8.61f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -0.08f, -1.3f)
                close()
                moveToRelative(3.01f, 4.1f)
                curveToRelative(0.23f, -0.4f, 0.19f, -0.9f, -0.14f, -1.22f)
                curveToRelative(-0.47f, -0.48f, -1.26f, -0.37f, -1.59f, 0.21f)
                curveToRelative(-1.15f, 2f, -0.57f, 4.03f, 0.01f, 5.04f)
                curveToRelative(0.33f, 0.57f, 1.11f, 0.67f, 1.58f, 0.21f)
                curveToRelative(0.33f, -0.33f, 0.36f, -0.84f, 0.13f, -1.25f)
                curveToRelative(-0.25f, -0.44f, -0.74f, -1.69f, 0.01f, -2.99f)
                close()
            }
        }.build()
        return _SpatialTracking!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialTracking: ImageVector? = null
