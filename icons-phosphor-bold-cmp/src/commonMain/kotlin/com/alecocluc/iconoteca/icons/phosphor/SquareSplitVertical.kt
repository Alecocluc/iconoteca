package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SquareSplitVertical: ImageVector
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
                moveTo(60f, 196f)
                verticalLineTo(140f)
                horizontalLineTo(196f)
                verticalLineToRelative(56f)
                close()
            }
        }.build()
        return _SquareSplitVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SquareSplitVertical: ImageVector? = null
