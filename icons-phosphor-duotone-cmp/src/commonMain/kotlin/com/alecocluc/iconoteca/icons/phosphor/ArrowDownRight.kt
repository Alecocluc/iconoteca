package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowDownRight: ImageVector
    get() {
        if (_ArrowDownRight != null) {
            return _ArrowDownRight!!
        }
        _ArrowDownRight = ImageVector.Builder(
            name = "ArrowDownRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(192f, 88f)
                verticalLineTo(192f)
                horizontalLineTo(88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(195.06f, 80.61f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(140f, 128.69f)
                lineTo(69.66f, 58.34f)
                arcTo(8f, 8f, 0f, false, false, 58.34f, 69.66f)
                lineTo(128.69f, 140f)
                lineTo(82.34f, 186.34f)
                arcTo(8f, 8f, 0f, false, false, 88f, 200f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 195.06f, 80.61f)
                close()
                moveTo(184f, 184f)
                horizontalLineTo(107.31f)
                lineToRelative(38.34f, -38.34f)
                horizontalLineToRelative(0f)
                lineTo(184f, 107.31f)
                close()
            }
        }.build()
        return _ArrowDownRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRight: ImageVector? = null
