package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.DropHalfBottom: ImageVector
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
            ) {
                moveTo(174f, 47.75f)
                arcToRelative(254.19f, 254.19f, 0f, false, false, -41.45f, -38.3f)
                arcToRelative(8f, 8f, 0f, false, false, -9.18f, 0f)
                arcTo(254.19f, 254.19f, 0f, false, false, 82f, 47.75f)
                curveTo(54.51f, 79.32f, 40f, 112.6f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 112.6f, 201.49f, 79.32f, 174f, 47.75f)
                close()
                moveTo(187.83f, 184f)
                horizontalLineTo(68.17f)
                arcToRelative(72f, 72f, 0f, false, true, -8f, -16f)
                horizontalLineTo(195.87f)
                arcTo(72f, 72f, 0f, false, true, 187.83f, 184f)
                close()
                moveTo(200f, 144f)
                arcToRelative(70.57f, 70.57f, 0f, false, true, -0.46f, 8f)
                horizontalLineTo(56.46f)
                arcToRelative(70.57f, 70.57f, 0f, false, true, -0.46f, -8f)
                quadToRelative(0f, -4f, 0.36f, -8f)
                horizontalLineTo(199.64f)
                quadTo(200f, 140f, 200f, 144f)
                close()
                moveTo(128f, 26f)
                curveToRelative(14.16f, 11.1f, 56.86f, 47.74f, 68.84f, 94f)
                horizontalLineTo(59.16f)
                curveTo(71.14f, 73.76f, 113.84f, 37.12f, 128f, 26f)
                close()
                moveTo(82.81f, 200f)
                horizontalLineToRelative(90.38f)
                arcToRelative(71.82f, 71.82f, 0f, false, true, -90.38f, 0f)
                close()
            }
        }.build()
        return _DropHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalfBottom: ImageVector? = null
