package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NumberSquareThree: ImageVector
    get() {
        if (_NumberSquareThree != null) {
            return _NumberSquareThree!!
        }
        _NumberSquareThree = ImageVector.Builder(
            name = "NumberSquareThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-56f, -60f)
                arcToRelative(32f, 32f, 0f, false, true, -54.86f, 22.4f)
                arcToRelative(4f, 4f, 0f, true, true, 5.72f, -5.6f)
                arcTo(24f, 24f, 0f, true, false, 124f, 124f)
                arcToRelative(4f, 4f, 0f, false, true, -3.28f, -6.29f)
                lineTo(144.32f, 84f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 3.28f, 6.29f)
                lineTo(131.12f, 116.8f)
                arcTo(32.06f, 32.06f, 0f, false, true, 156f, 148f)
                close()
            }
        }.build()
        return _NumberSquareThree!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareThree: ImageVector? = null
