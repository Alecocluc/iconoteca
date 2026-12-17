package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SquareHalf: ImageVector
    get() {
        if (_SquareHalf != null) {
            return _SquareHalf!!
        }
        _SquareHalf = ImageVector.Builder(
            name = "SquareHalf",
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
                moveToRelative(-64f, 80f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                horizontalLineTo(136f)
                close()
                moveToRelative(0f, -16f)
                verticalLineTo(88f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                close()
                moveToRelative(0f, 48f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                horizontalLineTo(136f)
                close()
                moveToRelative(64f, -80f)
                horizontalLineTo(136f)
                verticalLineTo(56f)
                horizontalLineToRelative(64f)
                close()
                moveTo(56f, 56f)
                horizontalLineToRelative(64f)
                verticalLineTo(200f)
                horizontalLineTo(56f)
                close()
                moveTo(200f, 200f)
                horizontalLineTo(136f)
                verticalLineTo(184f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _SquareHalf!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalf: ImageVector? = null
