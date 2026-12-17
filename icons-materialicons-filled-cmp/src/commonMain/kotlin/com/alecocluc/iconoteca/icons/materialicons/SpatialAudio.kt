package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SpatialAudio: ImageVector
    get() {
        if (_SpatialAudio != null) {
            return _SpatialAudio!!
        }
        _SpatialAudio = ImageVector.Builder(
            name = "SpatialAudio",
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
                moveTo(16f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(9f, 9f, 0f, false, false, 9f, 9f)
                verticalLineTo(8f)
                curveToRelative(-3.86f, 0f, -7f, -3.14f, -7f, -7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 1f)
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                verticalLineTo(4f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                close()
            }
        }.build()
        return _SpatialAudio!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialAudio: ImageVector? = null
