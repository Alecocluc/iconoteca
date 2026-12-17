package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DropHalf: ImageVector
    get() {
        if (_DropHalf != null) {
            return _DropHalf!!
        }
        _DropHalf = ImageVector.Builder(
            name = "DropHalf",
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
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                verticalLineTo(16f)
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
                moveTo(56f, 144f)
                curveToRelative(0f, -50f, 42.26f, -92.71f, 64f, -111.4f)
                verticalLineTo(215.54f)
                arcTo(72.08f, 72.08f, 0f, false, true, 56f, 144f)
                close()
                moveToRelative(80f, 71.54f)
                verticalLineTo(32.6f)
                curveTo(157.74f, 51.29f, 200f, 94f, 200f, 144f)
                arcTo(72.08f, 72.08f, 0f, false, true, 136f, 215.54f)
                close()
            }
        }.build()
        return _DropHalf!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalf: ImageVector? = null
