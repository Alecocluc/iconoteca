package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUpRight: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 64f)
                verticalLineTo(168f)
                lineTo(88f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 56f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(128.69f, 116f)
                lineTo(58.34f, 186.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(140f, 127.31f)
                lineToRelative(46.34f, 46.35f)
                arcTo(8f, 8f, 0f, false, false, 200f, 168f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 192f, 56f)
                close()
                moveToRelative(-8f, 92.69f)
                lineToRelative(-38.34f, -38.34f)
                horizontalLineToRelative(0f)
                lineTo(107.31f, 72f)
                horizontalLineTo(184f)
                close()
            }
        }.build()
        return _ArrowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpRight: ImageVector? = null
