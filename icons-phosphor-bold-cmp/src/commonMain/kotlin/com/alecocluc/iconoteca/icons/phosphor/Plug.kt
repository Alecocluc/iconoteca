package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Plug: ImageVector
    get() {
        if (_Plug != null) {
            return _Plug!!
        }
        _Plug = ImageVector.Builder(
            name = "Plug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240.49f, 63.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(192f, 95f)
                lineTo(161f, 64f)
                lineToRelative(31.52f, -31.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(144f, 47f)
                lineTo(120.49f, 23.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineTo(107f, 44f)
                lineTo(56.89f, 94.14f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, 62.23f)
                lineToRelative(12.88f, 12.88f)
                lineTo(23.51f, 215.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(46.26f, -46.26f)
                lineToRelative(12.88f, 12.88f)
                arcToRelative(44f, 44f, 0f, false, false, 62.23f, 0f)
                lineTo(212f, 149f)
                lineToRelative(3.51f, 3.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(209f, 112f)
                lineToRelative(31.52f, -31.51f)
                arcTo(12f, 12f, 0f, false, false, 240.49f, 63.51f)
                close()
                moveToRelative(-95.6f, 118.63f)
                arcToRelative(20f, 20f, 0f, false, true, -28.29f, 0f)
                lineTo(73.86f, 139.4f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -28.29f)
                lineTo(124f, 61f)
                lineToRelative(71f, 71f)
                close()
            }
        }.build()
        return _Plug!!
    }

@Suppress("ObjectPropertyName")
private var _Plug: ImageVector? = null
