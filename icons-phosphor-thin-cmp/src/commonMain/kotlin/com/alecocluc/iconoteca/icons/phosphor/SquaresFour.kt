package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SquaresFour: ImageVector
    get() {
        if (_SquaresFour != null) {
            return _SquaresFour!!
        }
        _SquaresFour = ImageVector.Builder(
            name = "SquaresFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 44f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 104f, 44f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(92f, -60f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 200f, 44f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(104f, 140f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 104f, 140f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(92f, -60f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 200f, 140f)
                close()
                moveToRelative(4f, 60f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _SquaresFour!!
    }

@Suppress("ObjectPropertyName")
private var _SquaresFour: ImageVector? = null
