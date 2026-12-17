package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SpatialAudio: ImageVector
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
                moveTo(22.11f, 7.95f)
                curveToRelative(-1.89f, -0.23f, -5.57f, -1.83f, -6.09f, -6.09f)
                arcToRelative(0.976f, 0.976f, 0f, false, false, -0.98f, -0.86f)
                curveToRelative(-0.6f, 0f, -1.07f, 0.53f, -1f, 1.13f)
                curveToRelative(0.31f, 2.43f, 2.38f, 7.12f, 7.8f, 7.8f)
                curveToRelative(0.6f, 0.08f, 1.13f, -0.4f, 1.13f, -1f)
                curveToRelative(0f, -0.5f, -0.37f, -0.92f, -0.86f, -0.98f)
                close()
                moveToRelative(-0.4f, -2.12f)
                arcToRelative(1f, 1f, 0f, false, false, 1.26f, -0.97f)
                curveToRelative(0f, -0.47f, -0.34f, -0.85f, -0.79f, -0.97f)
                curveToRelative(-0.49f, -0.14f, -1.72f, -0.68f, -2.11f, -2.13f)
                curveToRelative(-0.12f, -0.44f, -0.5f, -0.76f, -0.96f, -0.76f)
                horizontalLineToRelative(-0.01f)
                curveToRelative(-0.66f, 0f, -1.14f, 0.64f, -0.96f, 1.28f)
                curveToRelative(0.6f, 2.22f, 2.44f, 3.25f, 3.57f, 3.55f)
                close()
            }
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
            }
        }.build()
        return _SpatialAudio!!
    }

@Suppress("ObjectPropertyName")
private var _SpatialAudio: ImageVector? = null
