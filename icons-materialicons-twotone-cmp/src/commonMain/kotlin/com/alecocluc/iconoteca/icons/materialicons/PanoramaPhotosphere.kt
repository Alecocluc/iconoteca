package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PanoramaPhotosphere: ImageVector
    get() {
        if (_PanoramaPhotosphere != null) {
            return _PanoramaPhotosphere!!
        }
        _PanoramaPhotosphere = ImageVector.Builder(
            name = "PanoramaPhotosphere",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 9.91f)
                verticalLineToRelative(4.18f)
                curveTo(5.19f, 15.3f, 8.47f, 16f, 12f, 16f)
                curveToRelative(3.53f, 0f, 6.81f, -0.69f, 9f, -1.91f)
                verticalLineTo(9.91f)
                curveTo(18.81f, 8.7f, 15.53f, 8f, 12f, 8f)
                curveToRelative(-3.53f, 0f, -6.8f, 0.69f, -9f, 1.91f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.95f, 8.15f)
                curveToRelative(-0.29f, -0.16f, -0.61f, -0.31f, -0.93f, -0.46f)
                curveTo(19.4f, 4.33f, 15.98f, 2f, 12f, 2f)
                curveTo(8.02f, 2f, 4.6f, 4.33f, 2.99f, 7.68f)
                curveToRelative(-0.33f, 0.15f, -0.64f, 0.3f, -0.93f, 0.46f)
                curveTo(1.41f, 8.5f, 1f, 9.17f, 1f, 9.91f)
                verticalLineToRelative(4.18f)
                curveToRelative(0f, 0.74f, 0.41f, 1.41f, 1.05f, 1.77f)
                curveToRelative(0.29f, 0.16f, 0.61f, 0.31f, 0.93f, 0.46f)
                curveTo(4.6f, 19.67f, 8.02f, 22f, 12f, 22f)
                curveToRelative(3.98f, 0f, 7.4f, -2.33f, 9.01f, -5.68f)
                curveToRelative(0.33f, -0.15f, 0.64f, -0.3f, 0.93f, -0.46f)
                curveToRelative(0.65f, -0.36f, 1.06f, -1.03f, 1.06f, -1.77f)
                verticalLineTo(9.91f)
                curveToRelative(0f, -0.74f, -0.41f, -1.41f, -1.05f, -1.76f)
                close()
                moveTo(12f, 4f)
                curveToRelative(2.37f, 0f, 4.49f, 1.04f, 5.95f, 2.68f)
                curveTo(16.17f, 6.25f, 14.15f, 6f, 12f, 6f)
                curveToRelative(-2.15f, 0f, -4.17f, 0.25f, -5.95f, 0.68f)
                arcTo(7.943f, 7.943f, 0f, false, true, 12f, 4f)
                close()
                moveToRelative(0f, 16f)
                curveToRelative(-2.37f, 0f, -4.49f, -1.04f, -5.95f, -2.68f)
                curveToRelative(1.78f, 0.43f, 3.8f, 0.68f, 5.95f, 0.68f)
                reflectiveCurveToRelative(4.17f, -0.25f, 5.95f, -0.68f)
                arcTo(7.943f, 7.943f, 0f, false, true, 12f, 20f)
                close()
                moveToRelative(9f, -10.09f)
                verticalLineToRelative(4.18f)
                curveTo(18.81f, 15.31f, 15.53f, 16f, 12f, 16f)
                curveToRelative(-3.53f, 0f, -6.81f, -0.7f, -9f, -1.91f)
                verticalLineTo(9.91f)
                curveTo(5.2f, 8.69f, 8.47f, 8f, 12f, 8f)
                curveToRelative(3.53f, 0f, 6.81f, 0.7f, 9f, 1.91f)
                close()
            }
        }.build()
        return _PanoramaPhotosphere!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaPhotosphere: ImageVector? = null
