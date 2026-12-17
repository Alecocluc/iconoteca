package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SquareSplitHorizontal: ImageVector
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
                moveTo(52f, 200f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(68f)
                verticalLineTo(204f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 200f)
                close()
                moveToRelative(152f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(52f)
                horizontalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _SquareSplitHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitHorizontal: ImageVector? = null
