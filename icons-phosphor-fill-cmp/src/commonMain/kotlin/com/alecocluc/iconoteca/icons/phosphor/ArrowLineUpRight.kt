package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowLineUpRight: ImageVector
    get() {
        if (_ArrowLineUpRight != null) {
            return _ArrowLineUpRight!!
        }
        _ArrowLineUpRight = ImageVector.Builder(
            name = "ArrowLineUpRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(74.34f, 173.66f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineTo(132.69f, 104f)
                lineTo(90.34f, 61.66f)
                arcTo(8f, 8f, 0f, false, true, 96f, 48f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineTo(144f, 115.31f)
                lineTo(85.66f, 173.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveTo(216f, 208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArrowLineUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpRight: ImageVector? = null
