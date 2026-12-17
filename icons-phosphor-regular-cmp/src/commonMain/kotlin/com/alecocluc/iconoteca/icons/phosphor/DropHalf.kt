package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.DropHalf: ImageVector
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
            ) {
                moveTo(174f, 47.75f)
                arcToRelative(254.19f, 254.19f, 0f, false, false, -41.45f, -38.3f)
                arcToRelative(8f, 8f, 0f, false, false, -9.18f, 0f)
                arcTo(254.19f, 254.19f, 0f, false, false, 82f, 47.75f)
                curveTo(54.51f, 79.32f, 40f, 112.6f, 40f, 144f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveTo(216f, 112.6f, 201.49f, 79.32f, 174f, 47.75f)
                close()
                moveTo(200f, 144f)
                arcToRelative(70.57f, 70.57f, 0f, false, true, -0.46f, 8f)
                horizontalLineTo(136f)
                verticalLineTo(136f)
                horizontalLineToRelative(63.64f)
                quadTo(200f, 140f, 200f, 144f)
                close()
                moveTo(183.39f, 88f)
                horizontalLineTo(136f)
                verticalLineTo(72f)
                horizontalLineToRelative(36.89f)
                arcTo(175.85f, 175.85f, 0f, false, true, 183.39f, 88f)
                close()
                moveTo(136f, 200f)
                horizontalLineToRelative(37.19f)
                arcTo(71.67f, 71.67f, 0f, false, true, 136f, 215.54f)
                close()
                moveToRelative(0f, -16f)
                verticalLineTo(168f)
                horizontalLineToRelative(59.87f)
                arcToRelative(72f, 72f, 0f, false, true, -8f, 16f)
                close()
                moveToRelative(0f, -64f)
                verticalLineTo(104f)
                horizontalLineToRelative(55.39f)
                arcToRelative(116.84f, 116.84f, 0f, false, true, 5.45f, 16f)
                close()
                moveToRelative(23.89f, -64f)
                horizontalLineTo(136f)
                verticalLineTo(32.6f)
                arcTo(257.22f, 257.22f, 0f, false, true, 159.89f, 56f)
                close()
                moveTo(56f, 144f)
                curveToRelative(0f, -50f, 42.26f, -92.71f, 64f, -111.4f)
                verticalLineTo(215.54f)
                arcTo(72.08f, 72.08f, 0f, false, true, 56f, 144f)
                close()
            }
        }.build()
        return _DropHalf!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalf: ImageVector? = null
