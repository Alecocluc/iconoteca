package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SquareHalfBottom: ImageVector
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
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
                moveToRelative(-96f, 80f)
                verticalLineToRelative(64f)
                horizontalLineTo(88f)
                verticalLineTo(136f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(64f)
                horizontalLineTo(120f)
                close()
                moveToRelative(32f, 0f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(64f)
                horizontalLineTo(152f)
                close()
                moveToRelative(-96f, 0f)
                horizontalLineTo(72f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                close()
                moveToRelative(144f, 64f)
                horizontalLineTo(184f)
                verticalLineTo(136f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(64f)
                close()
            }
        }.build()
        return _SquareHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalfBottom: ImageVector? = null
