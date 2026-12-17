package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SquareSplitVertical: ImageVector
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
                moveTo(200f, 40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
                moveToRelative(0f, 16f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
                moveToRelative(0f, 144f)
                horizontalLineTo(56f)
                verticalLineTo(136f)
                horizontalLineTo(200f)
                verticalLineToRelative(64f)
                close()
            }
        }.build()
        return _SquareSplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitVertical: ImageVector? = null
