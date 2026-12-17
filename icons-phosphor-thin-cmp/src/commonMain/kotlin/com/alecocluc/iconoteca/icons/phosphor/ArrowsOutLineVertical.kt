package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsOutLineVertical: ImageVector
    get() {
        if (_ArrowsOutLineVertical != null) {
            return _ArrowsOutLineVertical!!
        }
        _ArrowsOutLineVertical = ImageVector.Builder(
            name = "ArrowsOutLineVertical",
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
                moveTo(98.83f, 50.83f)
                lineTo(124f, 25.66f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(25.66f)
                lineToRelative(25.17f, 25.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                close()
                moveToRelative(58.34f, 154.34f)
                lineTo(132f, 230.34f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(70.34f)
                lineTo(98.83f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(32f, 32f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ArrowsOutLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineVertical: ImageVector? = null
