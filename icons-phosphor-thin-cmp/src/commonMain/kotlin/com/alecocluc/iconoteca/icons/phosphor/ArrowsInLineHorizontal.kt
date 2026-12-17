package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsInLineHorizontal: ImageVector
    get() {
        if (_ArrowsInLineHorizontal != null) {
            return _ArrowsInLineHorizontal!!
        }
        _ArrowsInLineHorizontal = ImageVector.Builder(
            name = "ArrowsInLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 40f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(66.83f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(86.34f, 124f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(86.34f)
                lineTo(61.17f, 157.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -5.66f)
                close()
                moveTo(240f, 124f)
                horizontalLineTo(169.66f)
                lineToRelative(25.17f, -25.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(169.66f, 132f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ArrowsInLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineHorizontal: ImageVector? = null
