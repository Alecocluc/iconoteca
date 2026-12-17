package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SquareHalfBottom: ImageVector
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
                moveToRelative(-4f, 24f)
                verticalLineToRelative(56f)
                horizontalLineTo(60f)
                verticalLineTo(60f)
                close()
                moveToRelative(-80f, 80f)
                verticalLineToRelative(56f)
                horizontalLineTo(100f)
                verticalLineTo(140f)
                close()
                moveToRelative(24f, 0f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(56f)
                horizontalLineTo(140f)
                close()
                moveToRelative(-80f, 0f)
                horizontalLineTo(76f)
                verticalLineToRelative(56f)
                horizontalLineTo(60f)
                close()
                moveToRelative(120f, 56f)
                verticalLineTo(140f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _SquareHalfBottom!!
    }

@Suppress("ObjectPropertyName")
private var _SquareHalfBottom: ImageVector? = null
