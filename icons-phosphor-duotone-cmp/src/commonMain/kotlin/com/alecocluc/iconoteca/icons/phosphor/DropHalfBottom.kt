package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DropHalfBottom: ImageVector
    get() {
        if (_DropHalfBottom != null) {
            return _DropHalfBottom!!
        }
        _DropHalfBottom = ImageVector.Builder(
            name = "DropHalfBottom",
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
                arcToRelative(100.8f, 100.8f, 0f, false, true, 1.3f, -16f)
                horizontalLineTo(206.7f)
                arcTo(100.8f, 100.8f, 0f, false, true, 208f, 144f)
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
                moveTo(128f, 26f)
                curveToRelative(14.16f, 11.1f, 56.86f, 47.74f, 68.84f, 94f)
                horizontalLineTo(59.16f)
                curveTo(71.14f, 73.76f, 113.84f, 37.12f, 128f, 26f)
                close()
                moveToRelative(0f, 190f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                quadToRelative(0f, -4f, 0.36f, -8f)
                horizontalLineTo(199.64f)
                quadToRelative(0.36f, 4f, 0.36f, 8f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _DropHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalfBottom: ImageVector? = null
