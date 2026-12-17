package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PanoramaPhotosphereSelect: ImageVector
    get() {
        if (_PanoramaPhotosphereSelect != null) {
            return _PanoramaPhotosphereSelect!!
        }
        _PanoramaPhotosphereSelect = ImageVector.Builder(
            name = "PanoramaPhotosphereSelect",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 8.84f)
                curveToRelative(-0.54f, -0.43f, -1.23f, -0.81f, -1.99f, -1.15f)
                curveTo(19.4f, 4.33f, 15.98f, 2f, 12f, 2f)
                curveTo(8.02f, 2f, 4.6f, 4.33f, 2.99f, 7.68f)
                curveToRelative(-0.76f, 0.35f, -1.45f, 0.72f, -1.99f, 1.16f)
                verticalLineToRelative(6.33f)
                curveToRelative(0.54f, 0.43f, 1.23f, 0.81f, 1.99f, 1.15f)
                curveTo(4.6f, 19.67f, 8.02f, 22f, 12f, 22f)
                curveToRelative(3.98f, 0f, 7.4f, -2.33f, 9.01f, -5.68f)
                curveToRelative(0.76f, -0.34f, 1.45f, -0.72f, 1.99f, -1.15f)
                verticalLineTo(8.84f)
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
            }
        }.build()
        return _PanoramaPhotosphereSelect!!
    }

@Suppress("ObjectPropertyName")
private var _PanoramaPhotosphereSelect: ImageVector? = null
