package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SquareSplitHorizontal: ImageVector
    get() {
        if (_SquareSplitHorizontal != null) {
            return _SquareSplitHorizontal!!
        }
        _SquareSplitHorizontal = ImageVector.Builder(
            name = "SquareSplitHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 44f)
                verticalLineTo(212f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 56f, 40f)
                horizontalLineToRelative(60f)
                arcTo(4f, 4f, 0f, false, true, 120f, 44f)
                close()
                moveToRelative(80f, -4f)
                horizontalLineTo(140f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(212f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(60f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
            }
        }.build()
        return _SquareSplitHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitHorizontal: ImageVector? = null
