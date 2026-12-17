package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SquareHalf: ImageVector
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
                moveToRelative(-66f, 76f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(20f)
                horizontalLineTo(134f)
                close()
                moveToRelative(0f, -12f)
                verticalLineTo(86f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(20f)
                close()
                moveToRelative(0f, 44f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(20f)
                horizontalLineTo(134f)
                close()
                moveToRelative(68f, -94f)
                verticalLineTo(74f)
                horizontalLineTo(134f)
                verticalLineTo(54f)
                horizontalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 202f, 56f)
                close()
                moveTo(54f, 200f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(66f)
                verticalLineTo(202f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 200f)
                close()
                moveToRelative(146f, 2f)
                horizontalLineTo(134f)
                verticalLineTo(182f)
                horizontalLineToRelative(68f)
                verticalLineToRelative(18f)
                arcTo(2f, 2f, 0f, false, true, 200f, 202f)
                close()
            }
        }.build()
        return _SquareHalf!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalf: ImageVector? = null
