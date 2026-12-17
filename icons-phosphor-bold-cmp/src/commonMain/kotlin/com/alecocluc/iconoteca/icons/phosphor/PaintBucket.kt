package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PaintBucket: ImageVector
    get() {
        if (_PaintBucket != null) {
            return _PaintBucket!!
        }
        _PaintBucket = ImageVector.Builder(
            name = "PaintBucket",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.5f, 162.63f)
                arcToRelative(12f, 12f, 0f, false, false, -15f, 0f)
                curveTo(214f, 164.64f, 192f, 183f, 192f, 208f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                curveTo(256f, 183f, 234f, 164.64f, 231.5f, 162.63f)
                close()
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                curveToRelative(0f, -6.8f, 3.91f, -13.64f, 8f, -18.83f)
                curveToRelative(4.07f, 5.17f, 8f, 12f, 8f, 18.83f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
                moveToRelative(8.49f, -101f)
                lineTo(125f, 7.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(70.25f, 45.29f)
                lineTo(48.48f, 23.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(53.28f, 62.26f)
                lineTo(12.2f, 103.34f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, 39.6f)
                lineTo(97.06f, 227.8f)
                arcToRelative(28f, 28f, 0f, false, false, 39.6f, 0f)
                lineTo(232.49f, 132f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 115f)
                close()
                moveToRelative(-112.8f, 95.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(29.17f, 126f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineTo(70.25f, 79.23f)
                lineToRelative(21.27f, 21.26f)
                arcToRelative(36f, 36f, 0f, true, false, 17f, -17f)
                lineTo(87.23f, 62.26f)
                lineTo(116.52f, 33f)
                lineTo(207f, 123.48f)
                close()
                moveTo(124f, 104f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 124f, 104f)
                close()
            }
        }.build()
        return _PaintBucket!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBucket: ImageVector? = null
