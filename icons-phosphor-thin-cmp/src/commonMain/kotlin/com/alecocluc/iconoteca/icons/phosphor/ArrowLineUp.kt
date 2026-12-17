package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineUp: ImageVector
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
                moveTo(202.83f, 141.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(132f, 81.66f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(81.66f)
                lineTo(58.83f, 146.83f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineToRelative(72f, -72f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                close()
                moveTo(216f, 36f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ArrowLineUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineUp: ImageVector? = null
