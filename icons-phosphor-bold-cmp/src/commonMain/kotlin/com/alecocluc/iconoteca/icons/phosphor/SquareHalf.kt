package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SquareHalf: ImageVector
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
                moveTo(200f, 36f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 56f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 200f, 36f)
                close()
                moveToRelative(-60f, 64f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(16f)
                horizontalLineTo(140f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(16f)
                horizontalLineTo(140f)
                close()
                moveToRelative(56f, -64f)
                horizontalLineTo(140f)
                verticalLineTo(60f)
                horizontalLineToRelative(56f)
                close()
                moveTo(60f, 60f)
                horizontalLineToRelative(56f)
                verticalLineTo(196f)
                horizontalLineTo(60f)
                close()
                moveToRelative(80f, 136f)
                verticalLineTo(180f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _SquareHalf!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalf: ImageVector? = null
