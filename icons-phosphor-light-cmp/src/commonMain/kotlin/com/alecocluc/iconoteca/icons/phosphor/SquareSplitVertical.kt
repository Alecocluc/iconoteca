package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SquareSplitVertical: ImageVector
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
                moveTo(56f, 54f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(66f)
                horizontalLineTo(54f)
                verticalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 56f, 54f)
                close()
                moveTo(200f, 202f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(134f)
                horizontalLineTo(202f)
                verticalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 200f, 202f)
                close()
            }
        }.build()
        return _SquareSplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitVertical: ImageVector? = null
