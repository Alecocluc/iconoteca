package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUpLeft: ImageVector
    get() {
        if (_ArrowUpLeft != null) {
            return _ArrowUpLeft!!
        }
        _ArrowUpLeft = ImageVector.Builder(
            name = "ArrowUpLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 64f)
                lineTo(64f, 168f)
                verticalLineTo(64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.66f, 186.34f)
                lineTo(127.31f, 116f)
                lineToRelative(46.35f, -46.34f)
                arcTo(8f, 8f, 0f, false, false, 168f, 56f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineTo(116f, 127.31f)
                lineToRelative(70.34f, 70.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(72f, 72f)
                horizontalLineToRelative(76.69f)
                lineToRelative(-38.34f, 38.34f)
                horizontalLineToRelative(0f)
                lineTo(72f, 148.69f)
                close()
            }
        }.build()
        return _ArrowUpLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpLeft: ImageVector? = null
