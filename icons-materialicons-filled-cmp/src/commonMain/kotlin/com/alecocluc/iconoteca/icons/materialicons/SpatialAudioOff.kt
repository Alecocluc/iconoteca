package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SpatialAudioOff: ImageVector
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
                verticalLineTo(21f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(-2.78f)
                curveToRelative(0f, -1.12f, -0.61f, -2.15f, -1.61f, -2.66f)
                close()
                moveTo(20.36f, 1f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(7.007f, 7.007f, 0f, false, true, 0f, 9.9f)
                lineToRelative(1.41f, 1.41f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, 0f, -12.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.54f, 10.9f)
                arcToRelative(5.003f, 5.003f, 0f, false, false, 0f, -7.07f)
                lineToRelative(-1.41f, 1.41f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 4.24f)
                lineToRelative(1.41f, 1.42f)
                close()
            }
        }.build()
        return _SpatialAudioOff!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialAudioOff: ImageVector? = null
