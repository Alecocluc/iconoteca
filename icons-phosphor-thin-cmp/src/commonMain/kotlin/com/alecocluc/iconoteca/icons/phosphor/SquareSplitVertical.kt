package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SquareSplitVertical: ImageVector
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
                moveTo(200f, 44f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
                moveTo(56f, 52f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(68f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 56f, 52f)
                close()
                moveTo(200f, 204f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(132f)
                horizontalLineTo(204f)
                verticalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _SquareSplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitVertical: ImageVector? = null
