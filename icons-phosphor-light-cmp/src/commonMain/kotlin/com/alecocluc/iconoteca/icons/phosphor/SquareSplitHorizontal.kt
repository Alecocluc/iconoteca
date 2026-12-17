package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SquareSplitHorizontal: ImageVector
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
                moveTo(200f, 42f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 56f)
                verticalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 200f, 42f)
                close()
                moveTo(54f, 200f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(66f)
                verticalLineTo(202f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 200f)
                close()
                moveToRelative(148f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(54f)
                horizontalLineToRelative(66f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _SquareSplitHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitHorizontal: ImageVector? = null
