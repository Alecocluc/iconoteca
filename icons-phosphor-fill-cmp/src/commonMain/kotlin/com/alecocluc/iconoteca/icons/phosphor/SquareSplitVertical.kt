package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SquareSplitVertical: ImageVector
    get() {
        if (_SquareSplitVertical != null) {
            return _SquareSplitVertical!!
        }
        _SquareSplitVertical = ImageVector.Builder(
            name = "SquareSplitVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 56f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 56f, 40f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 56f)
                close()
                moveToRelative(-4f, 80f)
                horizontalLineTo(44f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(60f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(140f)
                arcTo(4f, 4f, 0f, false, false, 212f, 136f)
                close()
            }
        }.build()
        return _SquareSplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitVertical: ImageVector? = null
