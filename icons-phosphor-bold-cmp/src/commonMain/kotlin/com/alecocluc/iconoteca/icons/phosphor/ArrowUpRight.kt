package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowUpRight: ImageVector
    get() {
        if (_ArrowUpRight != null) {
            return _ArrowUpRight!!
        }
        _ArrowUpRight = ImageVector.Builder(
            name = "ArrowUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 64f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(93f)
                lineTo(72.49f, 200.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(163f, 76f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(192f)
                arcTo(12f, 12f, 0f, false, true, 204f, 64f)
                close()
            }
        }.build()
        return _ArrowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight: ImageVector? = null
