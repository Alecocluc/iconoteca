package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsInSimple: ImageVector
    get() {
        if (_ArrowsInSimple != null) {
            return _ArrowsInSimple!!
        }
        _ArrowsInSimple = ImageVector.Builder(
            name = "ArrowsInSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 50.83f)
                lineTo(153.66f, 108f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(38.34f)
                lineToRelative(57.17f, -57.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                close()
                moveTo(112f, 140f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(38.34f)
                lineTo(45.17f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(108f, 153.66f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(144f)
                arcTo(4f, 4f, 0f, false, false, 112f, 140f)
                close()
            }
        }.build()
        return _ArrowsInSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInSimple: ImageVector? = null
