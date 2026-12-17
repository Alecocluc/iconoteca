package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SquareHalf: ImageVector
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
                moveToRelative(-68f, 72f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                horizontalLineTo(132f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(84f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                horizontalLineTo(132f)
                close()
                moveToRelative(72f, -92f)
                verticalLineTo(76f)
                horizontalLineTo(132f)
                verticalLineTo(52f)
                horizontalLineToRelative(68f)
                arcTo(4f, 4f, 0f, false, true, 204f, 56f)
                close()
                moveTo(52f, 200f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(68f)
                verticalLineTo(204f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 200f)
                close()
                moveToRelative(148f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(180f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _SquareHalf!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalf: ImageVector? = null
