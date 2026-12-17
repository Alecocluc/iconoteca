package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SpatialAudioOff: ImageVector
    get() {
        if (_SpatialAudioOff != null) {
            return _SpatialAudioOff!!
        }
        _SpatialAudioOff = ImageVector.Builder(
            name = "SpatialAudioOff",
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
                verticalLineTo(19f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-0.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveToRelative(4.72f, -13.71f)
                arcToRelative(0.997f, 0.997f, 0f, false, false, -1.5f, -0.09f)
                curveToRelative(-0.35f, 0.35f, -0.39f, 0.91f, -0.09f, 1.3f)
                curveToRelative(1.17f, 1.5f, 2.64f, 5.23f, 0f, 8.61f)
                curveToRelative(-0.3f, 0.39f, -0.26f, 0.95f, 0.09f, 1.3f)
                curveToRelative(0.43f, 0.43f, 1.13f, 0.38f, 1.5f, -0.09f)
                curveToRelative(1.5f, -1.93f, 3.35f, -6.72f, 0f, -11.03f)
                close()
                moveToRelative(-2.8f, 2.99f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.58f, -0.21f)
                curveToRelative(-0.33f, 0.33f, -0.36f, 0.84f, -0.13f, 1.25f)
                curveToRelative(0.25f, 0.44f, 0.74f, 1.69f, -0.01f, 2.99f)
                curveToRelative(-0.23f, 0.4f, -0.19f, 0.9f, 0.14f, 1.22f)
                curveToRelative(0.47f, 0.47f, 1.25f, 0.35f, 1.58f, -0.22f)
                curveToRelative(1.16f, -1.99f, 0.58f, -4.02f, 0f, -5.03f)
                close()
            }
        }.build()
        return _SpatialAudioOff!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialAudioOff: ImageVector? = null
