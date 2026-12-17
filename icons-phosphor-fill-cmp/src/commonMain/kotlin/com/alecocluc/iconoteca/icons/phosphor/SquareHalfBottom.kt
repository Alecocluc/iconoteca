package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.SquareHalfBottom: ImageVector
    get() {
        if (_SquareHalfBottom != null) {
            return _SquareHalfBottom!!
        }
        _SquareHalfBottom = ImageVector.Builder(
            name = "SquareHalfBottom",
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
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
            }
        }.build()
        return _SquareHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalfBottom: ImageVector? = null
