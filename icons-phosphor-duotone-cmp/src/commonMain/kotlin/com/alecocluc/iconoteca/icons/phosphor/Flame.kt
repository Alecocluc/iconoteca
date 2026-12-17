package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Flame: ImageVector
    get() {
        if (_Flame != null) {
            return _Flame!!
        }
        _Flame = ImageVector.Builder(
            name = "Flame",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 144f)
                arcTo(80f, 80f, 0f, false, true, 130.06f, 224f)
                arcTo(40f, 40f, 0f, false, false, 168f, 184f)
                curveToRelative(0f, -40f, -40f, -64f, -40f, -64f)
                reflectiveCurveToRelative(-40f, 24f, -40f, 64f)
                arcTo(40f, 40f, 0f, false, false, 125.94f, 224f)
                arcTo(80f, 80f, 0f, false, true, 48f, 144f)
                curveToRelative(0f, -72f, 80f, -120f, 80f, -120f)
                reflectiveCurveTo(208f, 72f, 208f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(173.79f, 51.48f)
                arcToRelative(221.25f, 221.25f, 0f, false, false, -41.67f, -34.34f)
                arcToRelative(8f, 8f, 0f, false, false, -8.24f, 0f)
                arcTo(221.25f, 221.25f, 0f, false, false, 82.21f, 51.48f)
                curveTo(54.59f, 80.48f, 40f, 112.47f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 112.47f, 201.41f, 80.48f, 173.79f, 51.48f)
                close()
                moveTo(96f, 184f)
                curveToRelative(0f, -27.67f, 22.53f, -47.28f, 32f, -54.3f)
                curveToRelative(9.48f, 7f, 32f, 26.63f, 32f, 54.3f)
                arcToRelative(32f, 32f, 0f, false, true, -64f, 0f)
                close()
                moveToRelative(77.27f, 15.93f)
                arcTo(47.8f, 47.8f, 0f, false, false, 176f, 184f)
                curveToRelative(0f, -44f, -42.09f, -69.79f, -43.88f, -70.86f)
                arcToRelative(8f, 8f, 0f, false, false, -8.24f, 0f)
                curveTo(122.09f, 114.21f, 80f, 140f, 80f, 184f)
                arcToRelative(47.8f, 47.8f, 0f, false, false, 2.73f, 15.93f)
                arcTo(71.88f, 71.88f, 0f, false, true, 56f, 144f)
                curveToRelative(0f, -34.41f, 20.4f, -63.15f, 37.52f, -81.19f)
                arcTo(216.21f, 216.21f, 0f, false, true, 128f, 33.54f)
                arcToRelative(215.77f, 215.77f, 0f, false, true, 34.48f, 29.27f)
                curveTo(193.49f, 95.5f, 200f, 125f, 200f, 144f)
                arcTo(71.88f, 71.88f, 0f, false, true, 173.27f, 199.93f)
                close()
            }
        }.build()
        return _Flame!!
    }

@Suppress("ObjectPropertyName")
private var _Flame: ImageVector? = null
