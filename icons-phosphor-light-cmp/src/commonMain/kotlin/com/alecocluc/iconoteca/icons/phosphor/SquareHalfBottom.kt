package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SquareHalfBottom: ImageVector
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
                moveToRelative(50f, 80f)
                verticalLineToRelative(68f)
                horizontalLineTo(86f)
                verticalLineTo(134f)
                close()
                moveToRelative(12f, 0f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(68f)
                horizontalLineTo(118f)
                close()
                moveToRelative(32f, 0f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(68f)
                horizontalLineTo(150f)
                close()
                moveTo(54f, 200f)
                verticalLineTo(134f)
                horizontalLineTo(74f)
                verticalLineToRelative(68f)
                horizontalLineTo(56f)
                arcTo(2f, 2f, 0f, false, true, 54f, 200f)
                close()
                moveToRelative(146f, 2f)
                horizontalLineTo(182f)
                verticalLineTo(134f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(66f)
                arcTo(2f, 2f, 0f, false, true, 200f, 202f)
                close()
            }
        }.build()
        return _SquareHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalfBottom: ImageVector? = null
