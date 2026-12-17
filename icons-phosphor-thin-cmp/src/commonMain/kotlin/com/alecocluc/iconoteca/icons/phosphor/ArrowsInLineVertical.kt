package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsInLineVertical: ImageVector
    get() {
        if (_ArrowsInLineVertical != null) {
            return _ArrowsInLineVertical!!
        }
        _ArrowsInLineVertical = ImageVector.Builder(
            name = "ArrowsInLineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
                moveTo(125.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(132f, 86.34f)
                verticalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(86.34f)
                lineTo(98.83f, 61.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                close()
                moveToRelative(5.66f, 58.34f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(124f, 169.66f)
                verticalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(169.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowsInLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineVertical: ImageVector? = null
