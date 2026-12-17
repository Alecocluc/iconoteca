package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowLineUp: ImageVector
    get() {
        if (_ArrowLineUp != null) {
            return _ArrowLineUp!!
        }
        _ArrowLineUp = ImageVector.Builder(
            name = "ArrowLineUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205.66f, 138.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(136f, 91.31f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(91.31f)
                lineTo(61.66f, 149.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(72f, -72f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                close()
                moveTo(216f, 32f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArrowLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUp: ImageVector? = null
