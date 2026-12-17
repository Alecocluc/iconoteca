package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.SquaresFour: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(112f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 112f, 56f)
                close()
                moveToRelative(88f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                close()
                moveToRelative(-96f, 96f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 104f, 144f)
                close()
                moveToRelative(96f, 0f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 200f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 136f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(152f)
                arcTo(16f, 16f, 0f, false, false, 200f, 136f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(152f)
                verticalLineTo(152f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveTo(104f, 40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 104f, 40f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(96f, -64f)
                horizontalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(152f)
                verticalLineTo(56f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveToRelative(-96f, 32f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(48f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(152f)
                arcTo(16f, 16f, 0f, false, false, 104f, 136f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(56f)
                verticalLineTo(152f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
            }
        }.build()
        return _SquaresFour!!
    }

@Suppress("ObjectPropertyName")
private var _SquaresFour: ImageVector? = null
