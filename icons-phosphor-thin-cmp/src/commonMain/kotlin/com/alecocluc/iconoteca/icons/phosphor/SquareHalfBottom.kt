package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SquareHalfBottom: ImageVector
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
                moveToRelative(52f, 80f)
                verticalLineToRelative(72f)
                horizontalLineTo(84f)
                verticalLineTo(132f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(72f)
                horizontalLineTo(116f)
                close()
                moveToRelative(32f, 0f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(72f)
                horizontalLineTo(148f)
                close()
                moveTo(52f, 200f)
                verticalLineTo(132f)
                horizontalLineTo(76f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 200f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(180f)
                verticalLineTo(132f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _SquareHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalfBottom: ImageVector? = null
