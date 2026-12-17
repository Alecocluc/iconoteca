package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Drop: ImageVector
    get() {
        if (_Drop != null) {
            return _Drop!!
        }
        _Drop = ImageVector.Builder(
            name = "Drop",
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
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                curveToRelative(0f, -72f, 80f, -128f, 80f, -128f)
                reflectiveCurveTo(208f, 72f, 208f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(174f, 47.75f)
                arcToRelative(254.19f, 254.19f, 0f, false, false, -41.45f, -38.3f)
                arcToRelative(8f, 8f, 0f, false, false, -9.18f, 0f)
                arcTo(254.19f, 254.19f, 0f, false, false, 82f, 47.75f)
                curveTo(54.51f, 79.32f, 40f, 112.6f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 112.6f, 201.49f, 79.32f, 174f, 47.75f)
                close()
                moveTo(128f, 216f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                curveToRelative(0f, -57.23f, 55.47f, -105f, 72f, -118f)
                curveToRelative(16.53f, 13f, 72f, 60.75f, 72f, 118f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 216f)
                close()
                moveToRelative(55.89f, -62.66f)
                arcToRelative(57.6f, 57.6f, 0f, false, true, -46.56f, 46.55f)
                arcTo(8.75f, 8.75f, 0f, false, true, 136f, 200f)
                arcToRelative(8f, 8f, 0f, false, true, -1.32f, -15.89f)
                curveToRelative(16.57f, -2.79f, 30.63f, -16.85f, 33.44f, -33.45f)
                arcToRelative(8f, 8f, 0f, false, true, 15.78f, 2.68f)
                close()
            }
        }.build()
        return _Drop!!
    }

@Suppress("ObjectPropertyName")
private var _Drop: ImageVector? = null
