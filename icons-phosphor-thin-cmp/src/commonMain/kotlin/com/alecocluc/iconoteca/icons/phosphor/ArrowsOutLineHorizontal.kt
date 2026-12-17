package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsOutLineHorizontal: ImageVector
    get() {
        if (_ArrowsOutLineHorizontal != null) {
            return _ArrowsOutLineHorizontal!!
        }
        _ArrowsOutLineHorizontal = ImageVector.Builder(
            name = "ArrowsOutLineHorizontal",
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
                moveTo(96f, 124f)
                horizontalLineTo(25.66f)
                lineTo(50.83f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.66f)
                lineToRelative(32f, 32f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(25.66f, 132f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(146.83f, 1.17f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(230.34f, 124f)
                horizontalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(70.34f)
                lineToRelative(-25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(4f, 4f, 0f, false, false, 242.83f, 125.17f)
                close()
            }
        }.build()
        return _ArrowsOutLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineHorizontal: ImageVector? = null
