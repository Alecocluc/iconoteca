package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowLineUpRight: ImageVector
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
                moveTo(224f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 216f)
                close()
                moveTo(80f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -2.34f)
                lineTo(184f, 75.31f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(76.69f)
                lineTo(74.34f, 162.34f)
                arcTo(8f, 8f, 0f, false, false, 80f, 176f)
                close()
            }
        }.build()
        return _ArrowLineUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUpRight: ImageVector? = null
